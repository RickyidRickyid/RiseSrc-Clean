package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class BlockOre extends Block {
   public BlockOre() {
      this(Material.bhQ.Aw());
   }

   public BlockOre(MapColor var1) {
      super(Material.bhQ, var1);
      this.a(a.csV);
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return this == Blocks.cOI
         ? Items.cSB
         : (
            this == Blocks.cPy
               ? Items.cSC
               : (this == Blocks.cOP ? Items.cUq : (this == Blocks.cRh ? Items.cVi : (this == Blocks.cRG ? Items.cVA : Item.I(this))))
         );
   }

   @Override
   public int a(Random var1) {
      return this == Blocks.cOP ? 4 + var1.nextInt(5) : 1;
   }

   @Override
   public int a(int var1, Random var2) {
      if (var1 > 0 && Item.I(this) != this.a((IBlockState)this.yy().AC().iterator().next(), var2, var1)) {
         int var3 = var2.nextInt(var1 + 2) - 1;
         if (var3 < 0) {
            var3 = 0;
         }

         return this.a(var2) * (var3 + 1);
      } else {
         return this.a(var2);
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
      super.a(var1, var2, var3, var4, var5);
      if (this.a(var3, var1.dGA, var5) != Item.I(this)) {
         int var6 = 0;
         if (this == Blocks.cOI) {
            var6 = bt.b(var1.dGA, 0, 2);
         } else if (this == Blocks.cPy) {
            var6 = bt.b(var1.dGA, 3, 7);
         } else if (this == Blocks.cRh) {
            var6 = bt.b(var1.dGA, 3, 7);
         } else if (this == Blocks.cOP) {
            var6 = bt.b(var1.dGA, 2, 5);
         } else if (this == Blocks.cRG) {
            var6 = bt.b(var1.dGA, 2, 5);
         }

         this.a(var1, var2, var6);
      }
   }

   @Override
   public int f(World var1, b var2) {
      return 0;
   }

   @Override
   public int d(IBlockState var1) {
      return this == Blocks.cOP ? net.minecraft.item.b.cYd.aea() : 0;
   }
}
