package net.minecraft.client.renderer.entity;

import java.util.concurrent.Callable;
import net.minecraft.item.ItemStack;

class RenderItem$3 implements Callable<String> {
   RenderItem$3(RenderItem var1, ItemStack var2) {
      this.bYP = var2;
   }

   public String IH() {
      return String.valueOf(this.bYP.aeW());
   }
}
