package hackclient.rise;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;

public final class afd {
   private static final String aIz = "https://localts.store/v1";
   private static final String aIA = "campaign=rise";
   private static final int aIB = 10000;
   private static final int aIC = 15000;

   private afd() {
   }

   public static afh bu(String var0) {
      afj var1 = b("GET", "/products?campaign=rise", var0);
      if (!var1.tc()) {
         return new afh(false, Collections.emptyList(), var1.aJf);
      } else {
         JsonObject var2 = var1.aJe;
         if (!c(var2)) {
            return new afh(false, Collections.emptyList(), a(var2, "Localts did not return products"));
         } else {
            ArrayList var3 = new ArrayList();

            for (JsonElement var6 : e(var2, "products")) {
               if (var6.isJsonObject()) {
                  JsonObject var7 = var6.getAsJsonObject();
                  var3.add(
                     new afg(
                        b(var7, "id"),
                        b(var7, "name"),
                        b(var7, "description"),
                        b(var7, "category"),
                        d(var7, "priceInCredits"),
                        c(var7, "stock"),
                        b(var7, "type")
                     )
                  );
               }
            }

            return new afh(true, var3, "");
         }
      }
   }

   public static afk bv(String var0) {
      afj var1 = b("GET", "/me?campaign=rise", var0);
      if (!var1.tc()) {
         return new afk(false, "", 0, var1.aJf);
      } else {
         JsonObject var2 = var1.aJe;
         return !c(var2) ? new afk(false, "", 0, a(var2, "Invalid Localts API key")) : new afk(true, b(var2, "username"), d(var2, "balance"), "");
      }
   }

   public static afi c(String var0, String var1, int var2) {
      if (var1 != null && !var1.isEmpty()) {
         try {
            String var3 = "/products/" + URLEncoder.encode(var1, "UTF-8") + "/purchase?amount=" + var2 + "&campaign=rise";
            afj var4 = b("POST", var3, var0);
            if (!var4.tc()) {
               return new afi(false, "", var4.aJf);
            } else {
               JsonObject var5 = var4.aJe;
               return !c(var5) ? new afi(false, "", a(var5, "Purchase failed")) : new afi(true, b(var5, "orderId"), "");
            }
         } catch (Exception var6) {
            return new afi(false, "", "Unable to create Localts purchase request");
         }
      } else {
         return new afi(false, "", "Choose a Localts product first");
      }
   }

   public static afe z(String var0, String var1) {
      try {
         afj var2 = b("GET", "/orders/get-order?id=" + URLEncoder.encode(var1, "UTF-8") + "&campaign=rise", var0);
         if (!var2.tc()) {
            return new afe(false, var1, "", "", new JsonArray(), var2.aJf);
         } else {
            JsonObject var3 = var2.aJe;
            return !c(var3)
               ? new afe(false, var1, "", "", new JsonArray(), a(var3, "Could not retrieve order"))
               : new afe(true, b(var3, "order-id"), b(var3, "status"), b(var3, "product-name"), e(var3, "items"), "");
         }
      } catch (Exception var4) {
         return new afe(false, var1, "", "", new JsonArray(), "Unable to retrieve Localts order");
      }
   }

   public static aff b(String var0, int var1, int var2) {
      if (var1 >= 0 && var2 >= 1 && var2 <= 100) {
         afj var3 = b("GET", "/orders?page=" + var1 + "&size=" + var2 + "&campaign=rise", var0);
         if (!var3.tc()) {
            return new aff(false, new JsonArray(), 0, 0, 0, 0, var3.aJf);
         } else {
            JsonObject var4 = var3.aJe;
            return !c(var4)
               ? new aff(false, new JsonArray(), 0, 0, 0, 0, a(var4, "Could not retrieve Localts orders"))
               : new aff(true, e(var4, "orders"), c(var4, "page"), c(var4, "size"), c(var4, "totalPages"), c(var4, "totalElements"), "");
         }
      } else {
         return new aff(false, new JsonArray(), 0, 0, 0, 0, "Invalid order page or size");
      }
   }

   private static afj b(String var0, String var1, String var2) {
      HttpURLConnection var3 = null;

      afj var8;
      try {
         var3 = (HttpURLConnection)new URL("https://localts.store/v1" + var1).openConnection();
         var3.setRequestMethod(var0);
         var3.setConnectTimeout(10000);
         var3.setReadTimeout(15000);
         var3.setRequestProperty("Accept", "application/json");
         var3.setRequestProperty("User-Agent", "Rise-Client/6.7.10");
         if (var2 != null && !var2.trim().isEmpty()) {
            var3.setRequestProperty("X-API-Key", var2.trim());
         }

         int var4 = var3.getResponseCode();
         InputStream var14 = var4 >= 200 && var4 < 300 ? var3.getInputStream() : var3.getErrorStream();
         String var6 = a(var14);
         JsonElement var7 = var6.isEmpty() ? null : JsonParser.parseString(var6);
         if (var7 == null || !var7.isJsonObject()) {
            return new afj(var4, null, var4 == 401 ? "Invalid Localts API key" : "Localts API returned HTTP " + var4);
         }

         var8 = new afj(var4, var7.getAsJsonObject(), "");
      } catch (Exception var12) {
         return new afj(0, null, "Unable to reach Localts API");
      } finally {
         if (var3 != null) {
            var3.disconnect();
         }
      }

      return var8;
   }

   private static String a(InputStream var0) {
      try {
      if (var0 == null) {
         return "";
      } else {
         StringBuilder var1 = new StringBuilder();

         String var3;
         try (BufferedReader var2 = new BufferedReader(new InputStreamReader(var0, StandardCharsets.UTF_8))) {
            while ((var3 = var2.readLine()) != null) {
               var1.append(var3);
            }
         }

         return var1.toString();
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   private static boolean c(JsonObject var0) {
      return var0.has("success") && !var0.get("success").isJsonNull() && var0.get("success").getAsBoolean();
   }

   private static String a(JsonObject var0, String var1) {
      return var0.has("error") && !var0.get("error").isJsonNull() ? var0.get("error").getAsString() : var1;
   }

   private static String b(JsonObject var0, String var1) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : "";
   }

   private static int c(JsonObject var0, String var1) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsInt() : 0;
   }

   private static int d(JsonObject var0, String var1) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsInt() : 0;
   }

   private static JsonArray e(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).isJsonArray() ? var0.getAsJsonArray(var1) : new JsonArray();
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
