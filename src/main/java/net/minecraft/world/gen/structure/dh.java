package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class dh extends dj {
   private int dVW;

   public dh() {
   }

   public dh(dk var1, int var2, Random var3, w var4, net.minecraft.util.ao var5) {
      super(var1, var2);
      this.dTZ = var5;
      this.dTY = var4;
      this.dVW = Math.max(var4.azx(), var4.azz());
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.B("Length", this.dVW);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dVW = var1.eJ("Length");
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      boolean var4 = false;

      for (int var5 = var3.nextInt(5); var5 < this.dVW - 8; var5 += 2 + var3.nextInt(5)) {
         y var6 = this.a((dk)var1, var2, var3, 0, var5);
         if (var6 != null) {
            var5 += Math.max(var6.dTY.azx(), var6.dTY.azz());
            var4 = true;
         }
      }

      for (int var7 = var3.nextInt(5); var7 < this.dVW - 8; var7 += 2 + var3.nextInt(5)) {
         y var8 = this.b((dk)var1, var2, var3, 0, var7);
         if (var8 != null) {
            var7 += Math.max(var8.dTY.azx(), var8.dTY.azz());
            var4 = true;
         }
      }

      if (var4 && var3.nextInt(3) > 0 && this.dTZ != null) {
         switch (this.dTZ) {
            case dzI:
               cx.c((dk)var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS, this.dTY.dTT, net.minecraft.util.ao.dzK, this.azE());
               break;
            case dzJ:
               cx.c((dk)var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS, this.dTY.dTW - 2, net.minecraft.util.ao.dzK, this.azE());
               break;
            case dzK:
               cx.c((dk)var1, var2, var3, this.dTY.dTR, this.dTY.dTS, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, this.azE());
               break;
            case dzL:
               cx.c((dk)var1, var2, var3, this.dTY.dTU - 2, this.dTY.dTS, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, this.azE());
         }
      }

      if (var4 && var3.nextInt(3) > 0 && this.dTZ != null) {
         switch (this.dTZ) {
            case dzI:
               cx.c((dk)var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS, this.dTY.dTT, net.minecraft.util.ao.dzL, this.azE());
               break;
            case dzJ:
               cx.c((dk)var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS, this.dTY.dTW - 2, net.minecraft.util.ao.dzL, this.azE());
               break;
            case dzK:
               cx.c((dk)var1, var2, var3, this.dTY.dTR, this.dTY.dTS, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, this.azE());
               break;
            case dzL:
               cx.c((dk)var1, var2, var3, this.dTY.dTU - 2, this.dTY.dTS, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, this.azE());
         }
      }
   }

   public static w a(dk var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6) {
      for (int var7 = 7 * net.minecraft.util.bt.b(var2, 3, 5); var7 >= 7; var7 -= 7) {
         w var8 = w.a(var3, var4, var5, 0, 0, 0, 3, 3, var7, var6);
         if (y.a(var1, var8) == null) {
            return var8;
         }
      }

      return null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      IBlockState var4 = this.F(Blocks.cOF.yz());
      IBlockState var5 = this.F(Blocks.cOw.yz());

      for (int var6 = this.dTY.dTR; var6 <= this.dTY.dTU; var6++) {
         for (int var7 = this.dTY.dTT; var7 <= this.dTY.dTW; var7++) {
            net.minecraft.util.b var8 = new net.minecraft.util.b(var6, 64, var7);
            if (var3.k(var8)) {
               var8 = var1.aT(var8).arK();
               var1.a(var8, var4, 2);
               var1.a(var8.arK(), var5, 2);
            }
         }
      }

      return true;
   }
}
