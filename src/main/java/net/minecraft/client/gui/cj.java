package net.minecraft.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;

public class cj extends GuiButton {
   private float bwo = 1.0F;
   public boolean bwp;
   private final String bwq;
   private final float bwr;
   private final float bws;
   private final bg bwt;
   private final ck bwu;

   public cj(bg var1, int var2, int var3, int var4, String var5, float var6, float var7, float var8, ck var9) {
      super(var2, var3, var4, 150, 20, "");
      this.bwq = var5;
      this.bwr = var6;
      this.bws = var7;
      this.bwo = (var8 - var6) / (var7 - var6);
      this.bwu = var9;
      this.bwt = var1;
      this.displayString = this.GG();
   }

   public float GE() {
      return this.bwr + (this.bws - this.bwr) * this.bwo;
   }

   public void a(float var1, boolean var2) {
      this.bwo = (var1 - this.bwr) / (this.bws - this.bwr);
      this.displayString = this.GG();
      if (var2) {
         this.bwt.c(this.id, this.GE());
      }
   }

   public float GF() {
      return this.bwo;
   }

   private String GG() {
      return this.bwu == null ? I18n.b(this.bwq) + ": " + this.GE() : this.bwu.b(this.id, I18n.b(this.bwq), this.GE());
   }

   @Override
   protected int getHoverState(boolean var1) {
      return 0;
   }

   @Override
   protected void mouseDragged(net.minecraft.client.d var1, int var2, int var3) {
      if (this.visible) {
         if (this.bwp) {
            this.bwo = (float)(var2 - (this.xPosition + 4)) / (float)(this.width - 8);
            if (this.bwo < 0.0F) {
               this.bwo = 0.0F;
            }

            if (this.bwo > 1.0F) {
               this.bwo = 1.0F;
            }

            this.displayString = this.GG();
            this.bwt.c(this.id, this.GE());
         }

         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         this.drawTexturedModalRect((float)(this.xPosition + (int)(this.bwo * (float)(this.width - 8))), this.yPosition, 0, 66, 4, 20);
         this.drawTexturedModalRect((float)(this.xPosition + (int)(this.bwo * (float)(this.width - 8)) + 4), this.yPosition, 196, 66, 4, 20);
      }
   }

   public void V(float var1) {
      this.bwo = var1;
      this.displayString = this.GG();
      this.bwt.c(this.id, this.GE());
   }

   @Override
   public boolean mousePressed(net.minecraft.client.d var1, int var2, int var3) {
      if (super.mousePressed(var1, var2, var3)) {
         this.bwo = (float)(var2 - (this.xPosition + 4)) / (float)(this.width - 8);
         if (this.bwo < 0.0F) {
            this.bwo = 0.0F;
         }

         if (this.bwo > 1.0F) {
            this.bwo = 1.0F;
         }

         this.displayString = this.GG();
         this.bwt.c(this.id, this.GE());
         this.bwp = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void mouseReleased(int var1, int var2) {
      this.bwp = false;
   }
}
