package net.minecraft.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.settings.c;

public class at extends GuiButton {
   private float sliderValue = 1.0F;
   public boolean dragging;
   private final c btB;
   private final float btC;
   private final float btD;

   public at(int var1, int var2, int var3, c var4) {
      this(var1, var2, var3, var4, 0.0F, 1.0F);
   }

   public at(int var1, int var2, int var3, c var4, float var5, float var6) {
      super(var1, var2, var3, 150, 20, "");
      this.btB = var4;
      this.btC = var5;
      this.btD = var6;
      net.minecraft.client.d var7 = net.minecraft.client.d.BL();
      this.sliderValue = var4.aI(var7.aLB.a(var4));
      this.displayString = var7.aLB.c(var4);
   }

   @Override
   protected int getHoverState(boolean var1) {
      return 0;
   }

   @Override
   protected void mouseDragged(net.minecraft.client.d var1, int var2, int var3) {
      if (this.visible) {
         if (this.dragging) {
            this.sliderValue = (float)(var2 - (this.xPosition + 4)) / (float)(this.width - 8);
            this.sliderValue = net.minecraft.util.bt.I(this.sliderValue, 0.0F, 1.0F);
            float var4 = this.btB.aJ(this.sliderValue);
            var1.aLB.a(this.btB, var4);
            this.sliderValue = this.btB.aI(var4);
            this.displayString = var1.aLB.c(this.btB);
         }

         var1.Cc().a(buttonTextures);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         this.drawTexturedModalRect((float)(this.xPosition + (int)(this.sliderValue * (float)(this.width - 8))), this.yPosition, 0, 66, 4, 20);
         this.drawTexturedModalRect((float)(this.xPosition + (int)(this.sliderValue * (float)(this.width - 8)) + 4), this.yPosition, 196, 66, 4, 20);
      }
   }

   @Override
   public boolean mousePressed(net.minecraft.client.d var1, int var2, int var3) {
      if (super.mousePressed(var1, var2, var3)) {
         this.sliderValue = (float)(var2 - (this.xPosition + 4)) / (float)(this.width - 8);
         this.sliderValue = net.minecraft.util.bt.I(this.sliderValue, 0.0F, 1.0F);
         var1.aLB.a(this.btB, this.btB.aJ(this.sliderValue));
         this.displayString = var1.aLB.c(this.btB);
         this.dragging = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void mouseReleased(int var1, int var2) {
      this.dragging = false;
   }
}
