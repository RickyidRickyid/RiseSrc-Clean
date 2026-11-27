package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockSandStone$EnumType;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

abstract class dm extends y {
   protected int dWh = -1;
   private int dWi;
   private boolean dWj;

   public dm() {
   }

   protected dm(dk var1, int var2) {
      super(var2);
      if (var1 != null) {
         this.dWj = var1.dWc;
      }
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      var1.B("HPos", this.dWh);
      var1.B("VCount", this.dWi);
      var1.o("Desert", this.dWj);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      this.dWh = var1.eJ("HPos");
      this.dWi = var1.eJ("VCount");
      this.dWj = var1.eR("Desert");
   }

   protected y a(dk var1, List<y> var2, Random var3, int var4, int var5) {
      if (this.dTZ != null) {
         switch (this.dTZ) {
            case dzI:
               return cx.b(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS + var4, this.dTY.dTT + var5, net.minecraft.util.ao.dzK, this.azE());
            case dzJ:
               return cx.b(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS + var4, this.dTY.dTT + var5, net.minecraft.util.ao.dzK, this.azE());
            case dzK:
               return cx.b(var1, var2, var3, this.dTY.dTR + var5, this.dTY.dTS + var4, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, this.azE());
            case dzL:
               return cx.b(var1, var2, var3, this.dTY.dTR + var5, this.dTY.dTS + var4, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, this.azE());
         }
      }

      return null;
   }

   protected y b(dk var1, List<y> var2, Random var3, int var4, int var5) {
      if (this.dTZ != null) {
         switch (this.dTZ) {
            case dzI:
               return cx.b(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS + var4, this.dTY.dTT + var5, net.minecraft.util.ao.dzL, this.azE());
            case dzJ:
               return cx.b(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS + var4, this.dTY.dTT + var5, net.minecraft.util.ao.dzL, this.azE());
            case dzK:
               return cx.b(var1, var2, var3, this.dTY.dTR + var5, this.dTY.dTS + var4, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, this.azE());
            case dzL:
               return cx.b(var1, var2, var3, this.dTY.dTR + var5, this.dTY.dTS + var4, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, this.azE());
         }
      }

      return null;
   }

   protected int b(World var1, w var2) {
      int var3 = 0;
      int var4 = 0;
      net.minecraft.util.g var5 = new net.minecraft.util.g();

      for (int var6 = this.dTY.dTT; var6 <= this.dTY.dTW; var6++) {
         for (int var7 = this.dTY.dTR; var7 <= this.dTY.dTU; var7++) {
            var5.E(var7, 64, var6);
            if (var2.k(var5)) {
               var3 += Math.max(var1.aT(var5).xg(), var1.dGB.awN());
               var4++;
            }
         }
      }

      return var4 == 0 ? -1 : var3 / var4;
   }

   protected static boolean f(w var0) {
      return var0 != null && var0.dTS > 10;
   }

   protected void a(World var1, w var2, int var3, int var4, int var5, int var6) {
      if (this.dWi < var6) {
         for (int var7 = this.dWi; var7 < var6; var7++) {
            int var8 = this.bp(var3 + var7, var5);
            int var9 = this.iH(var4);
            int var10 = this.bq(var3 + var7, var5);
            if (!var2.k(new net.minecraft.util.b(var8, var9, var10))) {
               break;
            }

            this.dWi++;
            net.minecraft.entity.passive.z var11 = new net.minecraft.entity.passive.z(var1);
            var11.b((double)var8 + 0.5, (double)var9, (double)var10 + 0.5, 0.0F, 0.0F);
            var11.a(var1.bg(new net.minecraft.util.b(var11)), null);
            var11.fA(this.bs(var7, var11.acc()));
            var1.H(var11);
         }
      }
   }

   protected int bs(int var1, int var2) {
      return var2;
   }

   protected IBlockState F(IBlockState var1) {
      if (this.dWj) {
         if (var1.dg() == Blocks.cOJ || var1.dg() == Blocks.cOK) {
            return Blocks.cOS.yz();
         }

         if (var1.dg() == Blocks.cOw) {
            return Blocks.cOS.aM(BlockSandStone$EnumType.bdJ.yP());
         }

         if (var1.dg() == Blocks.cOx) {
            return Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP());
         }

         if (var1.dg() == Blocks.cPv) {
            return Blocks.cRg.yz().a(BlockStairs.bex, var1.b(BlockStairs.bex));
         }

         if (var1.dg() == Blocks.cPO) {
            return Blocks.cRg.yz().a(BlockStairs.bex, var1.b(BlockStairs.bex));
         }

         if (var1.dg() == Blocks.cOF) {
            return Blocks.cOS.yz();
         }
      }

      return var1;
   }

   @Override
   protected void a(World var1, IBlockState var2, int var3, int var4, int var5, w var6) {
      IBlockState var7 = this.F(var2);
      super.a(var1, var7, var3, var4, var5, var6);
   }

   @Override
   protected void a(World var1, w var2, int var3, int var4, int var5, int var6, int var7, int var8, IBlockState var9, IBlockState var10, boolean var11) {
      IBlockState var12 = this.F(var9);
      IBlockState var13 = this.F(var10);
      super.a(var1, var2, var3, var4, var5, var6, var7, var8, var12, var13, var11);
   }

   @Override
   protected void b(World var1, IBlockState var2, int var3, int var4, int var5, w var6) {
      IBlockState var7 = this.F(var2);
      super.b(var1, var7, var3, var4, var5, var6);
   }

   protected void cF(boolean var1) {
      this.dWj = var1;
   }
}
