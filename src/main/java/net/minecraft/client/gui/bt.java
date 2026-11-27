package net.minecraft.client.gui;

import net.minecraft.client.renderer.GlStateManager;

class bt extends GuiButton {
   private final boolean bve;

   public bt(int var1, int var2, int var3, boolean var4) {
      super(var1, var2, var3, 23, 13, "");
      this.bve = var4;
   }

   @Override
   public void drawButton(net.minecraft.client.d var1, int var2, int var3) {
      if (this.visible) {
         boolean var4 = var2 >= this.xPosition && var3 >= this.yPosition && var2 < this.xPosition + this.width && var3 < this.yPosition + this.height;
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         var1.Cc().a(bs.buJ);
         byte var5 = 0;
         short var6 = 192;
         if (var4) {
            var5 += 23;
         }

         if (!this.bve) {
            var6 += 13;
         }

         this.drawTexturedModalRect((float)this.xPosition, this.yPosition, var5, var6, 23, 13);
      }
   }
}
