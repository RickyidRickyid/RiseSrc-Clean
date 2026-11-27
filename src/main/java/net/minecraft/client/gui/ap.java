package net.minecraft.client.gui;

import net.minecraft.client.renderer.GlStateManager;

class ap extends GuiButton {
   private final boolean bta;

   public ap(int var1, int var2, int var3, boolean var4) {
      super(var1, var2, var3, 12, 19, "");
      this.bta = var4;
   }

   @Override
   public void drawButton(net.minecraft.client.d var1, int var2, int var3) {
      if (this.visible) {
         var1.Cc().a(ao.bsU);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         boolean var4 = var2 >= this.xPosition && var3 >= this.yPosition && var2 < this.xPosition + this.width && var3 < this.yPosition + this.height;
         int var5 = 0;
         int var6 = 176;
         if (!this.enabled) {
            var6 += this.width * 2;
         } else if (var4) {
            var6 += this.width;
         }

         if (!this.bta) {
            var5 += this.height;
         }

         this.drawTexturedModalRect((float)this.xPosition, this.yPosition, var6, var5, this.width, this.height);
      }
   }
}
