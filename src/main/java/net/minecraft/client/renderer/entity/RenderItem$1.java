package net.minecraft.client.renderer.entity;

import java.util.concurrent.Callable;
import net.minecraft.item.ItemStack;

class RenderItem$1 implements Callable<String> {
   RenderItem$1(RenderItem var1, ItemStack var2) {
      this.bYN = var2;
   }

   public String IH() {
      return String.valueOf(this.bYN.bP());
   }
}
