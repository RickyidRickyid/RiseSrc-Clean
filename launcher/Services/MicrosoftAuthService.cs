using System.Net;
using System.Net.Http;
using System.Net.Http.Headers;
using System.Runtime.InteropServices;
using System.Text;
using System.Text.Json;

namespace RiseLauncher.Services;

public sealed record DeviceCodePrompt(
    string UserCode,
    string DeviceCode,
    string VerificationUri,
    int IntervalSeconds,
    int ExpiresInSeconds);

public sealed record MinecraftSession(
    string Username,
    string Uuid,
    string AccessToken,
    string RefreshToken,
    DateTime ExpiresAtUtc);

/// <summary>
/// Official Microsoft / Xbox Live / Minecraft Java Edition authentication via OAuth 2.0 Device Code Flow.
/// Stores refresh tokens encrypted per-Windows-user via Win32 DPAPI (CryptProtectData).
/// </summary>
public sealed class MicrosoftAuthService
{
    private const string ClientId = "00000000441cc96b";
    private const string Scope = "service::user.auth.xboxlive.com::MBI_SSL";
    private const string ConnectUrl = "https://login.live.com/oauth20_connect.srf";
    private const string TokenUrl = "https://login.live.com/oauth20_token.srf";
    private const string XblAuthUrl = "https://user.auth.xboxlive.com/user/authenticate";
    private const string XstsAuthUrl = "https://xsts.auth.xboxlive.com/xsts/authorize";
    private const string McLoginUrl = "https://api.minecraftservices.com/authentication/login_with_xbox";
    private const string McProfileUrl = "https://api.minecraftservices.com/minecraft/profile";

    private static readonly HttpClient Http = new() { Timeout = TimeSpan.FromSeconds(25) };

    public async Task<DeviceCodePrompt> StartDeviceCodeAsync(CancellationToken ct)
    {
        using var body = new FormUrlEncodedContent(new Dictionary<string, string>
        {
            ["client_id"] = ClientId,
            ["scope"] = Scope,
            ["response_type"] = "device_code"
        });

        using var resp = await Http.PostAsync(ConnectUrl, body, ct);
        string raw = await resp.Content.ReadAsStringAsync(ct);
        if (!resp.IsSuccessStatusCode)
            throw new InvalidOperationException($"Microsoft device code request failed ({(int)resp.StatusCode}).");

        using var doc = JsonDocument.Parse(raw);
        var root = doc.RootElement;
        return new DeviceCodePrompt(
            root.GetProperty("user_code").GetString() ?? "",
            root.GetProperty("device_code").GetString() ?? "",
            root.TryGetProperty("verification_uri", out var vu) ? vu.GetString() ?? "https://www.microsoft.com/link" : "https://www.microsoft.com/link",
            root.TryGetProperty("interval", out var iv) ? Math.Max(2, iv.GetInt32()) : 5,
            root.TryGetProperty("expires_in", out var ex) ? ex.GetInt32() : 900);
    }

