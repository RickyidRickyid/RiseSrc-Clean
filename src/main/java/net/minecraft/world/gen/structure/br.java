package net.minecraft.world.gen.structure;

import net.minecraft.block.BlockPrismarine;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public abstract class br extends y {
   protected static final IBlockState dUN = Blocks.cSa.aM(BlockPrismarine.bbK);
   protected static final IBlockState dUO = Blocks.cSa.aM(BlockPrismarine.bbL);
   protected static final IBlockState dUP = Blocks.cSa.aM(BlockPrismarine.bbM);
   protected static final IBlockState dUQ = dUO;
   protected static final IBlockState dUR = Blocks.cSb.yz();
   protected static final IBlockState dUS = Blocks.cOB.yz();
   protected static final int dUT = af(2, 0, 0);
   protected static final int dUU = af(2, 2, 0);
   protected static final int dUV = af(0, 1, 0);
   protected static final int dUW = af(4, 1, 0);
   protected bs dUX;

   protected static final int af(int var0, int var1, int var2) {
      return var1 * 25 + var2 * 5 + var0;
   }

   public br() {
      super(0);
   }

   public br(int var1) {
      super(var1);
   }

   public br(net.minecraft.util.ao var1, w var2) {
      super(1);
      this.dTZ = var1;
      this.dTY = var2;
   }

   protected br(int var1, net.minecraft.util.ao var2, bs var3, int var4, int var5, int var6) {
      super(var1);
      this.dTZ = var2;
      this.dUX = var3;
      int var7 = var3.dUY;
      int var8 = var7 % 5;
      int var9 = var7 / 5 % 5;
      int var10 = var7 / 25;
      if (var2 != net.minecraft.util.ao.dzI && var2 != net.minecraft.util.ao.dzJ) {
         this.dTY = new w(0, 0, 0, var6 * 8 - 1, var5 * 4 - 1, var4 * 8 - 1);
      } else {
         this.dTY = new w(0, 0, 0, var4 * 8 - 1, var5 * 4 - 1, var6 * 8 - 1);
      }

      switch (var2) {
         case dzI:
            this.dTY.ad(var8 * 8, var10 * 4, -(var9 + var6) * 8 + 1);
            break;
         case dzJ:
            this.dTY.ad(var8 * 8, var10 * 4, var9 * 8);
            break;
         case dzK:
            this.dTY.ad(-(var9 + var6) * 8 + 1, var10 * 4, var8 * 8);
            break;
         default:
            this.dTY.ad(var9 * 8, var10 * 4, var8 * 8);
      }
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
   }

   protected void a(World var1, w var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
      for (int var10 = var4; var10 <= var7; var10++) {
         for (int var11 = var3; var11 <= var6; var11++) {
            for (int var12 = var5; var12 <= var8; var12++) {
               if (!var9 || this.a(var1, var11, var10, var12, var2).dg().xO() != Material.bhM) {
                  if (this.iH(var10) >= var1.awn()) {
                     this.a(var1, Blocks.cOs.yz(), var11, var10, var12, var2);
                  } else {
                     this.a(var1, dUS, var11, var10, var12, var2);
                  }
               }
            }
         }
      }
   }

   protected void a(World var1, w var2, int var3, int var4, boolean var5) {
      if (var5) {
         this.a(var1, var2, var3 + 0, 0, var4 + 0, var3 + 2, 0, var4 + 8 - 1, dUN, dUN, false);
         this.a(var1, var2, var3 + 5, 0, var4 + 0, var3 + 8 - 1, 0, var4 + 8 - 1, dUN, dUN, false);
         this.a(var1, var2, var3 + 3, 0, var4 + 0, var3 + 4, 0, var4 + 2, dUN, dUN, false);
         this.a(var1, var2, var3 + 3, 0, var4 + 5, var3 + 4, 0, var4 + 8 - 1, dUN, dUN, false);
         this.a(var1, var2, var3 + 3, 0, var4 + 2, var3 + 4, 0, var4 + 2, dUO, dUO, false);
         this.a(var1, var2, var3 + 3, 0, var4 + 5, var3 + 4, 0, var4 + 5, dUO, dUO, false);
         this.a(var1, var2, var3 + 2, 0, var4 + 3, var3 + 2, 0, var4 + 4, dUO, dUO, false);
         this.a(var1, var2, var3 + 5, 0, var4 + 3, var3 + 5, 0, var4 + 4, dUO, dUO, false);
      } else {
         this.a(var1, var2, var3 + 0, 0, var4 + 0, var3 + 8 - 1, 0, var4 + 8 - 1, dUN, dUN, false);
      }
   }

   protected void a(World var1, w var2, int var3, int var4, int var5, int var6, int var7, int var8, IBlockState var9) {
      for (int var10 = var4; var10 <= var7; var10++) {
         for (int var11 = var3; var11 <= var6; var11++) {
            for (int var12 = var5; var12 <= var8; var12++) {
               if (this.a(var1, var11, var10, var12, var2) == dUS) {
                  this.a(var1, var9, var11, var10, var12, var2);
               }
            }
         }
      }
   }

   protected boolean a(w var1, int var2, int var3, int var4, int var5) {
      int var6 = this.bp(var2, var3);
      int var7 = this.bq(var2, var3);
      int var8 = this.bp(var4, var5);
      int var9 = this.bq(var4, var5);
      return var1.G(Math.min(var6, var8), Math.min(var7, var9), Math.max(var6, var8), Math.max(var7, var9));
   }

   protected boolean a(World var1, w var2, int var3, int var4, int var5) {
      int var6 = this.bp(var3, var5);
      int var7 = this.iH(var4);
      int var8 = this.bq(var3, var5);
      if (var2.k(new net.minecraft.util.b(var6, var7, var8))) {
         net.minecraft.entity.monster.r var9 = new net.minecraft.entity.monster.r(var1);
         var9.bf(true);
         var9.P(var9.getMaxHealth());
         var9.b((double)var6 + 0.5, (double)var7, (double)var8 + 0.5, 0.0F, 0.0F);
         var9.a(var1.bg(new net.minecraft.util.b(var9)), null);
         var1.H(var9);
         return true;
      } else {
         return false;
      }
   }
}
