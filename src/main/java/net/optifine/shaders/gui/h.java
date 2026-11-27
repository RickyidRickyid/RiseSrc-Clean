package net.optifine.shaders.gui;

import net.minecraft.client.gui.bp;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.bt;
import net.optifine.shaders.config.o;

public class h extends d {
   private float sliderValue = 1.0F;
   public boolean dragging;
   private o eLw = null;

   public h(int var1, int var2, int var3, int var4, int var5, o var6, String var7) {
      super(var1, var2, var3, var4, var5, var6, var7);
      this.eLw = var6;
      this.sliderValue = var6.aIW();
      this.displayString = e.b(var6, this.width);
   }

   @Override
   protected int getHoverState(boolean var1) {
      return 0;
   }

   @Override
   protected void mouseDragged(net.minecraft.client.d var1, int var2, int var3) {
      if (this.visible) {
         if (this.dragging && !bp.isShiftKeyDown()) {
            this.sliderValue = (float)(var2 - (this.xPosition + 4)) / (float)(this.width - 8);
            this.sliderValue = bt.I(this.sliderValue, 0.0F, 1.0F);
            this.eLw.ck(this.sliderValue);
            this.sliderValue = this.eLw.aIW();
            this.displayString = e.b(this.eLw, this.width);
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
         this.sliderValue = bt.I(this.sliderValue, 0.0F, 1.0F);
         this.eLw.ck(this.sliderValue);
         this.displayString = e.b(this.eLw, this.width);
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

   @Override
   public void aJh() {
      this.sliderValue = this.eLw.aIW();
   }

   @Override
   public boolean aJi() {
      return false;
   }
}
