package net.minecraft.item.crafting;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class t {
   private final String[][] daR = new String[][]{{"X", "X", "#"}};
   private final Object[][] daS = new Object[][]{
      {Blocks.cOx, Blocks.cOw, Items.cSD, Items.cSC, Items.cSE}, {Items.cSG, Items.cSK, Items.cSF, Items.cSO, Items.cSV}
   };

   public void a(a var1) {
      for (int var2 = 0; var2 < this.daS[0].length; var2++) {
         Object var3 = this.daS[0][var2];

         for (int var4 = 0; var4 < this.daS.length - 1; var4++) {
            Item var5 = (Item)this.daS[var4 + 1][var2];
            var1.a(new ItemStack(var5), this.daR[var4], '#', Items.cSS, 'X', var3);
         }
      }

      var1.a(new ItemStack(Items.cSz, 1), " #X", "# X", " #X", 'X', Items.cSZ, '#', Items.cSS);
      var1.a(new ItemStack(Items.cSA, 4), "X", "#", "Y", 'Y', Items.cTa, 'X', Items.cTE, '#', Items.cSS);
   }
}
