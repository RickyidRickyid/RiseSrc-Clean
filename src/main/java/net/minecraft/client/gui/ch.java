package net.minecraft.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;

public class ch extends cl {
   private final net.minecraft.realms.u bwn;

   public ch(net.minecraft.realms.u var1, int var2, int var3, int var4, int var5, int var6) {
      super(net.minecraft.client.d.BL(), var2, var3, var4, var5, var6);
      this.bwn = var1;
   }

   @Override
   protected int getSize() {
      return this.bwn.getItemCount();
   }

   @Override
   protected void elementClicked(int var1, boolean var2, int var3, int var4) {
      this.bwn.selectItem(var1, var2, var3, var4);
   }

   @Override
   protected boolean isSelected(int var1) {
      return this.bwn.isSelectedItem(var1);
   }

   @Override
   protected void drawBackground() {
      this.bwn.renderBackground();
   }

   @Override
   protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.bwn.renderItem(var1, var2, var3, var4, var5, var6);
   }

   public int getWidth() {
      return super.width;
   }

   public int cM() {
      return super.mouseY;
   }

   public int cL() {
      return super.mouseX;
   }

   @Override
   protected int getContentHeight() {
      return this.bwn.getMaxPosition();
   }

   @Override
   protected int getScrollBarX() {
      return this.bwn.getScrollbarPosition();
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      if (this.field_178041_q) {
         this.mouseX = var1;
         this.mouseY = var2;
         this.drawBackground();
         int var4 = this.getScrollBarX();
         int var5 = var4 + 6;
         this.bindAmountScrolled();
         GlStateManager.Km();
         GlStateManager.Ks();
         Tessellator var6 = Tessellator.LU();
         WorldRenderer var7 = var6.LV();
         int var8 = this.left + this.width / 2 - this.getListWidth() / 2 + 2;
         int var9 = this.top + 4 - (int)this.amountScrolled;
         if (this.hasListHeader) {
            this.drawListHeader(var8, var9, var6);
         }

         this.drawSelectionBox(var8, var9, var1, var2);
         GlStateManager.Kp();
         byte var10 = 4;
         this.overlayBackground(0, this.top, 255, 255);
         this.overlayBackground(this.bottom, this.height, 255, 255);
         GlStateManager.uk();
         GlStateManager.h(770, 771, 0, 1);
         GlStateManager.Kk();
         GlStateManager.cP(7425);
         GlStateManager.KA();
         int var11 = this.func_148135_f();
         if (var11 > 0) {
            int var12 = (this.bottom - this.top) * (this.bottom - this.top) / this.getContentHeight();
            var12 = net.minecraft.util.bt.F(var12, 32, this.bottom - this.top - 8);
            int var13 = (int)this.amountScrolled * (this.bottom - this.top - var12) / var11 + this.top;
            if (var13 < this.top) {
               var13 = this.top;
            }

            var7.a(7, DefaultVertexFormats.cfg);
            var7.H((double)var4, (double)this.bottom, 0.0).s(0.0, 1.0).s(0, 0, 0, 255).Mj();
            var7.H((double)var5, (double)this.bottom, 0.0).s(1.0, 1.0).s(0, 0, 0, 255).Mj();
            var7.H((double)var5, (double)this.top, 0.0).s(1.0, 0.0).s(0, 0, 0, 255).Mj();
            var7.H((double)var4, (double)this.top, 0.0).s(0.0, 0.0).s(0, 0, 0, 255).Mj();
            var6.qu();
            var7.a(7, DefaultVertexFormats.cfg);
            var7.H((double)var4, (double)(var13 + var12), 0.0).s(0.0, 1.0).s(128, 128, 128, 255).Mj();
            var7.H((double)var5, (double)(var13 + var12), 0.0).s(1.0, 1.0).s(128, 128, 128, 255).Mj();
            var7.H((double)var5, (double)var13, 0.0).s(1.0, 0.0).s(128, 128, 128, 255).Mj();
            var7.H((double)var4, (double)var13, 0.0).s(0.0, 0.0).s(128, 128, 128, 255).Mj();
            var6.qu();
            var7.a(7, DefaultVertexFormats.cfg);
            var7.H((double)var4, (double)(var13 + var12 - 1), 0.0).s(0.0, 1.0).s(192, 192, 192, 255).Mj();
            var7.H((double)(var5 - 1), (double)(var13 + var12 - 1), 0.0).s(1.0, 1.0).s(192, 192, 192, 255).Mj();
            var7.H((double)(var5 - 1), (double)var13, 0.0).s(1.0, 0.0).s(192, 192, 192, 255).Mj();
            var7.H((double)var4, (double)var13, 0.0).s(0.0, 0.0).s(192, 192, 192, 255).Mj();
            var6.qu();
         }

         this.func_148142_b(var1, var2);
         GlStateManager.Kz();
         GlStateManager.cP(7424);
         GlStateManager.uf();
         GlStateManager.ul();
      }
   }
}
