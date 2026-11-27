package net.minecraft.item.crafting;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class h {
   private final String[][] daM = new String[][]{{"XXX", "X X"}, {"X X", "XXX", "XXX"}, {"XXX", "X X", "X X"}, {"X X", "X X"}};
   private final Item[][] daN = new Item[][]{
      {Items.cTZ, Items.cSD, Items.cSC, Items.cSE},
      {Items.cTk, Items.cTs, Items.cTw, Items.cTA},
      {Items.cTl, Items.cTt, Items.cTx, Items.cTB},
      {Items.cTm, Items.cTu, Items.cTy, Items.cTC},
      {Items.cTn, Items.cTv, Items.cTz, Items.cTD}
   };

   public void a(a var1) {
      for (int var2 = 0; var2 < this.daN[0].length; var2++) {
         Item var3 = this.daN[0][var2];

         for (int var4 = 0; var4 < this.daN.length - 1; var4++) {
            Item var5 = this.daN[var4 + 1][var2];
            var1.a(new ItemStack(var5), this.daM[var4], 'X', var3);
         }
      }
   }
}
