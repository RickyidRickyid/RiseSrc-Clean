package net.minecraft.client.gui.inventory;

import net.minecraft.client.resources.I18n;

class f extends c {
   private final int bzt;
   private final int bzu;

   public f(b var1, int var2, int var3, int var4, int var5, int var6) {
      super(var2, var3, var4, i.bzD, 0 + net.minecraft.potion.a.djJ[var5].ajK() % 8 * 18, 198 + net.minecraft.potion.a.djJ[var5].ajK() / 8 * 18);
      this.bzv = var1;
      this.bzt = var5;
      this.bzu = var6;
   }

   @Override
   public void drawButtonForegroundLayer(int var1, int var2) {
      String var3 = I18n.b(net.minecraft.potion.a.djJ[this.bzt].getName());
      if (this.bzu >= 3 && this.bzt != net.minecraft.potion.a.djV.dkr) {
         var3 = var3 + " II";
      }

      b.c(this.bzv, var3, var1, var2);
   }
}
