package net.minecraft.client.gui;

import net.minecraft.client.renderer.GlStateManager;

public class d extends GuiButton {
   public d(int var1, int var2, int var3) {
      super(var1, var2, var3, 20, 20, "");
   }

   @Override
   public void drawButton(net.minecraft.client.d var1, int var2, int var3) {
      if (this.visible) {
         var1.Cc().a(GuiButton.buttonTextures);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         boolean var4 = var2 >= this.xPosition && var3 >= this.yPosition && var2 < this.xPosition + this.width && var3 < this.yPosition + this.height;
         int var5 = 106;
         if (var4) {
            var5 += this.height;
         }

         this.drawTexturedModalRect((float)this.xPosition, this.yPosition, 0, var5, this.width, this.height);
      }
   }
}