    public async Task<MinecraftSession> PollAndSignInAsync(DeviceCodePrompt prompt, CancellationToken ct)
    {
        DateTime deadline = DateTime.UtcNow.AddSeconds(prompt.ExpiresInSeconds);
        int intervalSec = prompt.IntervalSeconds;

        while (DateTime.UtcNow < deadline)
        {
            await Task.Delay(TimeSpan.FromSeconds(intervalSec), ct);

            using var body = new FormUrlEncodedContent(new Dictionary<string, string>
            {
                ["client_id"] = ClientId,
                ["grant_type"] = "urn:ietf:params:oauth:grant-type:device_code",
                ["device_code"] = prompt.DeviceCode
            });

            using var resp = await Http.PostAsync(TokenUrl, body, ct);
            string raw = await resp.Content.ReadAsStringAsync(ct);

            if (resp.IsSuccessStatusCode)
            {
                using var doc = JsonDocument.Parse(raw);
                string msaAccess = doc.RootElement.GetProperty("access_token").GetString() ?? "";
                string msaRefresh = doc.RootElement.TryGetProperty("refresh_token", out var rt) ? rt.GetString() ?? "" : "";
                return await ExchangeForMinecraftAsync(msaAccess, msaRefresh, ct);
            }

            if (resp.StatusCode == HttpStatusCode.BadRequest)
            {
                using var errDoc = JsonDocument.Parse(raw);
                string err = errDoc.RootElement.TryGetProperty("error", out var e) ? e.GetString() ?? "" : "";
                if (err == "authorization_pending")
                    continue;
                if (err == "slow_down")
                {
                    intervalSec += 3;
                    continue;
                }
                if (err == "expired_token")
                    throw new TimeoutException(I18n.Instance["MsCodeExpired"]);
                if (err == "access_denied" || err == "authorization_declined")
                    throw new OperationCanceledException(I18n.Instance["MsCancelled"]);
            }

            throw new InvalidOperationException($"Microsoft token polling failed ({(int)resp.StatusCode}).");
        }

        throw new TimeoutException(I18n.Instance["MsCodeExpired"]);
    }

    public async Task<MinecraftSession> RefreshSessionAsync(string encryptedRefreshToken, CancellationToken ct)
    {
        string refreshToken = UnprotectSecret(encryptedRefreshToken);
        if (string.IsNullOrWhiteSpace(refreshToken))
            throw new InvalidOperationException(I18n.Instance["MsSessionExpired"]);

        using var body = new FormUrlEncodedContent(new Dictionary<string, string>
        {
            ["client_id"] = ClientId,
            ["grant_type"] = "refresh_token",
            ["refresh_token"] = refreshToken,
            ["scope"] = Scope
        });

        using var resp = await Http.PostAsync(TokenUrl, body, ct);
        string raw = await resp.Content.ReadAsStringAsync(ct);
        if (!resp.IsSuccessStatusCode)
            throw new InvalidOperationException(I18n.Instance["MsSessionExpired"]);

        using var doc = JsonDocument.Parse(raw);
        string msaAccess = doc.RootElement.GetProperty("access_token").GetString() ?? "";
        string newRefresh = doc.RootElement.TryGetProperty("refresh_token", out var rt)
            ? rt.GetString() ?? refreshToken
            : refreshToken;

        return await ExchangeForMinecraftAsync(msaAccess, newRefresh, ct);
    }

    private async Task<MinecraftSession> ExchangeForMinecraftAsync(string msaAccessToken, string msaRefreshToken, CancellationToken ct)
    {
        // 1. Xbox Live User Authenticate (try t= first for Live MBI_SSL tokens, fallback to d=)
        (string xblToken, string uhs) = await AuthenticateXblAsync("t=" + msaAccessToken, ct)
            ?? await AuthenticateXblAsync("d=" + msaAccessToken, ct)
            ?? throw new InvalidOperationException(I18n.Instance["MsXblFailed"]);

        // 2. XSTS Authorize
        string xstsToken = await AuthorizeXstsAsync(xblToken, ct);

        // 3. Minecraft Services Login
        string mcPayload = JsonSerializer.Serialize(new { identityToken = $"XBL3.0 x={uhs};{xstsToken}" });
        using var mcContent = new StringContent(mcPayload, Encoding.UTF8, "application/json");
        using var mcResp = await Http.PostAsync(McLoginUrl, mcContent, ct);
        string mcRaw = await mcResp.Content.ReadAsStringAsync(ct);
        if (!mcResp.IsSuccessStatusCode)
            throw new InvalidOperationException($"Minecraft authentication failed ({(int)mcResp.StatusCode}).");

        using var mcDoc = JsonDocument.Parse(mcRaw);
        string mcToken = mcDoc.RootElement.GetProperty("access_token").GetString() ?? "";
        int expiresIn = mcDoc.RootElement.TryGetProperty("expires_in", out var ex) ? ex.GetInt32() : 86400;

        // 4. Minecraft Profile (Username & UUID)
        using var profReq = new HttpRequestMessage(HttpMethod.Get, McProfileUrl);
        profReq.Headers.Authorization = new AuthenticationHeaderValue("Bearer", mcToken);
        using var profResp = await Http.SendAsync(profReq, ct);
        if (profResp.StatusCode == HttpStatusCode.NotFound)
            throw new InvalidOperationException(I18n.Instance["MsNoMinecraft"]);
        if (!profResp.IsSuccessStatusCode)
            throw new InvalidOperationException($"Minecraft profile fetch failed ({(int)profResp.StatusCode}).");

        string profRaw = await profResp.Content.ReadAsStringAsync(ct);
        using var profDoc = JsonDocument.Parse(profRaw);
        string uuid = profDoc.RootElement.GetProperty("id").GetString() ?? "";
        string username = profDoc.RootElement.GetProperty("name").GetString() ?? "";
        if (string.IsNullOrWhiteSpace(uuid) || string.IsNullOrWhiteSpace(username))
            throw new InvalidOperationException(I18n.Instance["MsNoMinecraft"]);

        return new MinecraftSession(
            username,
            uuid,
            mcToken,
            ProtectSecret(msaRefreshToken),
            DateTime.UtcNow.AddSeconds(Math.Max(300, expiresIn)));
    }

