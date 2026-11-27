package net.minecraft.client.gui.inventory;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

class c extends GuiButton {
   private final ResourceLocation bzn;
   private final int bzo;
   private final int bzp;
   private boolean bzq;

   protected c(int var1, int var2, int var3, ResourceLocation var4, int var5, int var6) {
      super(var1, var2, var3, 22, 22, "");
      this.bzn = var4;
      this.bzo = var5;
      this.bzp = var6;
   }

   @Override
   public void drawButton(net.minecraft.client.d var1, int var2, int var3) {
      if (this.visible) {
         var1.Cc().a(b.bzj);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         this.hovered = var2 >= this.xPosition && var3 >= this.yPosition && var2 < this.xPosition + this.width && var3 < this.yPosition + this.height;
         short var4 = 219;
         int var5 = 0;
         if (!this.enabled) {
            var5 += this.width * 2;
         } else if (this.bzq) {
            var5 += this.width * 1;
         } else if (this.hovered) {
            var5 += this.width * 3;
         }

         this.drawTexturedModalRect((float)this.xPosition, this.yPosition, var5, 219, this.width, this.height);
         if (!b.bzj.equals(this.bzn)) {
            var1.Cc().a(this.bzn);
         }

         this.drawTexturedModalRect((float)(this.xPosition + 2), this.yPosition + 2, this.bzo, this.bzp, 18, 18);
      }
   }

   public boolean Ho() {
      return this.bzq;
   }

   public void ak(boolean var1) {
      this.bzq = var1;
   }
}
