package net.minecraft.item.crafting;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class j {
   void a(a var1) {
      for (net.minecraft.item.b var5 : net.minecraft.item.b.values()) {
         var1.a(new ItemStack(Items.cVY, 1, var5.aea()), "###", "###", " | ", '#', new ItemStack(Blocks.cPd, 1, var5.yP()), '|', Items.cSS);
      }

      var1.a(new l());
      var1.a(new k());
   }
}
