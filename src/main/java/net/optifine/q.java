package net.optifine;

import net.minecraft.util.Vec3;

public class q {
   private Vec3 ebh = null;
   private long ebi = System.currentTimeMillis();

   public Vec3 at(double var1, double var3, double var5) {
      if (this.ebh == null) {
         this.ebh = new Vec3(var1, var3, var5);
         return this.ebh;
      } else {
         long var7 = System.currentTimeMillis();
         long var9 = var7 - this.ebi;
         if (var9 == 0L) {
            return this.ebh;
         } else {
            this.ebi = var7;
            if (Math.abs(var1 - this.ebh.dDW) < 0.004 && Math.abs(var3 - this.ebh.dDX) < 0.004 && Math.abs(var5 - this.ebh.dDY) < 0.004) {
               return this.ebh;
            } else {
               double var11 = (double)var9 * 0.001;
               var11 = net.minecraft.src.a.ad(var11, 0.0, 1.0);
               double var13 = var1 - this.ebh.dDW;
               double var15 = var3 - this.ebh.dDX;
               double var17 = var5 - this.ebh.dDY;
               double var19 = this.ebh.dDW + var13 * var11;
               double var21 = this.ebh.dDX + var15 * var11;
               double var23 = this.ebh.dDY + var17 * var11;
               this.ebh = new Vec3(var19, var21, var23);
               return this.ebh;
            }
         }
      }
   }
}
