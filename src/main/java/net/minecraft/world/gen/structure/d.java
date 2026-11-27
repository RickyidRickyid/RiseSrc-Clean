package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.world.World;

abstract class d extends y {
   protected int dTc;
   protected int dTd;
   protected int dTe;
   protected int dTf = -1;

   public d() {
   }

   protected d(Random var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      super(0);
      this.dTc = var5;
      this.dTd = var6;
      this.dTe = var7;
      this.dTZ = net.minecraft.util.ar.dAj.g(var1);
      switch (this.dTZ) {
         case dzI:
         case dzJ:
            this.dTY = new w(var2, var3, var4, var2 + var5 - 1, var3 + var6 - 1, var4 + var7 - 1);
            break;
         default:
            this.dTY = new w(var2, var3, var4, var2 + var7 - 1, var3 + var6 - 1, var4 + var5 - 1);
      }
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      var1.B("Width", this.dTc);
      var1.B("Height", this.dTd);
      var1.B("Depth", this.dTe);
      var1.B("HPos", this.dTf);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      this.dTc = var1.eJ("Width");
      this.dTd = var1.eJ("Height");
      this.dTe = var1.eJ("Depth");
      this.dTf = var1.eJ("HPos");
   }

   protected boolean a(World var1, w var2, int var3) {
      if (this.dTf >= 0) {
         return true;
      } else {
         int var4 = 0;
         int var5 = 0;
         net.minecraft.util.g var6 = new net.minecraft.util.g();

         for (int var7 = this.dTY.dTT; var7 <= this.dTY.dTW; var7++) {
            for (int var8 = this.dTY.dTR; var8 <= this.dTY.dTU; var8++) {
               var6.E(var8, 64, var7);
               if (var2.k(var6)) {
                  var4 += Math.max(var1.aT(var6).xg(), var1.dGB.awN());
                  var5++;
               }
            }
         }

         if (var5 == 0) {
            return false;
         } else {
            this.dTf = var4 / var5;
            this.dTY.ad(0, this.dTf - this.dTY.dTS + var3, 0);
            return true;
         }
      }
   }
}
