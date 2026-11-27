package net.minecraft.client.gui;

import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;

class bz extends GuiButton {
   private final SoundCategory bvy;
   private final String bvz;
   public float bvA;
   public boolean bvB;

   public bz(by var1, int var2, int var3, int var4, SoundCategory var5, boolean var6) {
      super(var2, var3, var4, var6 ? 310 : 150, 20, "");
      this.bvC = var1;
      this.bvA = 1.0F;
      this.bvy = var5;
      this.bvz = I18n.b("soundCategory." + var5.Df());
      this.displayString = this.bvz + ": " + var1.c(var5);
      this.bvA = var1.bvv.d(var5);
   }

   @Override
   protected int getHoverState(boolean var1) {
      return 0;
   }

   @Override
   protected void mouseDragged(net.minecraft.client.d var1, int var2, int var3) {
      if (this.visible) {
         if (this.bvB) {
            this.bvA = (float)(var2 - (this.xPosition + 4)) / (float)(this.width - 8);
            this.bvA = net.minecraft.util.bt.I(this.bvA, 0.0F, 1.0F);
            var1.aLB.a(this.bvy, this.bvA);
            var1.aLB.Rw();
            this.displayString = this.bvz + ": " + this.bvC.c(this.bvy);
         }

         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         this.drawTexturedModalRect((float)(this.xPosition + (int)(this.bvA * (float)(this.width - 8))), this.yPosition, 0, 66, 4, 20);
         this.drawTexturedModalRect((float)(this.xPosition + (int)(this.bvA * (float)(this.width - 8)) + 4), this.yPosition, 196, 66, 4, 20);
      }
   }

   @Override
   public boolean mousePressed(net.minecraft.client.d var1, int var2, int var3) {
      if (super.mousePressed(var1, var2, var3)) {
         this.bvA = (float)(var2 - (this.xPosition + 4)) / (float)(this.width - 8);
         this.bvA = net.minecraft.util.bt.I(this.bvA, 0.0F, 1.0F);
         var1.aLB.a(this.bvy, this.bvA);
         var1.aLB.Rw();
         this.displayString = this.bvz + ": " + this.bvC.c(this.bvy);
         this.bvB = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void playPressSound(SoundHandler var1) {
   }

   @Override
   public void mouseReleased(int var1, int var2) {
      if (this.bvB) {
         if (this.bvy == SoundCategory.bmf) {
            float var3 = 1.0F;
         } else {
            this.bvC.bvv.d(this.bvy);
         }

         by.aHu.Cj().a(PositionedSoundRecord.a(new ResourceLocation("gui.button.press"), 1.0F));
      }

      this.bvB = false;
   }
}
