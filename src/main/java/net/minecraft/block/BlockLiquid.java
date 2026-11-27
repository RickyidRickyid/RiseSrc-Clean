package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.ao;
import net.minecraft.util.ar;
import net.minecraft.util.as;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import net.minecraft.world.l;
import net.minecraft.world.biome.c;

public abstract class BlockLiquid extends Block {
   public static final PropertyInteger bat = PropertyInteger.e("level", 0, 15);

   protected BlockLiquid(Material var1) {
      super(var1);
      this.h(this.aWe.AE().a(bat, 0));
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      this.P(true);
   }

   @Override
   public boolean a(l var1, b var2) {
      return this.aWb != Material.bhU;
   }

   @Override
   public int a(l var1, b var2, int var3) {
      return this.aWb == Material.bhT ? c.y(var1, var2) : 16777215;
   }

   public static float bb(int var0) {
      if (var0 >= 8) {
         var0 = 0;
      }

      return (float)(var0 + 1) / 9.0F;
   }

   protected int k(l var1, b var2) {
      return var1.L(var2).dg().xO() == this.aWb ? var1.L(var2).b(bat) : -1;
   }

   protected int l(l var1, b var2) {
      int var3 = this.k(var1, var2);
      return var3 >= 8 ? 0 : var3;
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public boolean a(IBlockState var1, boolean var2) {
      return var2 && var1.b(bat) == 0;
   }

   @Override
   public boolean b(l var1, b var2, ao var3) {
      Material var4 = var1.L(var2).dg().xO();
      return var4 != this.aWb && (var3 == ao.dzH || var4 != Material.bii && super.b(var1, var2, var3));
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      return var1.L(var2).dg().xO() != this.aWb && (var3 == ao.dzH || super.a(var1, var2, var3));
   }

   public boolean m(l var1, b var2) {
      for (int var3 = -1; var3 <= 1; var3++) {
         for (int var4 = -1; var4 <= 1; var4++) {
            IBlockState var5 = var1.L(var2.C(var3, 0, var4));
            Block var6 = var5.dg();
            Material var7 = var6.xO();
            if (var7 != this.aWb && !var6.isFullBlock()) {
               return true;
            }
         }
      }

      return false;
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      return null;
   }

   @Override
   public int xT() {
      return 1;
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return null;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   public Vec3 n(l var1, b var2) {
      Vec3 var3 = new Vec3(0.0, 0.0, 0.0);
      int var4 = this.l(var1, var2);

      for (ao var6 : ar.dAj) {
         b var7 = var2.x(var6);
         int var8 = this.l(var1, var7);
         if (var8 < 0) {
            if (!var1.L(var7).dg().xO().Ak()) {
               var8 = this.l(var1, var7.arK());
               if (var8 >= 0) {
                  int var9 = var8 - (var4 - 8);
                  var3 = var3.an((double)((var7.xf() - var2.xf()) * var9), (double)((var7.xg() - var2.xg()) * var9), (double)((var7.xj() - var2.xj()) * var9));
               }
            }
         } else if (var8 >= 0) {
            int var14 = var8 - var4;
            var3 = var3.an((double)((var7.xf() - var2.xf()) * var14), (double)((var7.xg() - var2.xg()) * var14), (double)((var7.xj() - var2.xj()) * var14));
         }
      }

      if (var1.L(var2).b(bat) >= 8) {
         for (ao var11 : ar.dAj) {
            b var12 = var2.x(var11);
            if (this.b(var1, var12, var11) || this.b(var1, var12.arJ(), var11)) {
               var3 = var3.auD().an(0.0, -6.0, 0.0);
               break;
            }
         }
      }

      return var3.auD();
   }

   @Override
   public Vec3 a(World var1, b var2, Entity var3, Vec3 var4) {
      return var4.w(this.n(var1, var2));
   }

   @Override
   public int c(World var1) {
      return this.aWb == Material.bhT ? 5 : (this.aWb == Material.bhU ? (var1.dGB.awR() ? 10 : 30) : 0);
   }

   @Override
   public int b(l var1, b var2) {
      int var3 = var1.b(var2, 0);
      int var4 = var1.b(var2.arJ(), 0);
      int var5 = var3 & 0xFF;
      int var6 = var4 & 0xFF;
      int var7 = var3 >> 16 & 0xFF;
      int var8 = var4 >> 16 & 0xFF;
      return Math.max(var5, var6) | Math.max(var7, var8) << 16;
   }

   @Override
   public av ya() {
      return this.aWb == Material.bhT ? av.dBo : av.dBl;
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      double var5 = (double)var2.xf();
      double var7 = (double)var2.xg();
      double var9 = (double)var2.xj();
      if (this.aWb == Material.bhT) {
         int var11 = var3.b(bat);
         if (var11 > 0 && var11 < 8) {
            if (var4.nextInt(64) == 0) {
               var1.a(var5 + 0.5, var7 + 0.5, var9 + 0.5, "liquid.water", var4.nextFloat() * 0.25F + 0.75F, var4.nextFloat() + 0.5F, false);
            }
         } else if (var4.nextInt(10) == 0) {
            var1.a(as.dAt, var5 + (double)var4.nextFloat(), var7 + (double)var4.nextFloat(), var9 + (double)var4.nextFloat(), 0.0, 0.0, 0.0);
         }
      }

      if (this.aWb == Material.bhU && var1.L(var2.arJ()).dg().xO() == Material.bhM && !var1.L(var2.arJ()).dg().xX()) {
         if (var4.nextInt(100) == 0) {
            double var18 = var5 + (double)var4.nextFloat();
            double var13 = var7 + this.aVX;
            double var15 = var9 + (double)var4.nextFloat();
            var1.a(as.dAN, var18, var13, var15, 0.0, 0.0, 0.0);
            var1.a(var18, var13, var15, "liquid.lavapop", 0.2F + var4.nextFloat() * 0.2F, 0.9F + var4.nextFloat() * 0.15F, false);
         }

         if (var4.nextInt(200) == 0) {
            var1.a(var5, var7, var9, "liquid.lava", 0.2F + var4.nextFloat() * 0.2F, 0.9F + var4.nextFloat() * 0.15F, false);
         }
      }

      if (var4.nextInt(10) == 0 && World.v(var1, var2.arK())) {
         Material var19 = var1.L(var2.hr(2)).dg().xO();
         if (!var19.Ak() && !var19.Ah()) {
            double var12 = var5 + (double)var4.nextFloat();
            double var14 = var7 - 1.05;
            double var16 = var9 + (double)var4.nextFloat();
            if (this.aWb == Material.bhT) {
               var1.a(as.dAE, var12, var14, var16, 0.0, 0.0, 0.0);
            } else {
               var1.a(as.dAF, var12, var14, var16, 0.0, 0.0, 0.0);
            }
         }
      }
   }

   public static double a(l var0, b var1, Material var2) {
      Vec3 var3 = a(var2).n(var0, var1);
      return var3.dDW == 0.0 && var3.dDY == 0.0 ? -1000.0 : bt.z(var3.dDY, var3.dDW) - (Math.PI / 2);
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      this.u(var1, var2, var3);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      this.u(var1, var2, var3);
   }

   public boolean u(World var1, b var2, IBlockState var3) {
      if (this.aWb == Material.bhU) {
         boolean var4 = false;

         for (ao var8 : ao.values()) {
            if (var8 != ao.dzG && var1.L(var2.x(var8)).dg().xO() == Material.bhT) {
               var4 = true;
               break;
            }
         }

         if (var4) {
            Integer var9 = var3.b(bat);
            if (var9 == 0) {
               var1.d(var2, Blocks.cPr.yz());
               this.K(var1, var2);
               return true;
            }

            if (var9 <= 4) {
               var1.d(var2, Blocks.cOw.yz());
               this.K(var1, var2);
               return true;
            }
         }
      }

      return false;
   }

   protected void K(World var1, b var2) {
      double var3 = (double)var2.xf();
      double var5 = (double)var2.xg();
      double var7 = (double)var2.xj();
      var1.a(var3 + 0.5, var5 + 0.5, var7 + 0.5, "random.fizz", 0.5F, 2.6F + (var1.dGA.nextFloat() - var1.dGA.nextFloat()) * 0.8F);

      for (int var9 = 0; var9 < 8; var9++) {
         var1.a(as.dAy, var3 + Math.random(), var5 + 1.2, var7 + Math.random(), 0.0, 0.0, 0.0);
      }
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bat, var1);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(bat);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bat);
   }

   public static BlockDynamicLiquid a(Material var0) {
      if (var0 == Material.bhT) {
         return Blocks.cOA;
      } else if (var0 == Material.bhU) {
         return Blocks.cOC;
      } else {
         throw new IllegalArgumentException("Invalid material");
      }
   }

   public static BlockStaticLiquid b(Material var0) {
      if (var0 == Material.bhT) {
         return Blocks.cOB;
      } else if (var0 == Material.bhU) {
         return Blocks.cOD;
      } else {
         throw new IllegalArgumentException("Invalid material");
      }
   }
}
