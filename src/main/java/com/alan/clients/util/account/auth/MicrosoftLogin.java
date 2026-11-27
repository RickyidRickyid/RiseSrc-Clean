package com.alan.clients.util.account.auth;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpServer;
import hackclient.rise.akr;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import javax.net.ssl.HttpsURLConnection;

public class MicrosoftLogin {
   private static final ExecutorService executor = Executors.newSingleThreadExecutor();
   private static final String CLIENT_ID = "ba89e6e0-8490-4a26-8746-f389a0d3ccc7";
   private static final String CLIENT_SECRET = System.getenv("RISE_MS_CLIENT_SECRET") != null ? System.getenv("RISE_MS_CLIENT_SECRET") : "";
   private static final int PORT = 8247;

   static String getClientSecret() {
      return CLIENT_SECRET;
   }
   private static HttpServer server;
   static Consumer<String> callback;
   static final Gson gson = new Gson();

   private static void browse(String var0) {
      String[] var1 = new String[]{
         "C:\\Program Files (x86)\\Microsoft\\Edge\\Application\\msedge.exe " + var0 + " -incognito",
         "C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe " + var0 + " -incognito",
         "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe " + var0 + " -incognito",
         "open -na \"Google Chrome\" --args --incognito \"" + var0 + "\""
      };

      for (String var5 : var1) {
         try {
            Runtime.getRuntime().exec(var5);
            return;
         } catch (Exception var7) {
         }
      }
   }

   private static void copy(String var0) {
      Clipboard var1 = Toolkit.getDefaultToolkit().getSystemClipboard();
      var1.setContents(new StringSelection(var0), null);
   }

   public static void getRefreshToken(Consumer<String> var0) {
      callback = var0;
      startServer();
      copy(
         "https://login.live.com/oauth20_authorize.srf?client_id=ba89e6e0-8490-4a26-8746-f389a0d3ccc7&client_secret=" + formValue(CLIENT_SECRET) + "&response_type=code&redirect_uri=http://localhost:8247&scope=XboxLive.signin%20offline_access&prompt=select_account"
      );
   }

   public static void getRefreshTokenAndOpenBrowser(Consumer<String> var0) {
      callback = var0;
      startServer();
      browse(
         "https://login.live.com/oauth20_authorize.srf?client_id=ba89e6e0-8490-4a26-8746-f389a0d3ccc7&client_secret=" + formValue(CLIENT_SECRET) + "&response_type=code&redirect_uri=http://localhost:8247&scope=XboxLive.signin%20offline_access&prompt=select_account"
      );
   }

   public static String extractRefreshTokenFromCookies(String var0) {
      if (var0 != null && !var0.trim().isEmpty()) {
         try {
            String var1 = "https://login.live.com/oauth20_authorize.srf?client_id=ba89e6e0-8490-4a26-8746-f389a0d3ccc7&client_secret=" + formValue(CLIENT_SECRET) + "&response_type=code&redirect_uri=http://localhost:8247&scope=XboxLive.signin%20offline_access&prompt=none";
            HttpsURLConnection var2 = (HttpsURLConnection)new URL(
                  "https://login.live.com/oauth20_authorize.srf?client_id=ba89e6e0-8490-4a26-8746-f389a0d3ccc7&client_secret=" + formValue(CLIENT_SECRET) + "&response_type=code&redirect_uri=http://localhost:8247&scope=XboxLive.signin%20offline_access&prompt=none"
               )
               .openConnection();
            var2.setRequestMethod("GET");
            var2.setRequestProperty(
               "User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/112.0.0.0 Safari/537.36"
            );
            var2.setRequestProperty("Cookie", var0);
            var2.setInstanceFollowRedirects(false);
            var2.connect();
            String var3 = var2.getHeaderField("Location");
            String var4 = var3 == null ? "" : queryParam(var3, "code");
            if (var4.isEmpty()) {
               System.out
                  .println(
                     "[DEBUG] Cookie->refresh got no code (HTTP "
                        + var2.getResponseCode()
                        + ", location="
                        + (var3 == null ? "null" : var3.substring(0, Math.min(80, var3.length())))
                        + ")"
                  );
               return "";
            } else {
               a var5 = (a)gson.fromJson(
                  akr.a(
                     "https://login.live.com/oauth20_token.srf",
                     "client_id=ba89e6e0-8490-4a26-8746-f389a0d3ccc7&code="
                        + var4
                        + "&client_secret="
                        + formValue(CLIENT_SECRET)
                        + "&grant_type=authorization_code&redirect_uri=http://localhost:8247",
                     false
                  ),
                  a.class
               );
               if (var5 != null && var5.aIj != null && !var5.aIj.isEmpty()) {
                  return var5.aIj;
               } else {
                  System.out.println("[DEBUG] Cookie->refresh code exchange returned no refresh_token");
                  return "";
               }
            }
         } catch (Exception var6) {
            System.out.println("[DEBUG] Cookie->refresh threw: " + var6);
            return "";
         }
      } else {
         return "";
      }
   }

