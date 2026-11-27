package net.optifine.render;

import net.minecraft.client.renderer.GlStateManager;

public class b {
   public static final int ewD = 0;
   public static final int ewE = 1;
   public static final int ewF = 2;
   public static final int ewG = 3;
   public static final int ewH = 4;
   public static final int ewI = 5;
   public static final int ewJ = 6;
   public static final int ewK = 7;
   public static final int ewL = 8;
   public static final int ewM = 1;

   public static int iA(String var0) {
      if (var0 == null) {
         return 1;
      } else {
         var0 = var0.toLowerCase().trim();
         if (var0.equals("alpha")) {
            return 0;
         } else if (var0.equals("add")) {
            return 1;
         } else if (var0.equals("subtract")) {
            return 2;
         } else if (var0.equals("multiply")) {
            return 3;
         } else if (var0.equals("dodge")) {
            return 4;
         } else if (var0.equals("burn")) {
            return 5;
         } else if (var0.equals("screen")) {
            return 6;
         } else if (var0.equals("overlay")) {
            return 7;
         } else if (var0.equals("replace")) {
            return 8;
         } else {
            net.minecraft.src.a.warn("Unknown blend: " + var0);
            return 1;
         }
      }
   }

   public static void i(int var0, float var1) {
      switch (var0) {
         case 0:
            GlStateManager.Kk();
            GlStateManager.uk();
            GlStateManager.R(770, 771);
            GlStateManager.e(1.0F, 1.0F, 1.0F, var1);
            break;
         case 1:
            GlStateManager.Kk();
            GlStateManager.uk();
            GlStateManager.R(770, 1);
            GlStateManager.e(1.0F, 1.0F, 1.0F, var1);
            break;
         case 2:
            GlStateManager.Kk();
            GlStateManager.uk();
            GlStateManager.R(775, 0);
            GlStateManager.e(var1, var1, var1, 1.0F);
            break;
         case 3:
            GlStateManager.Kk();
            GlStateManager.uk();
            GlStateManager.R(774, 771);
            GlStateManager.e(var1, var1, var1, var1);
            break;
         case 4:
            GlStateManager.Kk();
            GlStateManager.uk();
            GlStateManager.R(1, 1);
            GlStateManager.e(var1, var1, var1, 1.0F);
            break;
         case 5:
            GlStateManager.Kk();
            GlStateManager.uk();
            GlStateManager.R(0, 769);
            GlStateManager.e(var1, var1, var1, 1.0F);
            break;
         case 6:
            GlStateManager.Kk();
            GlStateManager.uk();
            GlStateManager.R(1, 769);
            GlStateManager.e(var1, var1, var1, 1.0F);
            break;
         case 7:
            GlStateManager.Kk();
            GlStateManager.uk();
            GlStateManager.R(774, 768);
            GlStateManager.e(var1, var1, var1, 1.0F);
            break;
         case 8:
            GlStateManager.uf();
            GlStateManager.ul();
            GlStateManager.e(1.0F, 1.0F, 1.0F, var1);
      }

      GlStateManager.Kz();
   }

   public static void ch(float var0) {
      GlStateManager.Kk();
      GlStateManager.uk();
      GlStateManager.R(770, 1);
      GlStateManager.e(1.0F, 1.0F, 1.0F, var0);
   }
}
