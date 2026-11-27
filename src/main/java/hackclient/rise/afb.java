package hackclient.rise;

import com.alan.clients.ui.menu.impl.account.AccountManagerScreen;
import com.alan.clients.util.account.auth.MicrosoftLogin;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashSet;
import javax.net.ssl.HttpsURLConnection;

public final class afb {
   private static final Gson aIv = new Gson();
   private static final String aIw = "https://sisu.xboxlive.com/connect/XboxLive/?state=login&cobrandId=8058f65d-ce06-4c30-9559-473c9275a65d&tid=896928775&ru=https%3A%2F%2Fwww.minecraft.net%2Fen-us%2Flogin&aid=1142970254";

   private afb() {
   }

   public static afc a(JsonArray var0) {
      HashSet var1 = new HashSet();

      for (aev var4 : a.a.q().tU()) {
         if (var4.sR() != null) {
            var1.add(var4.sR().toLowerCase());
         }
      }

      String var15 = "";
      int var16 = 0;

      for (JsonElement var6 : var0) {
         if (var6.isJsonObject()) {
            JsonObject var7 = var6.getAsJsonObject();
            if (var7.has("content") && !var7.get("content").isJsonNull()) {
               String var8 = var7.get("content").getAsString().trim();
               boolean var9 = bo(var8);
               String var10 = bp(var8);
               if (var9 || !var10.isEmpty()) {
                  com.alan.clients.util.account.auth.d var11 = var9 ? bs(var8) : MicrosoftLogin.loginMarketplaceRefreshToken(var10);
                  if (var11 != null && var11.sW()) {
                     if (var15.isEmpty()) {
                        net.minecraft.client.d.BL().a(new net.minecraft.util.cp(var11.aFx, var11.aHZ, var11.aIl, "mojang"));
                        var15 = var11.aFx;
                     }

                     String var12 = var11.aHZ == null ? "" : var11.aHZ.toLowerCase();
                     if (var12.isEmpty() || var1.add(var12)) {
                        String var13 = var9 ? var11.aFx : v(bq(var8), var11.aFx);
                        String var14 = var9 ? (var11.aIm == null ? "" : var11.aIm) : var10;
                        AccountManagerScreen.addAccount(new aez(var13, var11.aHZ, var11.aIl, var14));
                        var16++;
                     }
                  }
               }
            }
         }
      }

      return new afc(var15, var16);
   }

   public static boolean bo(String var0) {
      return var0.contains("MSAAUTH=") || var0.contains("MSAAUTHP=") || var0.contains("__Host-MSAAUTH=") || var0.contains("__Host-MSAAUTHP=");
   }

   private static String bp(String var0) {
      String var1 = var0 == null ? "" : var0.trim();
      int var2 = var1.indexOf(58);
      if (var2 > 0) {
         var1 = var1.substring(var2 + 1).trim();
      }

      return br(var1) ? var1 : "";
   }

   private static String bq(String var0) {
      String var1 = var0 == null ? "" : var0.trim();
      int var2 = var1.indexOf(58);
      return var2 > 0 ? var1.substring(0, var2).trim() : "";
   }

   private static String v(String var0, String var1) {
      return var0 != null && !var0.isEmpty() ? var0 : (var1 == null ? "" : var1);
   }

   private static boolean br(String var0) {
      return var0.length() > 100 && var0.startsWith("M.") && var0.matches("[A-Za-z0-9.!*_-]+");
   }

