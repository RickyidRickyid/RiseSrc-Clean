package hackclient.rise;

import com.google.gson.JsonArray;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

public class aem implements aeh {
   static final boolean aHx = !aem.class.desiredAssertionStatus();

   public static String t(String var0, String var1) {
      try {
         HttpURLConnection var2 = (HttpURLConnection)new URL(var0).openConnection();
         var2.setRequestMethod(var1);
         BufferedReader var3 = new BufferedReader(new InputStreamReader(var2.getInputStream()));
         return var3.readLine();
      } catch (Exception var4) {
         var4.printStackTrace();
         return "";
      }
   }

   public static String aY(String var0) {
      try {
         HttpsURLConnection var1 = (HttpsURLConnection)new URL(var0).openConnection();
         BufferedReader var2 = new BufferedReader(new InputStreamReader(var1.getInputStream()));
         String var3 = "";
         StringBuilder var4 = new StringBuilder();

         while ((var3 = var2.readLine()) != null) {
            var4.append(var3);
         }

         return var4.toString();
      } catch (Throwable var5) {
         var5.printStackTrace();
         return null;
      }
   }

   public static JsonArray aZ(String var0) {
      String var1 = aY(var0);
      if (!aHx && var1 == null) {
         throw new AssertionError();
      } else {
         return (JsonArray)a.a.A().fromJson(var1, JsonArray.class);
      }
   }
}
