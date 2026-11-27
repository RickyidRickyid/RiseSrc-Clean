package net.optifine;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.bt;

public class ba {
   public int bTX;
   public boolean egV;
   private final Map[] egW;

   public ba(String var1) {
      label59: {
         label60: {
            label61: {
               label62: {
                  super();
                  this.bTX = 1;
                  this.egV = false;
                  this.egW = new Map[8];
                  byte var3 = -1;
                  label41:
                  switch (var1.hashCode()) {
                     case 50:
                        if (var1.equals("2")) {
                           boolean var7 = true;
                           break label60;
                        }
                        break;
                     case 52:
                        if (var1.equals("4")) {
                           boolean var6 = false;
                           break label59;
                        }
                        break;
                     case 70:
                        if (var1.equals("F")) {
                           var3 = 2;
                           break label61;
                        }
                        break;
                     case 1620:
                        if (!var1.equals("2F")) {
                           break;
                        }

                        var3 = 4;
                     default:
                        switch (var3) {
                           case 0:
                              break label59;
                           case 1:
                              break label60;
                           case 2:
                              break label61;
                           case 3:
                              break label62;
                           case 4:
                              this.bTX = 2;
                              this.egV = true;
                              return;
                           default:
                              break label41;
                        }
                     case 1682:
                        if (var1.equals("4F")) {
                           var3 = 3;
                           break label62;
                        }
                  }

                  net.minecraft.src.a.warn("NaturalTextures: Unknown type: " + var1);
                  return;
               }

               this.bTX = 4;
               this.egV = true;
               return;
            }

            this.egV = true;
            return;
         }

         this.bTX = 2;
         return;
      }

      this.bTX = 4;
   }

   public boolean lI() {
      return this.bTX == 2 || this.bTX == 4 || this.egV;
   }

   public synchronized BakedQuad a(BakedQuad var1, int var2, boolean var3) {
      int var4 = var2;
      if (var3) {
         var4 = var2 | 4;
      }

      if (var4 > 0 && var4 < this.egW.length) {
         Object var5 = this.egW[var4];
         if (var5 == null) {
            var5 = new IdentityHashMap(1);
            this.egW[var4] = (Map)var5;
         }

         BakedQuad var6 = (BakedQuad)var5.get(var1);
         if (var6 == null) {
            var6 = this.b(var1, var2, var3);
            var5.put(var1, var6);
         }

         return var6;
      } else {
         return var1;
      }
   }

   private BakedQuad b(BakedQuad var1, int var2, boolean var3) {
      int[] var4 = var1.MB();
      int var5 = var1.MD();
      net.minecraft.util.ao var6 = var1.ME();
      TextureAtlasSprite var7 = var1.MA();
      if (!this.b(var1)) {
         var2 = 0;
      }

      var4 = this.a(var4, var2, var3);
      return new BakedQuad(var4, var5, var6, var7);
   }

   private int[] a(int[] var1, int var2, boolean var3) {
      int[] var4 = (int[])var1.clone();
      int var5 = 4 - var2;
      if (var3) {
         var5 += 3;
      }

      var5 %= 4;
      int var6 = var4.length / 4;

      for (int var7 = 0; var7 < 4; var7++) {
         int var8 = var7 * var6;
         int var9 = var5 * var6;
         var4[var9 + 4] = var1[var8 + 4];
         var4[var9 + 4 + 1] = var1[var8 + 4 + 1];
         if (var3) {
            if (--var5 < 0) {
               var5 = 3;
            }
         } else if (++var5 > 3) {
            var5 = 0;
         }
      }

      return var4;
   }

   private boolean b(BakedQuad var1) {
      TextureAtlasSprite var2 = var1.MA();
      float var3 = var2.OK();
      float var4 = var2.OL();
      float var5 = var4 - var3;
      float var6 = var5 / 256.0F;
      float var7 = var2.OM();
      float var8 = var2.ON();
      float var9 = var8 - var7;
      float var10 = var9 / 256.0F;
      int[] var11 = var1.MB();
      int var12 = var11.length / 4;

      for (int var13 = 0; var13 < 4; var13++) {
         int var14 = var13 * var12;
         float var15 = Float.intBitsToFloat(var11[var14 + 4]);
         float var16 = Float.intBitsToFloat(var11[var14 + 4 + 1]);
         if (!this.L(var15, var3, var6) && !this.L(var15, var4, var6)) {
            return false;
         }

         if (!this.L(var16, var7, var10) && !this.L(var16, var8, var10)) {
            return false;
         }
      }

      return true;
   }

   private boolean L(float var1, float var2, float var3) {
      float var4 = bt.bz(var1 - var2);
      return var4 < var3;
   }
}
