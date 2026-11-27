package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.ar;
import net.minecraft.util.as;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.ce;
import net.minecraft.world.World;

public class BlockTorch extends Block {
   public static final PropertyDirection bgd = PropertyDirection.a("facing", new BlockTorch$1());

   protected BlockTorch() {
      super(Material.bic);
      this.h(this.aWe.AE().a(bgd, ao.dzH));
      this.P(true);
      this.a(a.csW);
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

   private boolean W(World var1, b var2) {
      if (World.v(var1, var2)) {
         return true;
      } else {
         Block var3 = var1.L(var2).dg();
         return var3 instanceof BlockFence || var3 == Blocks.cOO || var3 == Blocks.cRr || var3 == Blocks.cRY;
      }
   }

   @Override
   public boolean d(World var1, b var2) {
      for (ao var4 : bgd.Ax()) {
         if (this.h(var1, var2, var4)) {
            return true;
         }
      }

      return false;
   }

   private boolean h(World var1, b var2, ao var3) {
      b var4 = var2.x(var3.ato());
      boolean var5 = var3.atx().atB();
      return var5 && var1.e(var4, true) || var3.equals(ao.dzH) && this.W(var1, var4);
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      if (this.h(var1, var2, var3)) {
         return this.yz().a(bgd, var3);
      } else {
         for (ao var10 : ar.dAj) {
            if (var1.e(var2.x(var10.ato()), true)) {
               return this.yz().a(bgd, var10);
            }
         }

         return this.yz();
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      this.g(var1, var2, var3);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      this.K(var1, var2, var3);
   }

   protected boolean K(World var1, b var2, IBlockState var3) {
      if (!this.g(var1, var2, var3)) {
         return true;
      } else {
         ao var4 = var3.b(bgd);
         ap var5 = var4.atx();
         ao var6 = var4.ato();
         boolean var7 = false;
         if (var5.atB() && !var1.e(var2.x(var6), true)) {
            var7 = true;
         } else if (var5.atA() && !this.W(var1, var2.x(var6))) {
            var7 = true;
         }

         if (var7) {
            this.a(var1, var2, var3, 0);
            var1.aL(var2);
            return true;
         } else {
            return false;
         }
      }
   }

   protected boolean g(World var1, b var2, IBlockState var3) {
      if (var3.dg() == this && this.h(var1, var2, var3.b(bgd))) {
         return true;
      } else {
         if (var1.L(var2).dg() == this) {
            this.a(var1, var2, var3, 0);
            var1.aL(var2);
         }

         return false;
      }
   }

   @Override
   public ce a(World var1, b var2, Vec3 var3, Vec3 var4) {
      ao var5 = var1.L(var2).b(bgd);
      float var6 = 0.15F;
      if (var5 == ao.dzL) {
         this.a(0.0F, 0.2F, 0.5F - var6, var6 * 2.0F, 0.8F, 0.5F + var6);
      } else if (var5 == ao.dzK) {
         this.a(1.0F - var6 * 2.0F, 0.2F, 0.5F - var6, 1.0F, 0.8F, 0.5F + var6);
      } else if (var5 == ao.dzJ) {
         this.a(0.5F - var6, 0.2F, 0.0F, 0.5F + var6, 0.8F, var6 * 2.0F);
      } else if (var5 == ao.dzI) {
         this.a(0.5F - var6, 0.2F, 1.0F - var6 * 2.0F, 0.5F + var6, 0.8F, 1.0F);
      } else {
         var6 = 0.1F;
         this.a(0.5F - var6, 0.0F, 0.5F - var6, 0.5F + var6, 0.6F, 0.5F + var6);
      }

      return super.a(var1, var2, var3, var4);
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      ao var5 = var3.b(bgd);
      double var6 = (double)var2.xf() + 0.5;
      double var8 = (double)var2.xg() + 0.7;
      double var10 = (double)var2.xj() + 0.5;
      double var12 = 0.22;
      double var14 = 0.27;
      if (var5.atx().atB()) {
         ao var16 = var5.ato();
         var1.a(as.dAx, var6 + 0.27 * (double)var16.att(), var8 + 0.22, var10 + 0.27 * (double)var16.atv(), 0.0, 0.0, 0.0);
         var1.a(as.dAM, var6 + 0.27 * (double)var16.att(), var8 + 0.22, var10 + 0.27 * (double)var16.atv(), 0.0, 0.0, 0.0);
      } else {
         var1.a(as.dAx, var6, var8, var10, 0.0, 0.0, 0.0);
         var1.a(as.dAM, var6, var8, var10, 0.0, 0.0, 0.0);
      }
   }

   @Override
   public av ya() {
      return av.dBn;
   }

   @Override
   public IBlockState aM(int var1) {
      IBlockState var2 = this.yz();

      return switch (var1) {
         case 1 -> var2.a(bgd, ao.dzL);
         case 2 -> var2.a(bgd, ao.dzK);
         case 3 -> var2.a(bgd, ao.dzJ);
         case 4 -> var2.a(bgd, ao.dzI);
         default -> var2.a(bgd, ao.dzH);
      };
   }

   @Override
   public int c(IBlockState var1) {
      byte var2 = 0;

      return switch ((ao)var1.b(bgd)) {
         case dzL -> var2 | 1;
         case dzK -> var2 | 2;
         case dzJ -> var2 | 3;
         case dzI -> var2 | 4;
         default -> var2 | 5;
      };
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bgd);
   }
}