   private static com.alan.clients.util.account.auth.d bs(String var0) {
      try {
         String var1 = var0.trim();
         int var2 = var1.indexOf(59);
         if (var2 >= 0) {
            var1 = var1.substring(0, var2);
         }

         if (!var1.contains("=")) {
            return new com.alan.clients.util.account.auth.d();
         } else {
            HttpsURLConnection var3 = w(
               "https://sisu.xboxlive.com/connect/XboxLive/?state=login&cobrandId=8058f65d-ce06-4c30-9559-473c9275a65d&tid=896928775&ru=https%3A%2F%2Fwww.minecraft.net%2Fen-us%2Flogin&aid=1142970254",
               null
            );
            String var4 = var3.getHeaderField("Location");
            if (var4 == null) {
               return new com.alan.clients.util.account.auth.d();
            } else {
               var3 = w(var4.replace(" ", "%20"), var1);
               String var5 = var3.getHeaderField("Location");
               if (var5 == null) {
                  return new com.alan.clients.util.account.auth.d();
               } else {
                  var3 = w(var5, var1);
                  String var6 = var3.getHeaderField("Location");
                  if (var6 == null) {
                     return new com.alan.clients.util.account.auth.d();
                  } else {
                     String var7 = x(var6, "accessToken");
                     if (var7.isEmpty()) {
                        return new com.alan.clients.util.account.auth.d();
                     } else {
                        String var8 = new String(bt(var7), StandardCharsets.UTF_8);
                        String var9 = "\"rp://api.minecraftservices.com/\",";
                        int var10 = var8.indexOf(var9);
                        if (var10 < 0) {
                           return new com.alan.clients.util.account.auth.d();
                        } else {
                           String var11 = var8.substring(var10 + var9.length());
                           String var12 = y(var11, "Token");
                           String var13 = y(var11, "uhs");
                           if (!var12.isEmpty() && !var13.isEmpty()) {
                              com.alan.clients.util.account.auth.e var14 = (com.alan.clients.util.account.auth.e)aIv.fromJson(
                                 akr.a(
                                    "https://api.minecraftservices.com/authentication/login_with_xbox",
                                    "{\"identityToken\":\"XBL3.0 x=" + var13 + ";" + var12 + "\",\"ensureLegacyEnabled\":true}",
                                    true
                                 ),
                                 com.alan.clients.util.account.auth.e.class
                              );
                              if (var14 != null && var14.aIi != null) {
                                 com.alan.clients.util.account.auth.f var15 = (com.alan.clients.util.account.auth.f)aIv.fromJson(
                                    akr.I("https://api.minecraftservices.com/minecraft/profile", var14.aIi), com.alan.clients.util.account.auth.f.class
                                 );
                                 if (var15 != null && var15.aIn != null && var15.gK != null) {
                                    String var16 = MicrosoftLogin.extractRefreshTokenFromCookies(var1);
                                    return new com.alan.clients.util.account.auth.d(var14.aIi, var16, var15.aIn, var15.gK);
                                 } else {
                                    return new com.alan.clients.util.account.auth.d();
                                 }
                              } else {
                                 return new com.alan.clients.util.account.auth.d();
                              }
                           } else {
                              return new com.alan.clients.util.account.auth.d();
                           }
                        }
                     }
                  }
               }
            }
         }
      } catch (Exception var17) {
         return new com.alan.clients.util.account.auth.d();
      }
   }

   private static HttpsURLConnection w(String var0, String var1) {
      try {
      HttpsURLConnection var2 = (HttpsURLConnection)new URL(var0).openConnection();
      var2.setRequestMethod("GET");
      var2.setRequestProperty("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
      var2.setRequestProperty("User-Agent", "Mozilla/5.0");
      if (var1 != null) {
         var2.setRequestProperty("Cookie", var1);
      }

      var2.setInstanceFollowRedirects(false);
      var2.connect();
      return var2;
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   private static String x(String var0, String var1) {
      try {
      int var2 = var0.indexOf(var1 + "=");
      if (var2 < 0) {
         return "";
      } else {
         String var3 = var0.substring(var2 + var1.length() + 1);
         int var4 = var3.indexOf(38);
         return URLDecoder.decode(var4 >= 0 ? var3.substring(0, var4) : var3, "UTF-8");
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   private static byte[] bt(String var0) {
      try {
         return Base64.getDecoder().decode(var0);
      } catch (IllegalArgumentException var1) {
         return Base64.getUrlDecoder().decode(var0);
      }
   }

   private static String y(String var0, String var1) {
      String var2 = "\"" + var1 + "\":\"";
      int var3 = var0.indexOf(var2);
      if (var3 < 0) {
         return "";
      } else {
         int var4 = var3 + var2.length();
         int var5 = var0.indexOf(34, var4);
         return var5 < 0 ? "" : var0.substring(var4, var5);
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