   private static String queryParam(String var0, String var1) {
      for (String var5 : new String[]{"?" + var1 + "=", "&" + var1 + "="}) {
         int var6 = var0.indexOf(var5);
         if (var6 >= 0) {
            String var7 = var0.substring(var6 + var5.length());
            int var8 = var7.indexOf(38);
            if (var8 >= 0) {
               var7 = var7.substring(0, var8);
            }

            try {
               return URLDecoder.decode(var7, "UTF-8");
            } catch (Exception var10) {
               return var7;
            }
         }
      }

      return "";
   }

   public static d login(String var0) {
      a var1 = (a)gson.fromJson(
         akr.a(
            "https://login.live.com/oauth20_token.srf",
            "client_id="
               + formValue("ba89e6e0-8490-4a26-8746-f389a0d3ccc7")
               + "&client_secret="
               + formValue(CLIENT_SECRET)
               + "&refresh_token="
               + formValue(var0)
               + "&grant_type=refresh_token&redirect_uri="
               + formValue("http://localhost:8247")
               + "&prompt=select_account",
            false
         ),
         a.class
      );
      return loginWithMicrosoftAccessToken(var1, var0);
   }

   public static d loginMarketplaceRefreshToken(String var0) {
      a var1 = (a)gson.fromJson(
         akr.a(
            "https://login.live.com/oauth20_token.srf",
            "client_id=00000000402B5328&grant_type=refresh_token&refresh_token="
               + formValue(var0)
               + "&scope="
               + formValue("service::user.auth.xboxlive.com::MBI_SSL"),
            false
         ),
         a.class
      );
      return loginWithMicrosoftAccessToken(var1, var0);
   }

   private static d loginWithMicrosoftAccessToken(a var0, String var1) {
      if (var0 != null && var0.aIi != null && !var0.aIi.isEmpty()) {
         String var2 = var0.aIi;
         String var3 = var0.aIj != null && !var0.aIj.isEmpty() ? var0.aIj : var1;
         g var4 = authenticateXboxLive("d=" + var2);
         if (!isUsable(var4)) {
            var4 = authenticateXboxLive(var2);
         }

         if (!isUsable(var4)) {
            return new d();
         } else {
            g var5 = (g)gson.fromJson(
               akr.a(
                  "https://xsts.auth.xboxlive.com/xsts/authorize",
                  "{\"Properties\":{\"SandboxId\":\"RETAIL\",\"UserTokens\":[\""
                     + var4.aIo
                     + "\"]},\"RelyingParty\":\"rp://api.minecraftservices.com/\",\"TokenType\":\"JWT\"}",
                  true
               ),
               g.class
            );
            if (var5 == null) {
               return new d();
            } else {
               e var6 = (e)gson.fromJson(
                  akr.a(
                     "https://api.minecraftservices.com/authentication/login_with_xbox",
                     "{\"identityToken\":\"XBL3.0 x=" + var4.aIp.aIq[0].aIr + ";" + var5.aIo + "\"}",
                     true
                  ),
                  e.class
               );
               if (var6 == null) {
                  return new d();
               } else {
                  f var7 = (f)gson.fromJson(akr.I("https://api.minecraftservices.com/minecraft/profile", var6.aIi), f.class);
                  return var7 == null ? new d() : new d(var6.aIi, var3, var7.aIn, var7.gK);
               }
            }
         }
      } else {
         return new d();
      }
   }

   private static String formValue(String var0) {
      try {
         return URLEncoder.encode(var0, "UTF-8");
      } catch (Exception var2) {
         return var0;
      }
   }

   private static g authenticateXboxLive(String var0) {
      return (g)gson.fromJson(
         akr.a(
            "https://user.auth.xboxlive.com/user/authenticate",
            "{\"Properties\":{\"AuthMethod\":\"RPS\",\"SiteName\":\"user.auth.xboxlive.com\",\"RpsTicket\":\""
               + var0
               + "\"},\"RelyingParty\":\"http://auth.xboxlive.com\",\"TokenType\":\"JWT\"}",
            true
         ),
         g.class
      );
   }

   private static boolean isUsable(g var0) {
      return var0 != null
         && var0.aIo != null
         && var0.aIp != null
         && var0.aIp.aIq != null
         && var0.aIp.aIq.length > 0
         && var0.aIp.aIq[0] != null
         && var0.aIp.aIq[0].aIr != null;
   }

   private static void startServer() {
      if (server == null) {
         try {
            server = HttpServer.create(new InetSocketAddress("localhost", 8247), 0);
            server.createContext("/", new MicrosoftLogin$Handler());
            server.setExecutor(executor);
            server.start();
         } catch (IOException var1) {
            var1.printStackTrace();
         }
      }
   }

   static void stopServer() {
      if (server != null) {
         server.stop(0);
         server = null;
         callback = null;
      }
   }
}
