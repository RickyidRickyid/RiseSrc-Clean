package net.minecraft.client.gui;

import net.minecraft.client.resources.I18n;

public class ah extends GuiButton {
   private boolean bse;
   private final String bsf;
   private final bg bsg;

   public ah(bg var1, int var2, int var3, int var4, String var5, boolean var6) {
      super(var2, var3, var4, 150, 20, "");
      this.bsf = var5;
      this.bse = var6;
      this.displayString = this.Fr();
      this.bsg = var1;
   }

   private String Fr() {
      return I18n.b(this.bsf) + ": " + (this.bse ? I18n.b("gui.yes") : I18n.b("gui.no"));
   }

   public void ab(boolean var1) {
      this.bse = var1;
      this.displayString = this.Fr();
      this.bsg.i(this.id, var1);
   }

   @Override
   public boolean mousePressed(net.minecraft.client.d var1, int var2, int var3) {
      if (super.mousePressed(var1, var2, var3)) {
         this.bse = !this.bse;
         this.displayString = this.Fr();
         this.bsg.i(this.id, this.bse);
         return true;
      } else {
         return false;
      }
   }
}
