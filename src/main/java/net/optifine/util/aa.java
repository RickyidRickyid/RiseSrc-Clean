package net.optifine.util;

import net.minecraft.util.bt;

public class aa {
   public static void main(String[] var0) {
      ab[] var1 = ab.values();

      for (int var2 = 0; var2 < var1.length; var2++) {
         ab var3 = var1[var2];
         fQ("******** " + var3 + " ***********");
         a(var3, false);
      }
   }

   private static void a(ab var0, boolean var1) {
      bt.dCp = var1;
      double var2;
      double var4;
      switch (var0) {
         case eQv:
         case eQw:
            var2 = (double)(-bt.dCj);
            var4 = (double)bt.dCj;
            break;
         case eQx:
         case eQy:
            var2 = -1.0;
            var4 = 1.0;
            break;
         default:
            return;
      }

      byte var6 = 10;

      for (int var7 = 0; var7 <= 10; var7++) {
         double var8 = var2 + (double)var7 * (var4 - var2) / 10.0;
         float var10;
         float var11;
         switch (var0) {
            case eQv:
               var10 = (float)Math.sin(var8);
               var11 = bt.bx((float)var8);
               break;
            case eQw:
               var10 = (float)Math.cos(var8);
               var11 = bt.bB((float)var8);
               break;
            case eQx:
               var10 = (float)Math.asin(var8);
               var11 = z.cn((float)var8);
               break;
            case eQy:
               var10 = (float)Math.acos(var8);
               var11 = z.co((float)var8);
               break;
            default:
               return;
         }

         fQ(String.format("%.2f, Math: %f, Helper: %f, diff: %f", var8, var10, var11, Math.abs(var10 - var11)));
      }
   }

   public static void fQ(String var0) {
      System.out.println(var0);
   }
}
