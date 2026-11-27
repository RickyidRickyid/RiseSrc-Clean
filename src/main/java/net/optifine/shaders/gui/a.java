package net.optifine.shaders.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public class a extends GuiButton {
   public a(int var1, int var2, int var3) {
      super(var1, var2, var3, 22, 20, "");
   }

   @Override
   public void drawButton(net.minecraft.client.d var1, int var2, int var3) {
      if (this.visible) {
         super.drawButton(var1, var2, var3);
         ResourceLocation var4 = new ResourceLocation("optifine/textures/icons.png");
         var1.Cc().a(var4);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         this.drawTexturedModalRect((float)(this.xPosition + 3), this.yPosition + 2, 0, 0, 16, 16);
      }
   }
}
