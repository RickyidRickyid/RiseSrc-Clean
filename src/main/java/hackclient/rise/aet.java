package hackclient.rise;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import javax.net.ssl.HttpsURLConnection;

public class aet implements ahk {
   private static final String aHR = "https://sessionserver.mojang.com/session/minecraft/profile/";
   private static final Map<UUID, aeu> aHS = new ConcurrentHashMap<>();
   static final long aHT = TimeUnit.MINUTES.toMillis(5L);
   private static long aHU = 0L;
   private static final long aHV = 100L;

   public static void a(UUID var0, Consumer<Boolean> var1) {
      if (var0 == null) {
         var1.accept(false);
      } else {
         aeu var2 = aHS.get(var0);
         if (var2 != null && !var2.sN()) {
            var1.accept(var2.aHW);
         } else {
            aQf.execute(() -> {
               boolean var2x = c(var0);
               aHS.put(var0, new aeu(var2x));
               var1.accept(var2x);
            });
         }
      }
   }

   private static boolean c(UUID var0) {
      if (var0 == null) {
         return false;
      } else {
         synchronized (aet.class) {
            long var2 = System.currentTimeMillis();
            long var4 = var2 - aHU;
            if (var4 < 100L) {
               try {
                  Thread.sleep(100L - var4);
               } catch (InterruptedException var17) {
                  Thread.currentThread().interrupt();
                  return false;
               }
            }

            aHU = System.currentTimeMillis();
         }

         HttpsURLConnection var22 = null;

         boolean var5;
         try {
            String var23 = var0.toString().replace("-", "");
            URL var24 = new URL("https://sessionserver.mojang.com/session/minecraft/profile/" + var23);
            var22 = (HttpsURLConnection)var24.openConnection();
            var22.setRequestMethod("GET");
            var22.setConnectTimeout(5000);
            var22.setReadTimeout(5000);
            var22.setRequestProperty("User-Agent", "Rise-Client-AntiBot/1.0");
            int var25 = var22.getResponseCode();
            if (var25 == 200) {
               BufferedReader var28 = new BufferedReader(new InputStreamReader(var22.getInputStream()));
               StringBuilder var6 = new StringBuilder();

               String var7;
               while ((var7 = var28.readLine()) != null) {
                  var6.append(var7);
               }

               var28.close();

               try {
                  JsonObject var8 = JsonParser.parseString(var6.toString()).getAsJsonObject();
                  if (var8.has("id") && var8.has("name")) {
                     String var30 = var8.get("id").getAsString();
                     return var30.replace("-", "").equalsIgnoreCase(var23);
                  }
               } catch (Exception var18) {
                  return false;
               }

               return false;
            }

            if (var25 == 204 || var25 == 404) {
               return false;
            }

            if (var25 != 429) {
               return true;
            }

            var5 = true;
         } catch (Exception var19) {
            return true;
         } finally {
            if (var22 != null) {
               var22.disconnect();
            }
         }

         return var5;
      }
   }

   public static void sL() {
      aHS.clear();
   }

   public static void sM() {
      aHS.entrySet().removeIf(var0 -> var0.getValue().sN());
   }
}
