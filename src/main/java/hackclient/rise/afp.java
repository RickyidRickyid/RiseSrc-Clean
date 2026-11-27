package hackclient.rise;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import javax.net.ssl.HttpsURLConnection;

public class afp {
   private static final String aJs = "https://raw.githubusercontent.com/jeanphorn/wordlist/master/usernames.txt";

   public static String[] tg() {
      try {
         HttpsURLConnection var0 = (HttpsURLConnection)new URL("https://raw.githubusercontent.com/jeanphorn/wordlist/master/usernames.txt").openConnection();
         var0.addRequestProperty("User-Agent", "Mozilla/5.0");
         int var1 = var0.getResponseCode();
         boolean var2 = var1 / 100 != 2 && var1 / 100 != 3;
         InputStream var3 = var2 ? var0.getErrorStream() : var0.getInputStream();
         if (var3 == null) {
            return null;
         } else {
            BufferedReader var4 = new BufferedReader(new InputStreamReader(var3));
            StringBuilder var5 = new StringBuilder();

            String var6;
            while ((var6 = var4.readLine()) != null) {
               var5.append(var6).append(System.lineSeparator());
            }

            var4.close();
            return var5.toString().split(System.lineSeparator());
         }
      } catch (IOException var7) {
         var7.printStackTrace();
         return null;
      }
   }

   public static String th() {
      String[] var0 = ak(1);
      return var0 == null ? null : var0[0];
   }

   public static String[] ak(int var0) {
      String[] var1 = tg();
      if (var1 == null) {
         return null;
      } else {
         String[] var2 = new String[var0];
         List var3 = Arrays.stream(var1).filter(var0x -> var0x.length() >= 3 && var0x.length() <= 6).collect(Collectors.toList());

         for (int var4 = 0; var4 < var0; var4++) {
            String var5 = (String)var3.get((int)(Math.random() * (double)var3.size()));
            String var6 = (String)var3.get((int)(Math.random() * (double)var3.size()));
            String var7 = B(var5, var6);
            var2[var4] = by(var7);
         }

         return var2;
      }
   }

   private static String B(String var0, String var1) {
      int var2 = (int)(Math.random() * 4.0);
      switch (var2) {
         case 0:
            return var0 + "_" + var1;
         case 1:
            return var0 + var1.substring(0, 2) + (int)(Math.random() * 100.0);
         case 2:
            int var6 = (int)(Math.random() * (double)Math.min(var0.length(), var1.length()));
            return var0.substring(0, var6) + "_" + var1.substring(var6);
         case 3:
            StringBuilder var3 = new StringBuilder(var0).append(var1);
            int var4 = (int)(Math.random() * (double)var3.length());
            int var5 = (int)(Math.random() * (double)var3.length());
            var3.insert(var4, "_");
            var3.insert(var5, (int)(Math.random() * 100.0));
            return var3.toString();
         default:
            return var0 + var1;
      }
   }

   private static String by(String var0) {
      double var1 = 0.125;
      double var3 = 0.25;
      char[] var5 = var0.toCharArray();

      for (int var6 = 0; var6 < var5.length; var6++) {
         char var7 = var5[var6];
         if ((var6 == 0 || (var5[var6 - 1] == '_' || Character.isDigit(var5[var6 - 1])) && Character.isLetter(var7)) && Math.random() < var3) {
            var5[var6] = Character.toUpperCase(var7);
         } else {
            char var8 = Character.toLowerCase(var7);
            char var9 = a(var8);
            if (var9 != var8 && Math.random() < var1) {
               var5[var6] = var9;
               var1 *= 0.5;
            }
         }
      }

      return new String(var5);
   }

   private static char a(char var0) {
      if (var0 == 'a') {
         return '4';
      } else if (var0 == 'e') {
         return '3';
      } else if (var0 == 'i') {
         return '1';
      } else if (var0 == 'o') {
         return '0';
      } else {
         return var0 == 't' ? '7' : var0;
      }
   }
}
