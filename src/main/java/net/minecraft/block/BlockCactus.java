package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ad;
import net.minecraft.util.ao;
import net.minecraft.util.ar;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockCactus extends Block {
   public static final PropertyInteger aWM = PropertyInteger.e("age", 0, 15);

   protected BlockCactus() {
      super(Material.bim);
      this.h(this.aWe.AE().a(aWM, 0));
      this.P(true);
      this.a(a.csW);
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      b var5 = var2.arJ();
      if (var1.aG(var5)) {
         int var6 = 1;

         while (var1.L(var2.hr(var6)).dg() == this) {
            var6++;
         }

         if (var6 < 3) {
            int var7 = var3.b(aWM);
            if (var7 == 15) {
               var1.d(var5, this.yz());
               IBlockState var8 = var3.a(aWM, 0);
               var1.a(var2, var8, 4);
               this.a(var1, var5, var8, this);
            } else {
               var1.a(var2, var3.a(aWM, var7 + 1), 4);
            }
         }
      }
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      float var4 = 0.0625F;
      return new AxisAlignedBB(
         (double)((float)var2.xf() + 0.0625F),
         (double)var2.xg(),
         (double)((float)var2.xj() + 0.0625F),
         (double)((float)(var2.xf() + 1) - 0.0625F),
         (double)((float)(var2.xg() + 1) - 0.0625F),
         (double)((float)(var2.xj() + 1) - 0.0625F)
      );
   }

   @Override
   public AxisAlignedBB c(World var1, b var2) {
      float var3 = 0.0625F;
      return new AxisAlignedBB(
         (double)((float)var2.xf() + 0.0625F),
         (double)var2.xg(),
         (double)((float)var2.xj() + 0.0625F),
         (double)((float)(var2.xf() + 1) - 0.0625F),
         (double)(var2.xg() + 1),
         (double)((float)(var2.xj() + 1) - 0.0625F)
      );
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
   public boolean d(World var1, b var2) {
      return super.d(var1, var2) && this.p(var1, var2);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!this.p(var1, var2)) {
         var1.c(var2, true);
      }
   }

   public boolean p(World var1, b var2) {
      for (ao var4 : ar.dAj) {
         if (var1.L(var2.x(var4)).dg().xO().Ai()) {
            return false;
         }
      }

      Block var5 = var1.L(var2.arK()).dg();
      return var5 == Blocks.cQc || var5 == Blocks.cOE;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Entity var4) {
      var4.a(ad.dyy, 1.0F);
   }

   @Override
   public av ya() {
      return av.dBn;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWM, var1);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aWM);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWM);
   }
}
