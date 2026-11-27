package net.optifine;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class l {
   private static final int eaR = 0;
   private static final int eaS = 1;
   private static final int eaT = 2;
   private static final int eaU = 3;
   private static final int eaV = 4;

   public static BakedQuad[] a(int var0, i var1, int var2, BakedQuad var3, net.optifine.render.g var4) {
      if (var1.dZi != null && var0 >= 0 && var0 < var1.dZi.length) {
         int var5 = var1.dZi[var0];
         if (var5 >= 0 && var5 <= var1.dZr.length) {
            return a(var5, var1.dZr, var3, var4);
         }
      }

      switch (var0) {
         case 1:
            return a(0, 3, var1.dZr, var2, var3, var4);
         case 2:
            return a(3, var1.dZr, var3, var4);
         case 3:
            return a(3, 0, var1.dZr, var2, var3, var4);
         case 4:
            return a(0, 3, 2, 4, var1.dZr, var2, var3, var4);
         case 5:
            return a(3, 0, 4, 2, var1.dZr, var2, var3, var4);
         case 6:
            return a(2, 4, 2, 4, var1.dZr, var2, var3, var4);
         case 7:
            return a(3, 3, 4, 4, var1.dZr, var2, var3, var4);
         case 8:
            return a(4, 1, 4, 4, var1.dZr, var2, var3, var4);
         case 9:
            return a(4, 4, 4, 1, var1.dZr, var2, var3, var4);
         case 10:
            return a(1, 4, 1, 4, var1.dZr, var2, var3, var4);
         case 11:
            return a(1, 1, 4, 4, var1.dZr, var2, var3, var4);
         case 12:
            return b(0, 2, var1.dZr, var2, var3, var4);
         case 13:
            return a(0, 3, 2, 1, var1.dZr, var2, var3, var4);
         case 14:
            return b(3, 1, var1.dZr, var2, var3, var4);
         case 15:
            return a(3, 0, 1, 2, var1.dZr, var2, var3, var4);
         case 16:
            return a(2, 4, 0, 3, var1.dZr, var2, var3, var4);
         case 17:
            return a(4, 2, 3, 0, var1.dZr, var2, var3, var4);
         case 18:
            return a(4, 4, 3, 3, var1.dZr, var2, var3, var4);
         case 19:
            return a(4, 2, 4, 2, var1.dZr, var2, var3, var4);
         case 20:
            return a(1, 4, 4, 4, var1.dZr, var2, var3, var4);
         case 21:
            return a(4, 4, 1, 4, var1.dZr, var2, var3, var4);
         case 22:
            return a(4, 4, 1, 1, var1.dZr, var2, var3, var4);
         case 23:
            return a(4, 1, 4, 1, var1.dZr, var2, var3, var4);
         case 24:
            return a(2, var1.dZr, var3, var4);
         case 25:
            return a(2, 1, var1.dZr, var2, var3, var4);
         case 26:
            return a(1, var1.dZr, var3, var4);
         case 27:
            return a(1, 2, var1.dZr, var2, var3, var4);
         case 28:
            return a(2, 4, 2, 1, var1.dZr, var2, var3, var4);
         case 29:
            return a(3, 3, 1, 4, var1.dZr, var2, var3, var4);
         case 30:
            return a(2, 1, 2, 4, var1.dZr, var2, var3, var4);
         case 31:
            return a(3, 3, 4, 1, var1.dZr, var2, var3, var4);
         case 32:
            return a(1, 1, 1, 4, var1.dZr, var2, var3, var4);
         case 33:
            return a(1, 1, 4, 1, var1.dZr, var2, var3, var4);
         case 34:
            return a(4, 1, 1, 4, var1.dZr, var2, var3, var4);
         case 35:
            return a(1, 4, 4, 1, var1.dZr, var2, var3, var4);
         case 36:
            return b(2, 0, var1.dZr, var2, var3, var4);
         case 37:
            return a(2, 1, 0, 3, var1.dZr, var2, var3, var4);
         case 38:
            return b(1, 3, var1.dZr, var2, var3, var4);
         case 39:
            return a(1, 2, 3, 0, var1.dZr, var2, var3, var4);
         case 40:
            return a(4, 1, 3, 3, var1.dZr, var2, var3, var4);
         case 41:
            return a(1, 2, 4, 2, var1.dZr, var2, var3, var4);
         case 42:
            return a(1, 4, 3, 3, var1.dZr, var2, var3, var4);
         case 43:
            return a(4, 2, 1, 2, var1.dZr, var2, var3, var4);
         case 44:
            return a(1, 4, 1, 1, var1.dZr, var2, var3, var4);
         case 45:
            return a(4, 1, 1, 1, var1.dZr, var2, var3, var4);
         case 46:
            return a(4, var1.dZr, var3, var4);
         default:
            return a(0, var1.dZr, var3, var4);
      }
   }

   private static BakedQuad[] a(int var0, int var1, TextureAtlasSprite[] var2, int var3, BakedQuad var4, net.optifine.render.g var5) {
      return a(m.ebc, var0, m.eaY, var1, var2, var3, var4, var5);
   }

   private static BakedQuad[] b(int var0, int var1, TextureAtlasSprite[] var2, int var3, BakedQuad var4, net.optifine.render.g var5) {
      return a(m.eaW, var0, m.eba, var1, var2, var3, var4, var5);
   }

   private static BakedQuad[] a(int var0, int var1, int var2, int var3, TextureAtlasSprite[] var4, int var5, BakedQuad var6, net.optifine.render.g var7) {
      return var0 == var1
         ? (var2 == var3 ? a(m.eaW, var0, m.eba, var2, var4, var5, var6, var7) : a(m.eaW, var0, m.ebb, var2, m.eaZ, var3, var4, var5, var6, var7))
         : (
            var2 == var3
               ? a(m.ebd, var0, m.eaX, var1, m.eba, var2, var4, var5, var6, var7)
               : (
                  var0 == var2
                     ? (var1 == var3 ? a(m.ebc, var0, m.eaY, var1, var4, var5, var6, var7) : a(m.ebc, var0, m.eaX, var1, m.eaZ, var3, var4, var5, var6, var7))
                     : (
                        var1 == var3
                           ? a(m.ebd, var0, m.ebb, var2, m.eaY, var1, var4, var5, var6, var7)
                           : a(m.ebd, var0, m.eaX, var1, m.ebb, var2, m.eaZ, var3, var4, var5, var6, var7)
                     )
               )
         );
   }

   private static BakedQuad[] a(int var0, TextureAtlasSprite[] var1, BakedQuad var2, net.optifine.render.g var3) {
      TextureAtlasSprite var4 = var1[var0];
      return j.a(var4, var2, var3);
   }

   private static BakedQuad[] a(m var0, int var1, m var2, int var3, TextureAtlasSprite[] var4, int var5, BakedQuad var6, net.optifine.render.g var7) {
      BakedQuad var8 = a(var4[var1], var0, var5, var6, var7);
      BakedQuad var9 = a(var4[var3], var2, var5, var6, var7);
      return var7.a(var8, var9);
   }

   private static BakedQuad[] a(
      m var0, int var1, m var2, int var3, m var4, int var5, TextureAtlasSprite[] var6, int var7, BakedQuad var8, net.optifine.render.g var9
   ) {
      BakedQuad var10 = a(var6[var1], var0, var7, var8, var9);
      BakedQuad var11 = a(var6[var3], var2, var7, var8, var9);
      BakedQuad var12 = a(var6[var5], var4, var7, var8, var9);
      return var9.a(var10, var11, var12);
   }

   private static BakedQuad[] a(
      m var0, int var1, m var2, int var3, m var4, int var5, m var6, int var7, TextureAtlasSprite[] var8, int var9, BakedQuad var10, net.optifine.render.g var11
   ) {
      BakedQuad var12 = a(var8[var1], var0, var9, var10, var11);
      BakedQuad var13 = a(var8[var3], var2, var9, var10, var11);
      BakedQuad var14 = a(var8[var5], var4, var9, var10, var11);
      BakedQuad var15 = a(var8[var7], var6, var9, var10, var11);
      return var11.a(var12, var13, var14, var15);
   }

   private static BakedQuad a(TextureAtlasSprite var0, m var1, int var2, BakedQuad var3, net.optifine.render.g var4) {
      switch (var1) {
         case eaW:
            return a(var0, var1, 0, 0, 16, 8, var2, var3, var4);
         case eaX:
            return a(var0, var1, 8, 0, 16, 8, var2, var3, var4);
         case eaY:
            return a(var0, var1, 8, 0, 16, 16, var2, var3, var4);
         case eaZ:
            return a(var0, var1, 8, 8, 16, 16, var2, var3, var4);
         case eba:
            return a(var0, var1, 0, 8, 16, 16, var2, var3, var4);
         case ebb:
            return a(var0, var1, 0, 8, 8, 16, var2, var3, var4);
         case ebc:
            return a(var0, var1, 0, 0, 8, 16, var2, var3, var4);
         case ebd:
            return a(var0, var1, 0, 0, 8, 8, var2, var3, var4);
         default:
            return var3;
      }
   }

   private static BakedQuad a(TextureAtlasSprite var0, m var1, int var2, int var3, int var4, int var5, int var6, BakedQuad var7, net.optifine.render.g var8) {
      Map[][] var9 = j.aBb();
      if (var9 == null) {
         return var7;
      } else {
         int var10 = var0.OV();
         if (var10 >= 0 && var10 < var9.length) {
            Map[] var11 = var9[var10];
            if (var11 == null) {
               var11 = new Map[m.ebe.length];
               var9[var10] = var11;
            }

            Object var12 = var11[var1.ordinal()];
            if (var12 == null) {
               var12 = new IdentityHashMap(1);
               var11[var1.ordinal()] = (Map)var12;
            }

            BakedQuad var13 = (BakedQuad)var12.get(var7);
            if (var13 == null) {
               var13 = a(var7, var0, var6, var2, var3, var4, var5);
               var12.put(var7, var13);
            }

            return var13;
         } else {
            return var7;
         }
      }
   }

   private static BakedQuad a(BakedQuad var0, TextureAtlasSprite var1, int var2, int var3, int var4, int var5, int var6) {
      int[] var7 = (int[])var0.MB().clone();
      TextureAtlasSprite var8 = var0.MA();

      for (int var9 = 0; var9 < 4; var9++) {
         a(var7, var9, var8, var1, var2, var3, var4, var5, var6);
      }

      return new BakedQuad(var7, var0.MD(), var0.ME(), var1);
   }

   private static void a(int[] var0, int var1, TextureAtlasSprite var2, TextureAtlasSprite var3, int var4, int var5, int var6, int var7, int var8) {
      int var9 = var0.length / 4;
      int var10 = var9 * var1;
      float var11 = Float.intBitsToFloat(var0[var10 + 4]);
      float var12 = Float.intBitsToFloat(var0[var10 + 4 + 1]);
      double var13 = var2.aD(var11);
      double var15 = var2.aE(var12);
      float var17 = Float.intBitsToFloat(var0[var10 + 0]);
      float var18 = Float.intBitsToFloat(var0[var10 + 1]);
      float var19 = Float.intBitsToFloat(var0[var10 + 2]);
      float var20;
      float var21;
      switch (var4) {
         case 0:
            var20 = var17;
            var21 = 1.0F - var19;
            break;
         case 1:
            var20 = var17;
            var21 = var19;
            break;
         case 2:
            var20 = 1.0F - var17;
            var21 = 1.0F - var18;
            break;
         case 3:
            var20 = var17;
            var21 = 1.0F - var18;
            break;
         case 4:
            var20 = var19;
            var21 = 1.0F - var18;
            break;
         case 5:
            var20 = 1.0F - var19;
            var21 = 1.0F - var18;
            break;
         default:
            return;
      }

      float var22 = 15.968F;
      float var23 = 15.968F;
      if (var13 < (double)var5) {
         var20 = (float)((double)var20 + ((double)var5 - var13) / 15.968F);
         var13 = (double)var5;
      }

      if (var13 > (double)var7) {
         var20 = (float)((double)var20 - (var13 - (double)var7) / 15.968F);
         var13 = (double)var7;
      }

      if (var15 < (double)var6) {
         var21 = (float)((double)var21 + ((double)var6 - var15) / 15.968F);
         var15 = (double)var6;
      }

      if (var15 > (double)var8) {
         var21 = (float)((double)var21 - (var15 - (double)var8) / 15.968F);
         var15 = (double)var8;
      }

      switch (var4) {
         case 0:
            var17 = var20;
            var19 = 1.0F - var21;
            break;
         case 1:
            var17 = var20;
            var19 = var21;
            break;
         case 2:
            var17 = 1.0F - var20;
            var18 = 1.0F - var21;
            break;
         case 3:
            var17 = var20;
            var18 = 1.0F - var21;
            break;
         case 4:
            var19 = var20;
            var18 = 1.0F - var21;
            break;
         case 5:
            var19 = 1.0F - var20;
            var18 = 1.0F - var21;
            break;
         default:
            return;
      }

      var0[var10 + 4] = Float.floatToRawIntBits(var3.ao(var13));
      var0[var10 + 4 + 1] = Float.floatToRawIntBits(var3.ap(var15));
      var0[var10 + 0] = Float.floatToRawIntBits(var17);
      var0[var10 + 1] = Float.floatToRawIntBits(var18);
      var0[var10 + 2] = Float.floatToRawIntBits(var19);
   }
}
