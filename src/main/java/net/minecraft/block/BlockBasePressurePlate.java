package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public abstract class BlockBasePressurePlate extends Block {
   protected BlockBasePressurePlate(Material var1) {
      this(var1, var1.Aw());
   }

   protected BlockBasePressurePlate(Material var1, MapColor var2) {
      super(var1, var2);
      this.a(a.csX);
      this.P(true);
   }

   @Override
   public void c(l var1, b var2) {
      this.i(var1.L(var2));
   }

   protected void i(IBlockState var1) {
      boolean var2 = this.j(var1) > 0;
      float var3 = 0.0625F;
      if (var2) {
         this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.03125F, 0.9375F);
      } else {
         this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.0625F, 0.9375F);
      }
   }

   @Override
   public int c(World var1) {
      return 20;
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
   public boolean a(l var1, b var2) {
      return true;
   }

   @Override
   public boolean yl() {
      return true;
   }

   @Override
   public boolean d(World var1, b var2) {
      return this.j(var1, var2.arK());
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!this.j(var1, var2.arK())) {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);
      }
   }

   private boolean j(World var1, b var2) {
      return World.v(var1, var2) || var1.L(var2).dg() instanceof BlockFence;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Random var4) {
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (!var1.dGM) {
         int var5 = this.j(var3);
         if (var5 > 0) {
            this.b(var1, var2, var3, var5);
         }
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Entity var4) {
      if (!var1.dGM) {
         int var5 = this.j(var3);
         if (var5 == 0) {
            this.b(var1, var2, var3, var5);
         }
      }
   }

   protected void b(World var1, b var2, IBlockState var3, int var4) {
      int var5 = this.l(var1, var2);
      boolean var6 = var4 > 0;
      boolean var7 = var5 > 0;
      if (var4 != var5) {
         var3 = this.a(var3, var5);
         var1.a(var2, var3, 2);
         this.k(var1, var2);
         var1.f(var2, var2);
      }

      if (!var7 && var6) {
         var1.a((double)var2.xf() + 0.5, (double)var2.xg() + 0.1, (double)var2.xj() + 0.5, "random.click", 0.3F, 0.5F);
      } else if (var7 && !var6) {
         var1.a((double)var2.xf() + 0.5, (double)var2.xg() + 0.1, (double)var2.xj() + 0.5, "random.click", 0.3F, 0.6F);
      }

      if (var7) {
         var1.a(var2, this, this.c(var1));
      }
   }

   protected AxisAlignedBB x(b var1) {
      float var2 = 0.125F;
      return new AxisAlignedBB(
         (double)((float)var1.xf() + 0.125F),
         (double)var1.xg(),
         (double)((float)var1.xj() + 0.125F),
         (double)((float)(var1.xf() + 1) - 0.125F),
         (double)var1.xg() + 0.25,
         (double)((float)(var1.xj() + 1) - 0.125F)
      );
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      if (this.j(var3) > 0) {
         this.k(var1, var2);
      }

      super.d(var1, var2, var3);
   }

   protected void k(World var1, b var2) {
      var1.c(var2, this);
      var1.c(var2.arK(), this);
   }

   @Override
   public int a(l var1, b var2, IBlockState var3, ao var4) {
      return this.j(var3);
   }

   @Override
   public int b(l var1, b var2, IBlockState var3, ao var4) {
      return var4 == ao.dzH ? this.j(var3) : 0;
   }

   @Override
   public boolean yi() {
      return true;
   }

   @Override
   public void yj() {
      float var1 = 0.5F;
      float var2 = 0.125F;
      float var3 = 0.5F;
      this.a(0.0F, 0.375F, 0.0F, 1.0F, 0.625F, 1.0F);
   }

   @Override
   public int yr() {
      return 1;
   }

   protected abstract int l(World var1, b var2);

   protected abstract int j(IBlockState var1);

   protected abstract IBlockState a(IBlockState var1, int var2);
}
