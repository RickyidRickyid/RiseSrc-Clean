package net.minecraft.entity.player;

import java.util.concurrent.Callable;
import net.minecraft.item.ItemStack;

class h implements Callable<String> {
   h(g var1, ItemStack var2) {
      this.cMY = var2;
   }

   public String IH() {
      return this.cMY.getDisplayName();
   }
}
