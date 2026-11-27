package net.minecraft.block;

import com.google.common.base.Objects;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.ar;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockTripWireHook extends Block {
   public static final PropertyDirection bgv = PropertyDirection.a("facing", ar.dAj);
   public static final PropertyBool bgw = PropertyBool.cv("powered");
   public static final PropertyBool bgx = PropertyBool.cv("attached");
   public static final PropertyBool bgy = PropertyBool.cv("suspended");

   public BlockTripWireHook() {
      super(Material.bic);
      this.h(this.aWe.AE().a(bgv, ao.dzI).a(bgw, false).a(bgx, false).a(bgy, false));
      this.a(a.csX);
      this.P(true);
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      return var1.a(bgy, !World.v(var2, var3.arK()));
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
   public boolean a(World var1, b var2, ao var3) {
      return var3.atx().atB() && var1.L(var2.x(var3.ato())).dg().xQ();
   }

   @Override
   public boolean d(World var1, b var2) {
      for (ao var4 : ar.dAj) {
         if (var1.L(var2.x(var4)).dg().xQ()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      IBlockState var9 = this.yz().a(bgw, false).a(bgx, false).a(bgy, false);
      if (var3.atx().atB()) {
         var9 = var9.a(bgv, var3);
      }

      return var9;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4, ItemStack var5) {
      this.a(var1, var2, var3, false, false, -1, null);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (var4 != this && this.g(var1, var2, var3)) {
         ao var5 = var3.b(bgv);
         if (!var1.L(var2.x(var5.ato())).dg().xQ()) {
            this.a(var1, var2, var3, 0);
            var1.aL(var2);
         }
      }
   }

   public void a(World var1, b var2, IBlockState var3, boolean var4, boolean var5, int var6, IBlockState var7) {
      ao var8 = var3.b(bgv);
      boolean var9 = var3.b(bgx);
      boolean var10 = var3.b(bgw);
      boolean var11 = !World.v(var1, var2.arK());
      boolean var12 = !var4;
      boolean var13 = false;
      int var14 = 0;
      IBlockState[] var15 = new IBlockState[42];

      for (int var16 = 1; var16 < 42; var16++) {
         b var17 = var2.d(var8, var16);
         IBlockState var18 = var1.L(var17);
         if (var18.dg() == Blocks.cRj) {
            if (var18.b(bgv) == var8.ato()) {
               var14 = var16;
            }
            break;
         }

         if (var18.dg() != Blocks.cRk && var16 != var6) {
            var15[var16] = null;
            var12 = false;
         } else {
            if (var16 == var6) {
               var18 = (IBlockState)Objects.firstNonNull(var7, var18);
            }

            boolean var19 = !var18.b(BlockTripWire.bgq);
            boolean var20 = var18.b(BlockTripWire.bgn);
            boolean var21 = var18.b(BlockTripWire.bgo);
            var12 &= var21 == var11;
            var13 |= var19 && var20;
            var15[var16] = var18;
            if (var16 == var6) {
               var1.a(var2, this, this.c(var1));
               var12 &= var19;
            }
         }
      }

      var12 &= var14 > 1;
      var13 &= var12;
      IBlockState var24 = this.yz().a(bgx, var12).a(bgw, var13);
      if (var14 > 0) {
         b var25 = var2.d(var8, var14);
         ao var27 = var8.ato();
         var1.a(var25, var24.a(bgv, var27), 3);
         this.i(var1, var25, var27);
         this.a(var1, var25, var12, var13, var9, var10);
      }

      this.a(var1, var2, var12, var13, var9, var10);
      if (!var4) {
         var1.a(var2, var24.a(bgv, var8), 3);
         if (var5) {
            this.i(var1, var2, var8);
         }
      }

      if (var9 != var12) {
         for (int var26 = 1; var26 < var14; var26++) {
            b var28 = var2.d(var8, var26);
            IBlockState var29 = var15[var26];
            if (var29 != null && var1.L(var28).dg() != Blocks.cOs) {
               var1.a(var28, var29.a(bgx, var12), 3);
            }
         }
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Random var4) {
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      this.a(var1, var2, var3, false, true, -1, null);
   }

   private void a(World var1, b var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      if (var4 && !var6) {
         var1.a((double)var2.xf() + 0.5, (double)var2.xg() + 0.1, (double)var2.xj() + 0.5, "random.click", 0.4F, 0.6F);
      } else if (!var4 && var6) {
         var1.a((double)var2.xf() + 0.5, (double)var2.xg() + 0.1, (double)var2.xj() + 0.5, "random.click", 0.4F, 0.5F);
      } else if (var3 && !var5) {
         var1.a((double)var2.xf() + 0.5, (double)var2.xg() + 0.1, (double)var2.xj() + 0.5, "random.click", 0.4F, 0.7F);
      } else if (!var3 && var5) {
         var1.a((double)var2.xf() + 0.5, (double)var2.xg() + 0.1, (double)var2.xj() + 0.5, "random.bowhit", 0.4F, 1.2F / (var1.dGA.nextFloat() * 0.2F + 0.9F));
      }
   }

   private void i(World var1, b var2, ao var3) {
      var1.c(var2, this);
      var1.c(var2.x(var3.ato()), this);
   }

   private boolean g(World var1, b var2, IBlockState var3) {
      if (!this.d(var1, var2)) {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);
         return false;
      } else {
         return true;
      }
   }

   @Override
   public void c(l var1, b var2) {
      float var3 = 0.1875F;
      switch ((ao)var1.L(var2).b(bgv)) {
         case dzL:
            this.a(0.0F, 0.2F, 0.3125F, 0.375F, 0.8F, 0.6875F);
            break;
         case dzK:
            this.a(0.625F, 0.2F, 0.3125F, 1.0F, 0.8F, 0.6875F);
            break;
         case dzJ:
            this.a(0.3125F, 0.2F, 0.0F, 0.6875F, 0.8F, 0.375F);
            break;
         case dzI:
            this.a(0.3125F, 0.2F, 0.625F, 0.6875F, 0.8F, 1.0F);
      }
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      boolean var4 = var3.b(bgx);
      boolean var5 = var3.b(bgw);
      if (var4 || var5) {
         this.a(var1, var2, var3, true, false, -1, null);
      }

      if (var5) {
         var1.c(var2, this);
         var1.c(var2.x(var3.b(bgv).ato()), this);
      }

      super.d(var1, var2, var3);
   }

   @Override
   public int a(l var1, b var2, IBlockState var3, ao var4) {
      return var3.b(bgw) ? 15 : 0;
   }

   @Override
   public int b(l var1, b var2, IBlockState var3, ao var4) {
      return !var3.b(bgw) ? 0 : (var3.b(bgv) == var4 ? 15 : 0);
   }

   @Override
   public boolean yi() {
      return true;
   }

   @Override
   public av ya() {
      return av.dBm;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bgv, ao.hz(var1 & 3)).a(bgw, (var1 & 8) > 0).a(bgx, (var1 & 4) > 0);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(bgv).atm();
      if (var1.b(bgw)) {
         var2 |= 8;
      }

      if (var1.b(bgx)) {
         var2 |= 4;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bgv, bgw, bgx, bgy);
   }
}
