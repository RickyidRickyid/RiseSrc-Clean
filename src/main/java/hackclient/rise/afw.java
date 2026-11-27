package hackclient.rise;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class afw {
   private static final Gson aKt = new Gson();
   private static final String aKu = "http://alts.russia-games.eu/api/v1/accounts";
   private static final String aKv = "http://alts.russia-games.eu/api/v1/login";
   public static String aKw = "api-token";

   public static afy[] tG() {
      try {
         HttpURLConnection var0 = (HttpURLConnection)new URL("http://alts.russia-games.eu/api/v1/accounts").openConnection();
         var0.setRequestProperty("Content-Type", "application/json");
         var0.setRequestProperty("Accept", "application/json");
         var0.setRequestProperty("Accept-Charset", "UTF-8");
         var0.setRequestMethod("POST");
         JsonObject var1 = new JsonObject();
         var1.addProperty("api-token", aKw);
         var0.setDoOutput(true);
         var0.getOutputStream().write(aKt.toJson(var1).getBytes());
         var0.connect();
         BufferedReader var2 = new BufferedReader(new InputStreamReader(var0.getInputStream()));
         StringBuilder var3 = new StringBuilder();

         String var4;
         while ((var4 = var2.readLine()) != null) {
            var3.append(var4);
         }

         var1 = JsonParser.parseString(var3.toString()).getAsJsonObject();
         JsonArray var11 = var1.get("accounts").getAsJsonArray();
         afy[] var5 = new afy[var11.size()];
         if (var5.length == 0) {
            return null;
         } else {
            for (int var6 = 0; var6 < var11.size(); var6++) {
               JsonObject var7 = var11.get(var6).getAsJsonObject();
               afy var8 = (afy)aKt.fromJson(var7, afy.class);
               var5[var6] = var8;
            }

            return var5;
         }
      } catch (IOException var9) {
         var9.printStackTrace();
         return null;
      }
   }

   public static String am(int var0) {
      try {
         HttpURLConnection var1 = (HttpURLConnection)new URL("http://alts.russia-games.eu/api/v1/login").openConnection();
         var1.setRequestProperty("Content-Type", "application/json");
         var1.setRequestProperty("Accept", "application/json");
         var1.setRequestProperty("Accept-Charset", "UTF-8");
         var1.setRequestMethod("POST");
         JsonObject var2 = new JsonObject();
         var2.addProperty("api-token", aKw);
         var2.addProperty("id", var0);
         var1.setDoOutput(true);
         var1.getOutputStream().write(aKt.toJson(var2).getBytes());
         var1.connect();
         BufferedReader var3 = new BufferedReader(new InputStreamReader(var1.getInputStream()));
         StringBuilder var4 = new StringBuilder();

         String var5;
         while ((var5 = var3.readLine()) != null) {
            var4.append(var5);
         }

         var2 = JsonParser.parseString(var4.toString()).getAsJsonObject();
         if (var2.has("access_token")) {
            return var2.get("access_token").getAsString();
         }
      } catch (IOException var6) {
         var6.printStackTrace();
      }

      return null;
   }
}
