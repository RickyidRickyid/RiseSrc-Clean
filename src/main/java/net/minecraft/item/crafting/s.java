package net.minecraft.item.crafting;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class s {
   private final String[][] daP = new String[][]{{"XXX", " # ", " # "}, {"X", "#", "#"}, {"XX", "X#", " #"}, {"XX", " #", " #"}};
   private final Object[][] daQ = new Object[][]{
      {Blocks.cOx, Blocks.cOw, Items.cSD, Items.cSC, Items.cSE},
      {Items.cSI, Items.cSM, Items.cSv, Items.cSQ, Items.cSX},
      {Items.cSH, Items.cSL, Items.cSu, Items.cSP, Items.cSW},
      {Items.cSJ, Items.cSN, Items.cSw, Items.cSR, Items.cSY},
      {Items.cTc, Items.cTd, Items.cTe, Items.cTf, Items.cTg}
   };

   public void a(a var1) {
      for (int var2 = 0; var2 < this.daQ[0].length; var2++) {
         Object var3 = this.daQ[0][var2];

         for (int var4 = 0; var4 < this.daQ.length - 1; var4++) {
            Item var5 = (Item)this.daQ[var4 + 1][var2];
            var1.a(new ItemStack(var5), this.daP[var4], '#', Items.cSS, 'X', var3);
         }
      }

      var1.a(new ItemStack(Items.cUy), " #", "# ", '#', Items.cSD);
   }
}
