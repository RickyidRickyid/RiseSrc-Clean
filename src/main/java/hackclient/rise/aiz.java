package hackclient.rise;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class aiz {
   public static boolean cn(String var0) {
      try {
         StringBuilder var2 = new StringBuilder();
         Process var3 = Runtime.getRuntime().exec(System.getenv("windir") + "\\system32\\tasklist.exe");
         BufferedReader var4 = new BufferedReader(new InputStreamReader(var3.getInputStream()));

         String var1;
         while ((var1 = var4.readLine()) != null) {
            var2.append(var1);
         }

         var4.close();
         return var2.toString().toLowerCase().contains(var0.toLowerCase());
      } catch (IOException var5) {
         var5.printStackTrace();
         return false;
      }
   }
}
