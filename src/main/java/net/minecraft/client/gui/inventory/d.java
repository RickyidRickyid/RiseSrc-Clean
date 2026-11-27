package net.minecraft.client.gui.inventory;

import net.minecraft.client.resources.I18n;

class d extends c {
   public d(b var1, int var2, int var3, int var4) {
      super(var2, var3, var4, b.bzj, 112, 220);
      this.bzr = var1;
   }

   @Override
   public void drawButtonForegroundLayer(int var1, int var2) {
      b.a(this.bzr, I18n.b("gui.cancel"), var1, var2);
   }
}
