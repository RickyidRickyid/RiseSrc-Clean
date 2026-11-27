package net.minecraft.pathfinding;

import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;

public class b {
   private final h[] djk;
   private int djl;
   private int djm;

   public b(h[] var1) {
      this.djk = var1;
      this.djm = var1.length;
   }

   public void ajn() {
      this.djl++;
   }

   public boolean le() {
      return this.djl >= this.djm;
   }

   public h ajo() {
      return this.djm > 0 ? this.djk[this.djm - 1] : null;
   }

   public h gG(int var1) {
      return this.djk[var1];
   }

   public int ajp() {
      return this.djm;
   }

   public void gH(int var1) {
      this.djm = var1;
   }

   public int ajq() {
      return this.djl;
   }

   public void gI(int var1) {
      this.djl = var1;
   }

   public Vec3 d(Entity var1, int var2) {
      double var3 = (double)this.djk[var2].djA + (double)((int)(var1.width + 1.0F)) * 0.5;
      double var5 = (double)this.djk[var2].djB;
      double var7 = (double)this.djk[var2].djC + (double)((int)(var1.width + 1.0F)) * 0.5;
      return new Vec3(var3, var5, var7);
   }

   public Vec3 au(Entity var1) {
      return this.d(var1, this.djl);
   }

   public boolean a(b var1) {
      if (var1 == null) {
         return false;
      } else if (var1.djk.length != this.djk.length) {
         return false;
      } else {
         for (int var2 = 0; var2 < this.djk.length; var2++) {
            if (this.djk[var2].djA != var1.djk[var2].djA || this.djk[var2].djB != var1.djk[var2].djB || this.djk[var2].djC != var1.djk[var2].djC) {
               return false;
            }
         }

         return true;
      }
   }

   public boolean m(Vec3 var1) {
      h var2 = this.ajo();
      return var2 != null && var2.djA == (int)var1.dDW && var2.djC == (int)var1.dDY;
   }
}
