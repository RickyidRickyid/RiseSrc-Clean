package net.minecraft.client.renderer.entity;

import java.util.concurrent.Callable;
import net.minecraft.item.ItemStack;

class RenderItem$4 implements Callable<String> {
   RenderItem$4(RenderItem var1, ItemStack var2) {
      this.bYQ = var2;
   }

   public String IH() {
      return String.valueOf(this.bYQ.afa());
   }
}
