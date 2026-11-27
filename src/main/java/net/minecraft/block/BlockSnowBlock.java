package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.g;

public class BlockSnowBlock extends Block {
   protected BlockSnowBlock() {
      super(Material.bil);
      this.P(true);
      this.a(a.csV);
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Items.cTX;
   }

   @Override
   public int a(Random var1) {
      return 4;
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (var1.b(g.dFq, var2) > 11) {
         this.a(var1, var2, var1.L(var2), 0);
         var1.aL(var2);
      }
   }
}