    private static async Task<(string Token, string Uhs)?> AuthenticateXblAsync(string rpsTicket, CancellationToken ct)
    {
        var payload = new
        {
            Properties = new
            {
                AuthMethod = "RPS",
                SiteName = "user.auth.xboxlive.com",
                RpsTicket = rpsTicket
            },
            RelyingParty = "http://auth.xboxlive.com",
            TokenType = "JWT"
        };

        using var content = new StringContent(JsonSerializer.Serialize(payload), Encoding.UTF8, "application/json");
        content.Headers.ContentType = new MediaTypeHeaderValue("application/json");
        using var resp = await Http.PostAsync(XblAuthUrl, content, ct);
        if (!resp.IsSuccessStatusCode) return null;

        string raw = await resp.Content.ReadAsStringAsync(ct);
        using var doc = JsonDocument.Parse(raw);
        string? token = doc.RootElement.TryGetProperty("Token", out var t) ? t.GetString() : null;
        string? uhs = doc.RootElement.TryGetProperty("DisplayClaims", out var dc)
            && dc.TryGetProperty("xui", out var xui)
            && xui.GetArrayLength() > 0
            && xui[0].TryGetProperty("uhs", out var u)
            ? u.GetString()
            : null;

        if (string.IsNullOrWhiteSpace(token) || string.IsNullOrWhiteSpace(uhs)) return null;
        return (token, uhs);
    }

    private static async Task<string> AuthorizeXstsAsync(string xblToken, CancellationToken ct)
    {
        var payload = new
        {
            Properties = new
            {
                SandboxId = "RETAIL",
                UserTokens = new[] { xblToken }
            },
            RelyingParty = "rp://api.minecraftservices.com/",
            TokenType = "JWT"
        };

        using var content = new StringContent(JsonSerializer.Serialize(payload), Encoding.UTF8, "application/json");
        using var resp = await Http.PostAsync(XstsAuthUrl, content, ct);
        string raw = await resp.Content.ReadAsStringAsync(ct);

        if (resp.StatusCode == HttpStatusCode.Unauthorized)
        {
            using var errDoc = JsonDocument.Parse(raw);
            if (errDoc.RootElement.TryGetProperty("XErr", out var xerr))
            {
                long code = xerr.GetInt64();
                if (code == 2148916233) throw new InvalidOperationException(I18n.Instance["MsNoXbox"]);
                if (code == 2148916238) throw new InvalidOperationException(I18n.Instance["MsChildAccount"]);
                if (code == 2148916235) throw new InvalidOperationException(I18n.Instance["MsRegionBlocked"]);
            }
            throw new InvalidOperationException(I18n.Instance["MsXblFailed"]);
        }

        if (!resp.IsSuccessStatusCode)
            throw new InvalidOperationException($"XSTS authorization failed ({(int)resp.StatusCode}).");

        using var doc = JsonDocument.Parse(raw);
        return doc.RootElement.GetProperty("Token").GetString()
            ?? throw new InvalidOperationException(I18n.Instance["MsXblFailed"]);
    }

