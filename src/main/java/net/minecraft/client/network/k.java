package net.minecraft.client.network;

import net.minecraft.client.gui.cu;
import net.minecraft.client.resources.I18n;

class k implements Runnable {
   k(h var1, String var2, String var3) {
      this.bIA = var1;
      this.bIy = var2;
      this.bIz = var3;
   }

   @Override
   public void run() {
      this.bIA.bIm.a(new cu(new l(this), I18n.b("multiplayer.texturePrompt.line1"), I18n.b("multiplayer.texturePrompt.line2"), 0));
   }
}
