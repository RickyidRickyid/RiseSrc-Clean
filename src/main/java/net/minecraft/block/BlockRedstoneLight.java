package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockRedstoneLight extends Block {
   private final boolean bdf;

   public BlockRedstoneLight(boolean var1) {
      super(Material.bif);
      this.bdf = var1;
      if (var1) {
         this.J(1.0F);
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      if (!var1.dGM) {
         if (this.bdf && !var1.bb(var2)) {
            var1.a(var2, Blocks.cRb.yz(), 2);
         } else if (!this.bdf && var1.bb(var2)) {
            var1.a(var2, Blocks.cRc.yz(), 2);
         }
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!var1.dGM) {
         if (this.bdf && !var1.bb(var2)) {
            var1.a(var2, this, 4);
         } else if (!this.bdf && var1.bb(var2)) {
            var1.a(var2, Blocks.cRc.yz(), 2);
         }
      }
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (!var1.dGM && this.bdf && !var1.bb(var2)) {
         var1.a(var2, Blocks.cRb.yz(), 2);
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Item.I(Blocks.cRb);
   }

   @Override
   public Item e(World var1, b var2) {
      return Item.I(Blocks.cRb);
   }

   @Override
   protected ItemStack f(IBlockState var1) {
      return new ItemStack(Blocks.cRb);
   }
}
