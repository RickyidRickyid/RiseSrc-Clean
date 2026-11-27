package net.minecraft.world;

import net.minecraft.util.bt;

public class e {
   private final f dFf;
   private final float dFg;

   public e(f var1, long var2, long var4, float var6) {
      this.dFf = var1;
      this.dFg = this.a(var1, var2, var4, var6);
   }

   public float avJ() {
      return this.dFg;
   }

   public float avK() {
      return this.dFg < 2.0F ? 0.0F : (this.dFg > 4.0F ? 1.0F : (this.dFg - 2.0F) / 2.0F);
   }

   private float a(f var1, long var2, long var4, float var6) {
      if (var1 == f.dFh) {
         return 0.0F;
      } else {
         boolean var7 = var1 == f.dFk;
         float var8 = 0.75F;
         float var9 = bt.I(((float)var2 + -72000.0F) / 1440000.0F, 0.0F, 1.0F) * 0.25F;
         var8 += var9;
         float var10 = 0.0F;
         var10 += bt.I((float)var4 / 3600000.0F, 0.0F, 1.0F) * (var7 ? 1.0F : 0.75F);
         var10 += bt.I(var6 * 0.25F, 0.0F, var9);
         if (var1 == f.dFi) {
            var10 *= 0.5F;
         }

         var8 += var10;
         return (float)var1.avL() * var8;
      }
   }
}
