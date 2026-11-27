package hackclient.rise;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import javax.net.ssl.HttpsURLConnection;

public class akr {
   public static String a(String var0, String var1, boolean var2) {
      try {
         HttpsURLConnection var3 = (HttpsURLConnection)new URL(var0).openConnection();
         var3.addRequestProperty(
            "User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/102.0.0.0 Safari/537.36"
         );
         var3.setRequestMethod("POST");
         var3.setDoOutput(true);
         byte[] var4 = var1.getBytes(StandardCharsets.UTF_8);
         int var5 = var4.length;
         var3.setFixedLengthStreamingMode(var5);
         var3.addRequestProperty("Content-Type", var2 ? "application/json" : "application/x-www-form-urlencoded; charset=UTF-8");
         var3.addRequestProperty("Accept", "application/json");
         var3.connect();

         try (OutputStream var6 = var3.getOutputStream()) {
            var6.write(var4);
         }

         int var14 = var3.getResponseCode();
         InputStream var7 = var14 / 100 != 2 && var14 / 100 != 3 ? var3.getErrorStream() : var3.getInputStream();
         if (var7 == null) {
            System.err.println(var14 + ": " + var0);
            return null;
         } else {
            BufferedReader var8 = new BufferedReader(new InputStreamReader(var7));
            StringBuilder var10 = new StringBuilder();

            String var9;
            while ((var9 = var8.readLine()) != null) {
               var10.append(var9);
            }

            var8.close();
            return var10.toString();
         }
      } catch (Exception var13) {
         var13.printStackTrace();
         return null;
      }
   }

   public static String I(String var0, String var1) {
      try {
         HttpsURLConnection var2 = (HttpsURLConnection)new URL(var0).openConnection();
         var2.addRequestProperty(
            "User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/102.0.0.0 Safari/537.36"
         );
         var2.addRequestProperty("Accept", "application/json");
         var2.addRequestProperty("Authorization", "Bearer " + var1);
         if (var2.getResponseCode() == 200) {
            BufferedReader var7 = new BufferedReader(new InputStreamReader(var2.getInputStream()));
            StringBuilder var9 = new StringBuilder();

            String var8;
            while ((var8 = var7.readLine()) != null) {
               var9.append(var8);
            }

            return var9.toString();
         } else {
            BufferedReader var3 = new BufferedReader(new InputStreamReader(var2.getErrorStream()));
            StringBuilder var5 = new StringBuilder();

            String var4;
            while ((var4 = var3.readLine()) != null) {
               var5.append(var4);
            }

            return var5.toString();
         }
      } catch (Exception var6) {
         return null;
      }
   }
}
