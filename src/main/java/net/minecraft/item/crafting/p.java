package net.minecraft.item.crafting;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class p {
   private final Object[][] daO = new Object[][]{
      {Blocks.cPj, new ItemStack(Items.cSE, 9)},
      {Blocks.cPk, new ItemStack(Items.cSD, 9)},
      {Blocks.cPz, new ItemStack(Items.cSC, 9)},
      {Blocks.cRl, new ItemStack(Items.cVi, 9)},
      {Blocks.cOQ, new ItemStack(Items.cUq, 9, net.minecraft.item.b.cYd.aea())},
      {Blocks.cRF, new ItemStack(Items.cTW, 9)},
      {Blocks.cRS, new ItemStack(Items.cSB, 9, 0)},
      {Blocks.cRP, new ItemStack(Items.cTi, 9)},
      {Blocks.cRW, new ItemStack(Items.cUg, 9)}
   };

   public void a(a var1) {
      for (int var2 = 0; var2 < this.daO.length; var2++) {
         Block var3 = (Block)this.daO[var2][0];
         ItemStack var4 = (ItemStack)this.daO[var2][1];
         var1.a(new ItemStack(var3), "###", "###", "###", '#', var4);
         var1.a(var4, "#", '#', var3);
      }

      var1.a(new ItemStack(Items.cSE), "###", "###", "###", '#', Items.cUR);
      var1.a(new ItemStack(Items.cUR, 9), "#", '#', Items.cSE);
   }
}
