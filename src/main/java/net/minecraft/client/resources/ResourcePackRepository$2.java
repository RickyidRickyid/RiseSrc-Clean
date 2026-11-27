package net.minecraft.client.resources;

import net.minecraft.client.d;
import net.minecraft.client.gui.cd;

class ResourcePackRepository$2 implements Runnable {
   ResourcePackRepository$2(ResourcePackRepository var1, d var2, cd var3) {
      this.chd = var2;
      this.che = var3;
   }

   @Override
   public void run() {
      this.chd.a(this.che);
   }
}
