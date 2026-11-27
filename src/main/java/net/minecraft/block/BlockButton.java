package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public abstract class BlockButton extends Block {
   public static final PropertyDirection aWI = PropertyDirection.cw("facing");
   public static final PropertyBool aWJ = PropertyBool.cv("powered");
   private final boolean aWK;

   protected BlockButton(boolean var1) {
      super(Material.bic);
      this.h(this.aWe.AE().a(aWI, ao.dzI).a(aWJ, false));
      this.P(true);
      this.a(a.csX);
      this.aWK = var1;
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      return null;
   }

   @Override
   public int c(World var1) {
      return this.aWK ? 30 : 20;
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
      return b(var1, var2, var3.ato());
   }

   @Override
   public boolean d(World var1, b var2) {
      for (ao var6 : ao.values()) {
         if (b(var1, var2, var6)) {
            return true;
         }
      }

      return false;
   }

   protected static boolean b(World var0, b var1, ao var2) {
      b var3 = var1.x(var2);
      return var2 == ao.dzG ? World.v(var0, var3) : var0.L(var3).dg().xQ();
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return b(var1, var2, var3.ato()) ? this.yz().a(aWI, var3).a(aWJ, false) : this.yz().a(aWI, ao.dzG).a(aWJ, false);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (this.g(var1, var2, var3) && !b(var1, var2, var3.b(aWI).ato())) {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);
      }
   }

   private boolean g(World var1, b var2, IBlockState var3) {
      if (this.d(var1, var2)) {
         return true;
      } else {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);
         return false;
      }
   }

   @Override
   public void c(l var1, b var2) {
      this.k(var1.L(var2));
   }

   private void k(IBlockState var1) {
      ao var2 = var1.b(aWI);
      boolean var3 = var1.b(aWJ);
      float var4 = 0.25F;
      float var5 = 0.375F;
      float var6 = (float)(var3 ? 1 : 2) / 16.0F;
      float var7 = 0.125F;
      float var8 = 0.1875F;
      switch (var2) {
         case dzL:
            this.a(0.0F, 0.375F, 0.3125F, var6, 0.625F, 0.6875F);
            break;
         case dzK:
            this.a(1.0F - var6, 0.375F, 0.3125F, 1.0F, 0.625F, 0.6875F);
            break;
         case dzJ:
            this.a(0.3125F, 0.375F, 0.0F, 0.6875F, 0.625F, var6);
            break;
         case dzI:
            this.a(0.3125F, 0.375F, 1.0F - var6, 0.6875F, 0.625F, 1.0F);
            break;
         case dzH:
            this.a(0.3125F, 0.0F, 0.375F, 0.6875F, 0.0F + var6, 0.625F);
            break;
         case dzG:
            this.a(0.3125F, 1.0F - var6, 0.375F, 0.6875F, 1.0F, 0.625F);
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (var3.b(aWJ)) {
         return true;
      } else {
         var1.a(var2, var3.a(aWJ, true), 3);
         var1.f(var2, var2);
         var1.a((double)var2.xf() + 0.5, (double)var2.xg() + 0.5, (double)var2.xj() + 0.5, "random.click", 0.3F, 0.6F);
         this.c(var1, var2, var3.b(aWI));
         var1.a(var2, this, this.c(var1));
         return true;
      }
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      if (var3.b(aWJ)) {
         this.c(var1, var2, var3.b(aWI));
      }

      super.d(var1, var2, var3);
   }

   @Override
   public int a(l var1, b var2, IBlockState var3, ao var4) {
      return var3.b(aWJ) ? 15 : 0;
   }

   @Override
   public int b(l var1, b var2, IBlockState var3, ao var4) {
      return !var3.b(aWJ) ? 0 : (var3.b(aWI) == var4 ? 15 : 0);
   }

   @Override
   public boolean yi() {
      return true;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Random var4) {
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (!var1.dGM && var3.b(aWJ)) {
         if (this.aWK) {
            this.h(var1, var2, var3);
         } else {
            var1.d(var2, var3.a(aWJ, false));
            this.c(var1, var2, var3.b(aWI));
            var1.a((double)var2.xf() + 0.5, (double)var2.xg() + 0.5, (double)var2.xj() + 0.5, "random.click", 0.3F, 0.5F);
            var1.f(var2, var2);
         }
      }
   }

   @Override
   public void yj() {
      float var1 = 0.1875F;
      float var2 = 0.125F;
      float var3 = 0.125F;
      this.a(0.3125F, 0.375F, 0.375F, 0.6875F, 0.625F, 0.625F);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Entity var4) {
      if (!var1.dGM && this.aWK && !var3.b(aWJ)) {
         this.h(var1, var2, var3);
      }
   }

   private void h(World var1, b var2, IBlockState var3) {
      this.k(var3);
      List var4 = var1.a(
         net.minecraft.entity.projectile.a.class,
         new AxisAlignedBB(
            (double)var2.xf() + this.aVT,
            (double)var2.xg() + this.aVU,
            (double)var2.xj() + this.aVV,
            (double)var2.xf() + this.aVW,
            (double)var2.xg() + this.aVX,
            (double)var2.xj() + this.aVY
         )
      );
      boolean var5 = !var4.isEmpty();
      boolean var6 = var3.b(aWJ);
      if (var5 && !var6) {
         var1.d(var2, var3.a(aWJ, true));
         this.c(var1, var2, var3.b(aWI));
         var1.f(var2, var2);
         var1.a((double)var2.xf() + 0.5, (double)var2.xg() + 0.5, (double)var2.xj() + 0.5, "random.click", 0.3F, 0.6F);
      }

      if (!var5 && var6) {
         var1.d(var2, var3.a(aWJ, false));
         this.c(var1, var2, var3.b(aWI));
         var1.f(var2, var2);
         var1.a((double)var2.xf() + 0.5, (double)var2.xg() + 0.5, (double)var2.xj() + 0.5, "random.click", 0.3F, 0.5F);
      }

      if (var5) {
         var1.a(var2, this, this.c(var1));
      }
   }

   private void c(World var1, b var2, ao var3) {
      var1.c(var2, this);
      var1.c(var2.x(var3.ato()), this);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWI, switch (var1 & 7) {
         case 0 -> ao.dzG;
         case 1 -> ao.dzL;
         case 2 -> ao.dzK;
         case 3 -> ao.dzJ;
         case 4 -> ao.dzI;
         default -> ao.dzH;
      }).a(aWJ, (var1 & 8) > 0);
   }

   @Override
   public int c(IBlockState var1) {
      byte var2 = switch ((ao)var1.b(aWI)) {
         case dzL -> 1;
         case dzK -> 2;
         case dzJ -> 3;
         case dzI -> 4;
         default -> 5;
         case dzG -> 0;
      };
      if (var1.b(aWJ)) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWI, aWJ);
   }
}
