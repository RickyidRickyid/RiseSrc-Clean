package net.minecraft.client.gui;

import net.minecraft.client.renderer.GlStateManager;

public class ak extends GuiButton {
   private boolean bsh = false;

   public ak(int var1, int var2, int var3) {
      super(var1, var2, var3, 20, 20, "");
   }

   public boolean Fs() {
      return this.bsh;
   }

   public void ac(boolean var1) {
      this.bsh = var1;
   }

   @Override
   public void drawButton(net.minecraft.client.d var1, int var2, int var3) {
      if (this.visible) {
         var1.Cc().a(GuiButton.buttonTextures);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         boolean var4 = var2 >= this.xPosition && var3 >= this.yPosition && var2 < this.xPosition + this.width && var3 < this.yPosition + this.height;
         al var5;
         if (this.bsh) {
            if (!this.enabled) {
               var5 = al.bsk;
            } else if (var4) {
               var5 = al.bsj;
            } else {
               var5 = al.bsi;
            }
         } else if (!this.enabled) {
            var5 = al.bsn;
         } else if (var4) {
            var5 = al.bsm;
         } else {
            var5 = al.bsl;
         }

         this.drawTexturedModalRect((float)this.xPosition, this.yPosition, var5.Ft(), var5.Fu(), this.width, this.height);
      }
   }
}
