package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockNetherWart extends BlockBush {
   public static final PropertyInteger baD = PropertyInteger.e("age", 0, 3);

   protected BlockNetherWart() {
      super(Material.bhW, MapColor.bhC);
      this.h(this.aWe.AE().a(baD, 0));
      this.P(true);
      float var1 = 0.5F;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.25F, 1.0F);
      this.a(null);
   }

   @Override
   protected boolean l(Block var1) {
      return var1 == Blocks.cQo;
   }

   @Override
   public boolean f(World var1, b var2, IBlockState var3) {
      return this.l(var1.L(var2.arK()).dg());
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      int var5 = var3.b(baD);
      if (var5 < 3 && var4.nextInt(10) == 0) {
         var3 = var3.a(baD, var5 + 1);
         var1.a(var2, var3, 2);
      }

      super.b(var1, var2, var3, var4);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
      if (!var1.dGM) {
         int var6 = 1;
         if (var3.b(baD) >= 3) {
            var6 = 2 + var1.dGA.nextInt(3);
            if (var5 > 0) {
               var6 += var1.dGA.nextInt(var5 + 1);
            }
         }

         for (int var7 = 0; var7 < var6; var7++) {
            a(var1, var2, new ItemStack(Items.cUS));
         }
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return null;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public Item e(World var1, b var2) {
      return Items.cUS;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(baD, var1);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(baD);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, baD);
   }
}
