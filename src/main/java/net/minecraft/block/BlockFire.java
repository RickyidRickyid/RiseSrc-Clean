package net.minecraft.block;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.ad;
import net.minecraft.world.l;

public class BlockFire extends Block {
   public static final PropertyInteger aYj = PropertyInteger.e("age", 0, 15);
   public static final PropertyBool aYk = PropertyBool.cv("flip");
   public static final PropertyBool aYl = PropertyBool.cv("alt");
   public static final PropertyBool aYm = PropertyBool.cv("north");
   public static final PropertyBool aYn = PropertyBool.cv("east");
   public static final PropertyBool aYo = PropertyBool.cv("south");
   public static final PropertyBool aYp = PropertyBool.cv("west");
   public static final PropertyInteger aYq = PropertyInteger.e("upper", 0, 2);
   private final Map<Block, Integer> aYr = Maps.newIdentityHashMap();
   private final Map<Block, Integer> aYs = Maps.newIdentityHashMap();

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      int var4 = var3.xf();
      int var5 = var3.xg();
      int var6 = var3.xj();
      if (!World.v(var2, var3.arK()) && !Blocks.cPt.j(var2, var3.arK())) {
         boolean var7 = (var4 + var5 + var6 & 1) == 1;
         boolean var8 = (var4 / 2 + var5 / 2 + var6 / 2 & 1) == 1;
         int var9 = 0;
         if (this.j(var2, var3.arJ())) {
            var9 = var7 ? 1 : 2;
         }

         return var1.a(aYm, this.j(var2, var3.arL()))
            .a(aYn, this.j(var2, var3.arO()))
            .a(aYo, this.j(var2, var3.arM()))
            .a(aYp, this.j(var2, var3.arN()))
            .a(aYq, var9)
            .a(aYk, var8)
            .a(aYl, var7);
      } else {
         return this.yz();
      }
   }

   protected BlockFire() {
      super(Material.bia);
      this.h(this.aWe.AE().a(aYj, 0).a(aYk, false).a(aYl, false).a(aYm, false).a(aYn, false).a(aYo, false).a(aYp, false).a(aYq, 0));
      this.P(true);
   }

   public static void init() {
      Blocks.cPt.a(Blocks.cOx, 5, 20);
      Blocks.cPt.a(Blocks.cRd, 5, 20);
      Blocks.cPt.a(Blocks.cRe, 5, 20);
      Blocks.cPt.a(Blocks.cQG, 5, 20);
      Blocks.cPt.a(Blocks.cQH, 5, 20);
      Blocks.cPt.a(Blocks.cQI, 5, 20);
      Blocks.cPt.a(Blocks.cQJ, 5, 20);
      Blocks.cPt.a(Blocks.cQK, 5, 20);
      Blocks.cPt.a(Blocks.cQL, 5, 20);
      Blocks.cPt.a(Blocks.cQg, 5, 20);
      Blocks.cPt.a(Blocks.cQh, 5, 20);
      Blocks.cPt.a(Blocks.cQi, 5, 20);
      Blocks.cPt.a(Blocks.cQj, 5, 20);
      Blocks.cPt.a(Blocks.cQk, 5, 20);
      Blocks.cPt.a(Blocks.cQl, 5, 20);
      Blocks.cPt.a(Blocks.cPv, 5, 20);
      Blocks.cPt.a(Blocks.cRn, 5, 20);
      Blocks.cPt.a(Blocks.cRm, 5, 20);
      Blocks.cPt.a(Blocks.cRo, 5, 20);
      Blocks.cPt.a(Blocks.cOJ, 5, 5);
      Blocks.cPt.a(Blocks.cOK, 5, 5);
      Blocks.cPt.a(Blocks.cOL, 30, 60);
      Blocks.cPt.a(Blocks.cOM, 30, 60);
      Blocks.cPt.a(Blocks.cPp, 30, 20);
      Blocks.cPt.a(Blocks.cPo, 15, 100);
      Blocks.cPt.a(Blocks.cOZ, 60, 100);
      Blocks.cPt.a(Blocks.cRX, 60, 100);
      Blocks.cPt.a(Blocks.cPf, 60, 100);
      Blocks.cPt.a(Blocks.cPg, 60, 100);
      Blocks.cPt.a(Blocks.cPa, 60, 100);
      Blocks.cPt.a(Blocks.cPd, 30, 60);
      Blocks.cPt.a(Blocks.cQF, 15, 100);
      Blocks.cPt.a(Blocks.cRS, 5, 5);
      Blocks.cPt.a(Blocks.cRP, 60, 20);
      Blocks.cPt.a(Blocks.cRQ, 60, 20);
   }

   public void a(Block var1, int var2, int var3) {
      this.aYr.put(var1, var2);
      this.aYs.put(var1, var3);
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      return null;
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public int c(World var1) {
      return 30;
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (var1.SU().gy("doFireTick")) {
         if (!this.d(var1, var2)) {
            var1.aL(var2);
         }

         Block var5 = var1.L(var2.arK()).dg();
         boolean var6 = var5 == Blocks.cQn;
         if (var1.dGB instanceof ad && var5 == Blocks.cOz) {
            var6 = true;
         }

         if (!var6 && var1.aww() && this.F(var1, var2)) {
            var1.aL(var2);
         } else {
            int var7 = var3.b(aYj);
            if (var7 < 15) {
               var3 = var3.a(aYj, var7 + var4.nextInt(3) / 2);
               var1.a(var2, var3, 4);
            }

            var1.a(var2, this, this.c(var1) + var4.nextInt(10));
            if (!var6) {
               if (!this.G(var1, var2)) {
                  if (!World.v(var1, var2.arK()) || var7 > 3) {
                     var1.aL(var2);
                  }

                  return;
               }

               if (!this.j(var1, var2.arK()) && var7 == 15 && var4.nextInt(4) == 0) {
                  var1.aL(var2);
                  return;
               }
            }

            boolean var8 = var1.bf(var2);
            byte var9 = 0;
            if (var8) {
               var9 = -50;
            }

            this.a(var1, var2.arO(), 300 + var9, var4, var7);
            this.a(var1, var2.arN(), 300 + var9, var4, var7);
            this.a(var1, var2.arK(), 250 + var9, var4, var7);
            this.a(var1, var2.arJ(), 250 + var9, var4, var7);
            this.a(var1, var2.arL(), 300 + var9, var4, var7);
            this.a(var1, var2.arM(), 300 + var9, var4, var7);

            for (int var10 = -1; var10 <= 1; var10++) {
               for (int var11 = -1; var11 <= 1; var11++) {
                  for (int var12 = -1; var12 <= 4; var12++) {
                     if (var10 != 0 || var12 != 0 || var11 != 0) {
                        int var13 = 100;
                        if (var12 > 1) {
                           var13 += (var12 - 1) * 100;
                        }

                        b var14 = var2.C(var10, var12, var11);
                        int var15 = this.H(var1, var14);
                        if (var15 > 0) {
                           int var16 = (var15 + 40 + var1.agY().avL() * 7) / (var7 + 30);
                           if (var8) {
                              var16 /= 2;
                           }

                           if (var16 > 0 && var4.nextInt(var13) <= var16 && (!var1.aww() || !this.F(var1, var14))) {
                              int var17 = var7 + var4.nextInt(5) / 4;
                              if (var17 > 15) {
                                 var17 = 15;
                              }

                              var1.a(var14, var3.a(aYj, var17), 3);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   protected boolean F(World var1, b var2) {
      return var1.be(var2) || var1.be(var2.arN()) || var1.be(var2.arO()) || var1.be(var2.arL()) || var1.be(var2.arM());
   }

   @Override
   public boolean yv() {
      return false;
   }

   private int m(Block var1) {
      Integer var2 = this.aYs.get(var1);
      return var2 == null ? 0 : var2;
   }

   private int n(Block var1) {
      Integer var2 = this.aYr.get(var1);
      return var2 == null ? 0 : var2;
   }

   private void a(World var1, b var2, int var3, Random var4, int var5) {
      int var6 = this.m(var1.L(var2).dg());
      if (var4.nextInt(var3) < var6) {
         IBlockState var7 = var1.L(var2);
         if (var4.nextInt(var5 + 10) < 5 && !var1.be(var2)) {
            int var8 = var5 + var4.nextInt(5) / 4;
            if (var8 > 15) {
               var8 = 15;
            }

            var1.a(var2, this.yz().a(aYj, var8), 3);
         } else {
            var1.aL(var2);
         }

         if (var7.dg() == Blocks.cPo) {
            Blocks.cPo.b(var1, var2, var7.a(BlockTNT.bfU, true));
         }
      }
   }

   private boolean G(World var1, b var2) {
      for (ao var6 : ao.values()) {
         if (this.j(var1, var2.x(var6))) {
            return true;
         }
      }

      return false;
   }

   private int H(World var1, b var2) {
      if (!var1.aG(var2)) {
         return 0;
      } else {
         int var3 = 0;

         for (ao var7 : ao.values()) {
            var3 = Math.max(this.n(var1.L(var2.x(var7)).dg()), var3);
         }

         return var3;
      }
   }

   @Override
   public boolean xY() {
      return false;
   }

   public boolean j(l var1, b var2) {
      return this.n(var1.L(var2).dg()) > 0;
   }

   @Override
   public boolean d(World var1, b var2) {
      return World.v(var1, var2.arK()) || this.G(var1, var2);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!World.v(var1, var2.arK()) && !this.G(var1, var2)) {
         var1.aL(var2);
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      if (var1.dGB.getDimensionId() > 0 || !Blocks.cQq.L(var1, var2)) {
         if (!World.v(var1, var2.arK()) && !this.G(var1, var2)) {
            var1.aL(var2);
         } else {
            var1.a(var2, this, this.c(var1) + var1.dGA.nextInt(10));
         }
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      if (var4.nextInt(24) == 0) {
         var1.a(
            (double)((float)var2.xf() + 0.5F),
            (double)((float)var2.xg() + 0.5F),
            (double)((float)var2.xj() + 0.5F),
            "fire.fire",
            1.0F + var4.nextFloat(),
            var4.nextFloat() * 0.7F + 0.3F,
            false
         );
      }

      if (!World.v(var1, var2.arK()) && !Blocks.cPt.j(var1, var2.arK())) {
         if (Blocks.cPt.j(var1, var2.arN())) {
            for (int var12 = 0; var12 < 2; var12++) {
               double var17 = (double)var2.xf() + var4.nextDouble() * 0.1F;
               double var22 = (double)var2.xg() + var4.nextDouble();
               double var27 = (double)var2.xj() + var4.nextDouble();
               var1.a(as.dAy, var17, var22, var27, 0.0, 0.0, 0.0);
            }
         }

         if (Blocks.cPt.j(var1, var2.arO())) {
            for (int var13 = 0; var13 < 2; var13++) {
               double var18 = (double)(var2.xf() + 1) - var4.nextDouble() * 0.1F;
               double var23 = (double)var2.xg() + var4.nextDouble();
               double var28 = (double)var2.xj() + var4.nextDouble();
               var1.a(as.dAy, var18, var23, var28, 0.0, 0.0, 0.0);
            }
         }

         if (Blocks.cPt.j(var1, var2.arL())) {
            for (int var14 = 0; var14 < 2; var14++) {
               double var19 = (double)var2.xf() + var4.nextDouble();
               double var24 = (double)var2.xg() + var4.nextDouble();
               double var29 = (double)var2.xj() + var4.nextDouble() * 0.1F;
               var1.a(as.dAy, var19, var24, var29, 0.0, 0.0, 0.0);
            }
         }

         if (Blocks.cPt.j(var1, var2.arM())) {
            for (int var15 = 0; var15 < 2; var15++) {
               double var20 = (double)var2.xf() + var4.nextDouble();
               double var25 = (double)var2.xg() + var4.nextDouble();
               double var30 = (double)(var2.xj() + 1) - var4.nextDouble() * 0.1F;
               var1.a(as.dAy, var20, var25, var30, 0.0, 0.0, 0.0);
            }
         }

         if (Blocks.cPt.j(var1, var2.arJ())) {
            for (int var16 = 0; var16 < 2; var16++) {
               double var21 = (double)var2.xf() + var4.nextDouble();
               double var26 = (double)(var2.xg() + 1) - var4.nextDouble() * 0.1F;
               double var31 = (double)var2.xj() + var4.nextDouble();
               var1.a(as.dAy, var21, var26, var31, 0.0, 0.0, 0.0);
            }
         }
      } else {
         for (int var5 = 0; var5 < 3; var5++) {
            double var6 = (double)var2.xf() + var4.nextDouble();
            double var8 = (double)var2.xg() + var4.nextDouble() * 0.5 + 0.5;
            double var10 = (double)var2.xj() + var4.nextDouble();
            var1.a(as.dAy, var6, var8, var10, 0.0, 0.0, 0.0);
         }
      }
   }

   @Override
   public MapColor b(IBlockState var1) {
      return MapColor.bhe;
   }

   @Override
   public av ya() {
      return av.dBn;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aYj, var1);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aYj);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aYj, aYm, aYn, aYo, aYp, aYq, aYk, aYl);
   }
}
