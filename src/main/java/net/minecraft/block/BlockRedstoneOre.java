package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockRedstoneOre extends Block {
   private final boolean bdg;

   public BlockRedstoneOre(boolean var1) {
      super(Material.bhQ);
      if (var1) {
         this.P(true);
      }

      this.bdg = var1;
   }

   @Override
   public int c(World var1) {
      return 30;
   }

   @Override
   public void a(World var1, b var2, EntityPlayer var3) {
      this.Q(var1, var2);
      super.a(var1, var2, var3);
   }

   @Override
   public void a(World var1, b var2, Entity var3) {
      this.Q(var1, var2);
      super.a(var1, var2, var3);
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      this.Q(var1, var2);
      return super.a(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private void Q(World var1, b var2) {
      this.R(var1, var2);
      if (this == Blocks.cPU) {
         var1.d(var2, Blocks.cPV.yz());
      }
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (this == Blocks.cPV) {
         var1.d(var2, Blocks.cPU.yz());
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Items.cTW;
   }

   @Override
   public int a(int var1, Random var2) {
      return this.a(var2) + var2.nextInt(var1 + 1);
   }

   @Override
   public int a(Random var1) {
      return 4 + var1.nextInt(2);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
      super.a(var1, var2, var3, var4, var5);
      if (this.a(var3, var1.dGA, var5) != Item.I(this)) {
         int var6 = 1 + var1.dGA.nextInt(5);
         this.a(var1, var2, var6);
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      if (this.bdg) {
         this.R(var1, var2);
      }
   }

   private void R(World var1, b var2) {
      Random var3 = var1.dGA;
      double var4 = 0.0625;

      for (int var6 = 0; var6 < 6; var6++) {
         double var7 = (double)((float)var2.xf() + var3.nextFloat());
         double var9 = (double)((float)var2.xg() + var3.nextFloat());
         double var11 = (double)((float)var2.xj() + var3.nextFloat());
         if (var6 == 0 && !var1.L(var2.arJ()).dg().xX()) {
            var9 = (double)var2.xg() + 0.0625 + 1.0;
         }

         if (var6 == 1 && !var1.L(var2.arK()).dg().xX()) {
            var9 = (double)var2.xg() - 0.0625;
         }

         if (var6 == 2 && !var1.L(var2.arM()).dg().xX()) {
            var11 = (double)var2.xj() + 0.0625 + 1.0;
         }

         if (var6 == 3 && !var1.L(var2.arL()).dg().xX()) {
            var11 = (double)var2.xj() - 0.0625;
         }

         if (var6 == 4 && !var1.L(var2.arO()).dg().xX()) {
            var7 = (double)var2.xf() + 0.0625 + 1.0;
         }

         if (var6 == 5 && !var1.L(var2.arN()).dg().xX()) {
            var7 = (double)var2.xf() - 0.0625;
         }

         if (var7 < (double)var2.xf()
            || var7 > (double)(var2.xf() + 1)
            || var9 < 0.0
            || var9 > (double)(var2.xg() + 1)
            || var11 < (double)var2.xj()
            || var11 > (double)(var2.xj() + 1)) {
            var1.a(as.dAQ, var7, var9, var11, 0.0, 0.0, 0.0);
         }
      }
   }

   @Override
   protected ItemStack f(IBlockState var1) {
      return new ItemStack(Blocks.cPU);
   }
}
