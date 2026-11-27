package net.optifine.expr;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class v {
   public static void main(String[] var0) {
      d var1 = new d(null);

      while (true) {
         try {
            InputStreamReader var2 = new InputStreamReader(System.in);
            BufferedReader var3 = new BufferedReader(var2);
            String var4 = var3.readLine();
            if (var4.length() <= 0) {
               return;
            }

            l var5 = var1.ij(var4);
            if (var5 instanceof o var6) {
               float var7 = var6.aDd();
               System.out.println(var7 + "");
            }

            if (var5 instanceof m var9) {
               boolean var10 = var9.aDf();
               System.out.println(var10 + "");
            }
         } catch (Exception var8) {
            var8.printStackTrace();
         }
      }
   }
}
