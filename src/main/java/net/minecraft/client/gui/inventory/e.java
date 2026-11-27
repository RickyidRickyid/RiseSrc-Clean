package net.minecraft.client.gui.inventory;

import net.minecraft.client.resources.I18n;

class e extends c {
   public e(b var1, int var2, int var3, int var4) {
      super(var2, var3, var4, b.bzj, 90, 220);
      this.bzs = var1;
   }

   @Override
   public void drawButtonForegroundLayer(int var1, int var2) {
      b.b(this.bzs, I18n.b("gui.done"), var1, var2);
   }
}
