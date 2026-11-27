package net.minecraft.world.biome;

import java.util.Arrays;
import java.util.Random;
import net.minecraft.block.BlockColored;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.block.BlockSand;
import net.minecraft.block.BlockSand$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class x extends j {
   private IBlockState[] dLg;
   private long dLh;
   private net.minecraft.world.gen.t dLi;
   private net.minecraft.world.gen.t dLj;
   private net.minecraft.world.gen.t dLk;
   private final boolean dLl;
   private final boolean dLm;

   public x(int var1, boolean var2, boolean var3) {
      super(var1);
      this.dLl = var2;
      this.dLm = var3;
      this.axG();
      this.C(2.0F, 0.0F);
      this.dKz.clear();
      this.dKp = Blocks.cOE.yz().a(BlockSand.bdz, BlockSand$EnumType.bdB);
      this.dKq = Blocks.cRM.yz();
      this.dKx.dIR = -999;
      this.dKx.dIU = 20;
      this.dKx.dIW = 3;
      this.dKx.dIX = 5;
      this.dKx.dIS = 0;
      this.dKz.clear();
      if (var3) {
         this.dKx.dIR = 5;
      }
   }

   @Override
   public net.minecraft.world.gen.feature.a j(Random var1) {
      return this.dKF;
   }

   @Override
   public int bk(net.minecraft.util.b var1) {
      return 10387789;
   }

   @Override
   public int bj(net.minecraft.util.b var1) {
      return 9470285;
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.util.b var3) {
      super.a(var1, var2, var3);
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.world.chunk.f var3, int var4, int var5, double var6) {
      if (this.dLg == null || this.dLh != var1.awp()) {
         this.K(var1.awp());
      }

      if (this.dLi == null || this.dLj == null || this.dLh != var1.awp()) {
         Random var8 = new Random(this.dLh);
         this.dLi = new net.minecraft.world.gen.t(var8, 4);
         this.dLj = new net.minecraft.world.gen.t(var8, 1);
      }

      this.dLh = var1.awp();
      double var22 = 0.0;
      if (this.dLl) {
         int var10 = (var4 & -16) + (var5 & 15);
         int var11 = (var5 & -16) + (var4 & 15);
         double var12 = Math.min(Math.abs(var6), this.dLi.E((double)var10 * 0.25, (double)var11 * 0.25));
         if (var12 > 0.0) {
            double var14 = 0.001953125;
            double var16 = Math.abs(this.dLj.E((double)var10 * 0.001953125, (double)var11 * 0.001953125));
            var22 = var12 * var12 * 2.5;
            double var18 = Math.ceil(var16 * 50.0) + 14.0;
            if (var22 > var18) {
               var22 = var18;
            }

            var22 += 64.0;
         }
      }

      int var24 = var4 & 15;
      int var25 = var5 & 15;
      int var26 = var1.awn();
      IBlockState var13 = Blocks.cRM.yz();
      IBlockState var27 = this.dKq;
      int var15 = (int)(var6 / 3.0 + 3.0 + var2.nextDouble() * 0.25);
      boolean var28 = Math.cos(var6 / 3.0 * Math.PI) > 0.0;
      int var17 = -1;
      boolean var29 = false;

      for (int var19 = 255; var19 >= 0; var19--) {
         if (var3.S(var25, var19, var24).dg().xO() == Material.bhM && var19 < (int)var22) {
            var3.a(var25, var19, var24, Blocks.cOt.yz());
         }

         if (var19 <= var2.nextInt(5)) {
            var3.a(var25, var19, var24, Blocks.cOz.yz());
         } else {
            IBlockState var20 = var3.S(var25, var19, var24);
            if (var20.dg().xO() == Material.bhM) {
               var17 = -1;
            } else if (var20.dg() == Blocks.cOt) {
               if (var17 == -1) {
                  var29 = false;
                  if (var15 <= 0) {
                     var13 = null;
                     var27 = Blocks.cOt.yz();
                  } else if (var19 >= var26 - 4 && var19 <= var26 + 1) {
                     var13 = Blocks.cRM.yz();
                     var27 = this.dKq;
                  }

                  if (var19 < var26 && (var13 == null || var13.dg().xO() == Material.bhM)) {
                     var13 = Blocks.cOB.yz();
                  }

                  var17 = var15 + Math.max(0, var19 - var26);
                  if (var19 < var26 - 1) {
                     var3.a(var25, var19, var24, var27);
                     if (var27.dg() == Blocks.cRM) {
                        var3.a(var25, var19, var24, var27.dg().yz().a(BlockColored.aWU, net.minecraft.item.b.cXT));
                     }
                  } else if (!this.dLm || var19 <= 86 + var15 * 2) {
                     if (var19 <= var26 + 3 + var15) {
                        var3.a(var25, var19, var24, this.dKp);
                        var29 = true;
                     } else {
                        IBlockState var21;
                        if (var19 < 64 || var19 > 127) {
                           var21 = Blocks.cRM.yz().a(BlockColored.aWU, net.minecraft.item.b.cXT);
                        } else if (var28) {
                           var21 = Blocks.cRR.yz();
                        } else {
                           var21 = this.L(var4, var19, var5);
                        }

                        var3.a(var25, var19, var24, var21);
                     }
                  } else if (var28) {
                     var3.a(var25, var19, var24, Blocks.cOv.yz().a(BlockDirt.aXa, BlockDirt$DirtType.aXd));
                  } else {
                     var3.a(var25, var19, var24, Blocks.cOu.yz());
                  }
               } else if (var17 > 0) {
                  var17--;
                  if (var29) {
                     var3.a(var25, var19, var24, Blocks.cRM.yz().a(BlockColored.aWU, net.minecraft.item.b.cXT));
                  } else {
                     IBlockState var30 = this.L(var4, var19, var5);
                     var3.a(var25, var19, var24, var30);
                  }
               }
            }
         }
      }
   }

   private void K(long var1) {
      this.dLg = new IBlockState[64];
      Arrays.fill(this.dLg, Blocks.cRR.yz());
      Random var3 = new Random(var1);
      this.dLk = new net.minecraft.world.gen.t(var3, 1);

      for (int var12 = 0; var12 < 64; var12++) {
         var12 += var3.nextInt(5) + 1;
         if (var12 < 64) {
            this.dLg[var12] = Blocks.cRM.yz().a(BlockColored.aWU, net.minecraft.item.b.cXT);
         }
      }

      int var13 = var3.nextInt(4) + 2;

      for (int var5 = 0; var5 < var13; var5++) {
         int var6 = var3.nextInt(3) + 1;
         int var7 = var3.nextInt(64);

         for (int var8 = 0; var7 + var8 < 64 && var8 < var6; var8++) {
            this.dLg[var7 + var8] = Blocks.cRM.yz().a(BlockColored.aWU, net.minecraft.item.b.cXW);
         }
      }

      int var14 = var3.nextInt(4) + 2;

      for (int var15 = 0; var15 < var14; var15++) {
         int var17 = var3.nextInt(3) + 2;
         int var20 = var3.nextInt(64);

         for (int var9 = 0; var20 + var9 < 64 && var9 < var17; var9++) {
            this.dLg[var20 + var9] = Blocks.cRM.yz().a(BlockColored.aWU, net.minecraft.item.b.cYe);
         }
      }

      int var16 = var3.nextInt(4) + 2;

      for (int var18 = 0; var18 < var16; var18++) {
         int var21 = var3.nextInt(3) + 1;
         int var23 = var3.nextInt(64);

         for (int var10 = 0; var23 + var10 < 64 && var10 < var21; var10++) {
            this.dLg[var23 + var10] = Blocks.cRM.yz().a(BlockColored.aWU, net.minecraft.item.b.cYg);
         }
      }

      int var19 = var3.nextInt(3) + 3;
      int var22 = 0;

      for (int var24 = 0; var24 < var19; var24++) {
         boolean var25 = true;
         var22 += var3.nextInt(16) + 4;

         for (int var11 = 0; var22 + var11 < 64 && var11 < 1; var11++) {
            this.dLg[var22 + var11] = Blocks.cRM.yz().a(BlockColored.aWU, net.minecraft.item.b.cXS);
            if (var22 + var11 > 1 && var3.nextBoolean()) {
               this.dLg[var22 + var11 - 1] = Blocks.cRM.yz().a(BlockColored.aWU, net.minecraft.item.b.cYa);
            }

            if (var22 + var11 < 63 && var3.nextBoolean()) {
               this.dLg[var22 + var11 + 1] = Blocks.cRM.yz().a(BlockColored.aWU, net.minecraft.item.b.cYa);
            }
         }
      }
   }

   private IBlockState L(int var1, int var2, int var3) {
      int var4 = (int)Math.round(this.dLk.E((double)var1 * 1.0 / 512.0, (double)var1 * 1.0 / 512.0) * 2.0);
      return this.dLg[(var2 + var4 + 64) % 64];
   }

   @Override
   protected j in(int var1) {
      boolean var2 = this.dKE == j.dKg.dKE;
      x var3 = new x(var1, var2, this.dLm);
      if (!var2) {
         var3.a(dJl);
         var3.gG(this.dKn + " M");
      } else {
         var3.gG(this.dKn + " (Bryce)");
      }

      var3.s(this.lr, true);
      return var3;
   }
}