    // ==================== WIN32 DPAPI TOKEN PROTECTION ====================

    [StructLayout(LayoutKind.Sequential)]
    private struct DATA_BLOB
    {
        public int cbData;
        public IntPtr pbData;
    }

    [DllImport("crypt32.dll", SetLastError = true, CharSet = CharSet.Unicode)]
    private static extern bool CryptProtectData(
        ref DATA_BLOB pDataIn, string? szDataDescr, IntPtr pOptionalEntropy,
        IntPtr pvReserved, IntPtr pPromptStruct, int dwFlags, out DATA_BLOB pDataOut);

    [DllImport("crypt32.dll", SetLastError = true, CharSet = CharSet.Unicode)]
    private static extern bool CryptUnprotectData(
        ref DATA_BLOB pDataIn, IntPtr ppszDataDescr, IntPtr pOptionalEntropy,
        IntPtr pvReserved, IntPtr pPromptStruct, int dwFlags, out DATA_BLOB pDataOut);

    [DllImport("kernel32.dll")]
    private static extern IntPtr LocalFree(IntPtr hMem);

    public static string ProtectSecret(string plain)
    {
        if (string.IsNullOrEmpty(plain)) return "";
        byte[] bytes = Encoding.UTF8.GetBytes(plain);
        IntPtr ptr = Marshal.AllocHGlobal(bytes.Length);
        try
        {
            Marshal.Copy(bytes, 0, ptr, bytes.Length);
            var inBlob = new DATA_BLOB { cbData = bytes.Length, pbData = ptr };
            if (CryptProtectData(ref inBlob, "RiseLauncherMSA", IntPtr.Zero, IntPtr.Zero, IntPtr.Zero, 1, out DATA_BLOB outBlob))
            {
                try
                {
                    byte[] enc = new byte[outBlob.cbData];
                    Marshal.Copy(outBlob.pbData, enc, 0, outBlob.cbData);
                    return "dpapi:" + Convert.ToBase64String(enc);
                }
                finally
                {
                    LocalFree(outBlob.pbData);
                }
            }
        }
        catch { }
        finally
        {
            Marshal.FreeHGlobal(ptr);
        }
        return "";
    }

    public static string UnprotectSecret(string protectedValue)
    {
        if (string.IsNullOrWhiteSpace(protectedValue) || !protectedValue.StartsWith("dpapi:", StringComparison.Ordinal))
            return "";
        try
        {
            byte[] enc = Convert.FromBase64String(protectedValue["dpapi:".Length..]);
            IntPtr ptr = Marshal.AllocHGlobal(enc.Length);
            try
            {
                Marshal.Copy(enc, 0, ptr, enc.Length);
                var inBlob = new DATA_BLOB { cbData = enc.Length, pbData = ptr };
                if (CryptUnprotectData(ref inBlob, IntPtr.Zero, IntPtr.Zero, IntPtr.Zero, IntPtr.Zero, 1, out DATA_BLOB outBlob))
                {
                    try
                    {
                        byte[] plain = new byte[outBlob.cbData];
                        Marshal.Copy(outBlob.pbData, plain, 0, outBlob.cbData);
                        return Encoding.UTF8.GetString(plain);
                    }
                    finally
                    {
                        LocalFree(outBlob.pbData);
                    }
                }
            }
            finally
            {
                Marshal.FreeHGlobal(ptr);
            }
        }
        catch { }
        return "";
    }
}
