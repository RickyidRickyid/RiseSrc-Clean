package net.minecraft.pathfinding;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.p;
import net.minecraft.entity.monster.au;
import net.minecraft.init.Blocks;
import net.minecraft.util.Vec3;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class f extends d {
   protected net.minecraft.world.pathfinder.c djy;
   private boolean djz;

   public f(p var1, World var2) {
      super(var1, var2);
   }

   @Override
   protected c ajr() {
      this.djy = new net.minecraft.world.pathfinder.c();
      this.djy.bT(true);
      return new c(this.djy);
   }

   @Override
   protected boolean ajz() {
      return this.cAC.aO || this.ajF() && this.ajA() || this.cAC.isRiding() && this.cAC instanceof au && this.cAC.cva instanceof net.minecraft.entity.passive.d;
   }

   @Override
   protected Vec3 ajy() {
      return new Vec3(this.cAC.gW, (double)this.ajC(), this.cAC.gY);
   }

   private int ajC() {
      if (this.cAC.isInWater() && this.ajF()) {
         int var1 = (int)this.cAC.Ve().dwY;
         Block var2 = this.bes.L(new net.minecraft.util.b(bt.aI(this.cAC.gW), var1, bt.aI(this.cAC.gY))).dg();
         int var3 = 0;

         while (var2 == Blocks.cOA || var2 == Blocks.cOB) {
            var2 = this.bes.L(new net.minecraft.util.b(bt.aI(this.cAC.gW), ++var1, bt.aI(this.cAC.gY))).dg();
            if (++var3 > 16) {
               return (int)this.cAC.Ve().dwY;
            }
         }

         return var1;
      } else {
         return (int)(this.cAC.Ve().dwY + 0.5);
      }
   }

   @Override
   protected void ajB() {
      super.ajB();
      if (this.djz) {
         if (this.bes.aM(new net.minecraft.util.b(bt.aI(this.cAC.gW), (int)(this.cAC.Ve().dwY + 0.5), bt.aI(this.cAC.gY)))) {
            return;
         }

         for (int var1 = 0; var1 < this.djq.ajp(); var1++) {
            h var2 = this.djq.gG(var1);
            if (this.bes.aM(new net.minecraft.util.b(var2.djA, var2.djB, var2.djC))) {
               this.djq.gH(var1 - 1);
               return;
            }
         }
      }
   }

   @Override
   protected boolean a(Vec3 var1, Vec3 var2, int var3, int var4, int var5) {
      int var6 = bt.aI(var1.dDW);
      int var7 = bt.aI(var1.dDY);
      double var8 = var2.dDW - var1.dDW;
      double var10 = var2.dDY - var1.dDY;
      double var12 = var8 * var8 + var10 * var10;
      if (var12 < 1.0E-8) {
         return false;
      } else {
         double var14 = 1.0 / Math.sqrt(var12);
         var8 *= var14;
         var10 *= var14;
         var3 += 2;
         var5 += 2;
         if (!this.a(var6, (int)var1.dDX, var7, var3, var4, var5, var1, var8, var10)) {
            return false;
         } else {
            var3 -= 2;
            var5 -= 2;
            double var16 = 1.0 / Math.abs(var8);
            double var18 = 1.0 / Math.abs(var10);
            double var20 = (double)(var6 * 1) - var1.dDW;
            double var22 = (double)(var7 * 1) - var1.dDY;
            if (var8 >= 0.0) {
               var20++;
            }

            if (var10 >= 0.0) {
               var22++;
            }

            var20 /= var8;
            var22 /= var10;
            int var24 = var8 < 0.0 ? -1 : 1;
            int var25 = var10 < 0.0 ? -1 : 1;
            int var26 = bt.aI(var2.dDW);
            int var27 = bt.aI(var2.dDY);
            int var28 = var26 - var6;
            int var29 = var27 - var7;

            while (var28 * var24 > 0 || var29 * var25 > 0) {
               if (var20 < var22) {
                  var20 += var16;
                  var6 += var24;
                  var28 = var26 - var6;
               } else {
                  var22 += var18;
                  var7 += var25;
                  var29 = var27 - var7;
               }

               if (!this.a(var6, (int)var1.dDX, var7, var3, var4, var5, var1, var8, var10)) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   private boolean a(int var1, int var2, int var3, int var4, int var5, int var6, Vec3 var7, double var8, double var10) {
      int var12 = var1 - var4 / 2;
      int var13 = var3 - var6 / 2;
      if (!this.b(var12, var2, var13, var4, var5, var6, var7, var8, var10)) {
         return false;
      } else {
         for (int var14 = var12; var14 < var12 + var4; var14++) {
            for (int var15 = var13; var15 < var13 + var6; var15++) {
               double var16 = (double)var14 + 0.5 - var7.dDW;
               double var18 = (double)var15 + 0.5 - var7.dDY;
               if (var16 * var8 + var18 * var10 >= 0.0) {
                  Block var20 = this.bes.L(new net.minecraft.util.b(var14, var2 - 1, var15)).dg();
                  Material var21 = var20.xO();
                  if (var21 == Material.bhM) {
                     return false;
                  }

                  if (var21 == Material.bhT && !this.cAC.isInWater()) {
                     return false;
                  }

                  if (var21 == Material.bhU) {
                     return false;
                  }
               }
            }
         }

         return true;
      }
   }

   private boolean b(int var1, int var2, int var3, int var4, int var5, int var6, Vec3 var7, double var8, double var10) {
      for (net.minecraft.util.b var13 : net.minecraft.util.b.b(
         new net.minecraft.util.b(var1, var2, var3), new net.minecraft.util.b(var1 + var4 - 1, var2 + var5 - 1, var3 + var6 - 1)
      )) {
         double var14 = (double)var13.xf() + 0.5 - var7.dDW;
         double var16 = (double)var13.xj() + 0.5 - var7.dDY;
         if (var14 * var8 + var16 * var10 >= 0.0) {
            Block var18 = this.bes.L(var13).dg();
            if (!var18.a((l)this.bes, var13)) {
               return false;
            }
         }
      }

      return true;
   }

   public void bR(boolean var1) {
      this.djy.bR(var1);
   }

   public boolean ajD() {
      return this.djy.ajD();
   }

   public void bS(boolean var1) {
      this.djy.bS(var1);
   }

   public void bT(boolean var1) {
      this.djy.bT(var1);
   }

   public boolean ajE() {
      return this.djy.ajE();
   }

   public void bU(boolean var1) {
      this.djy.bU(var1);
   }

   public boolean ajF() {
      return this.djy.ajF();
   }

   public void bV(boolean var1) {
      this.djz = var1;
   }
}
