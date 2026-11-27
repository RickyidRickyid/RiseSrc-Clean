package net.minecraft.client.gui;

import hackclient.rise.agu;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.input.Mouse;

public abstract class cl {
   protected final net.minecraft.client.d mc;
   protected int width;
   protected int height;
   protected int top;
   protected int bottom;
   protected int right;
   protected int left;
   protected final int slotHeight;
   private int scrollUpButtonID;
   private int scrollDownButtonID;
   protected int mouseX;
   protected int mouseY;
   protected boolean field_148163_i = true;
   protected int initialClickY = -2;
   protected float scrollMultiplier;
   protected float amountScrolled;
   protected int selectedElement = -1;
   protected long lastClicked;
   protected boolean field_178041_q = true;
   protected boolean showSelectionBox = true;
   protected boolean hasListHeader;
   protected int headerPadding;
   private boolean enabled = true;
   agu scrollUtil = new agu();

   public cl(net.minecraft.client.d var1, int var2, int var3, int var4, int var5, int var6) {
      this.mc = var1;
      this.width = var2;
      this.height = var3;
      this.top = var4;
      this.bottom = var5;
      this.slotHeight = var6;
      this.left = 0;
      this.right = var2;
   }

   public void setDimensions(int var1, int var2, int var3, int var4) {
      this.width = var1;
      this.height = var2;
      this.top = var3;
      this.bottom = var4;
      this.left = 0;
      this.right = var1;
   }

   public void setShowSelectionBox(boolean var1) {
      this.showSelectionBox = var1;
   }

   protected void setHasListHeader(boolean var1, int var2) {
      this.hasListHeader = var1;
      this.headerPadding = var2;
      if (!var1) {
         this.headerPadding = 0;
      }
   }

   protected abstract int getSize();

   protected abstract void elementClicked(int var1, boolean var2, int var3, int var4);

   protected abstract boolean isSelected(int var1);

   protected int getContentHeight() {
      return this.getSize() * this.slotHeight + this.headerPadding;
   }

   protected abstract void drawBackground();

   protected void func_178040_a(int var1, int var2, int var3) {
   }

   protected abstract void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6);

   protected void drawListHeader(int var1, int var2, Tessellator var3) {
   }

   protected void func_148132_a(int var1, int var2) {
   }

   protected void func_148142_b(int var1, int var2) {
   }

   public int getSlotIndexFromScreenCoords(int var1, int var2) {
      int var3 = this.left + this.width / 2 - this.getListWidth() / 2;
      int var4 = this.left + this.width / 2 + this.getListWidth() / 2;
      int var5 = var2 - this.top - this.headerPadding + (int)this.amountScrolled - 4;
      int var6 = var5 / this.slotHeight;
      return var1 < this.getScrollBarX() && var1 >= var3 && var1 <= var4 && var6 >= 0 && var5 >= 0 && var6 < this.getSize() ? var6 : -1;
   }

   public void registerScrollButtons(int var1, int var2) {
      this.scrollUpButtonID = var1;
      this.scrollDownButtonID = var2;
   }

   protected void bindAmountScrolled() {
      this.amountScrolled = net.minecraft.util.bt.I(this.amountScrolled, 0.0F, (float)this.func_148135_f());
   }

   public int func_148135_f() {
      return Math.max(0, this.getContentHeight() - (this.bottom - this.top - 4));
   }

   public int getAmountScrolled() {
      return (int)this.amountScrolled;
   }

   public boolean isMouseYWithinSlotBounds(int var1) {
      return var1 >= this.top && var1 <= this.bottom && this.mouseX >= this.left && this.mouseX <= this.right;
   }

   public void scrollBy(int var1) {
      this.amountScrolled += (float)var1;
      this.bindAmountScrolled();
      this.initialClickY = -2;
   }

   public void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id == this.scrollUpButtonID) {
            this.amountScrolled = this.amountScrolled - (float)(this.slotHeight * 2 / 3);
            this.initialClickY = -2;
            this.bindAmountScrolled();
         } else if (var1.id == this.scrollDownButtonID) {
            this.amountScrolled = this.amountScrolled + (float)(this.slotHeight * 2 / 3);
            this.initialClickY = -2;
            this.bindAmountScrolled();
         }
      }
   }

   public void drawScreen(int var1, int var2, float var3) {
      if (this.field_178041_q) {
         this.mouseX = var1;
         this.mouseY = var2;
         this.drawBackground();
         int var4 = this.getScrollBarX();
         int var5 = var4 + 6;
         GlStateManager.Km();
         GlStateManager.Ks();
         Tessellator var6 = Tessellator.LU();
         WorldRenderer var7 = var6.LV();
         this.drawContainerBackground(var6);
         this.scrollUtil.X((double)(-this.func_148135_f()));
         this.scrollUtil.ri();
         this.amountScrolled = (float)(-this.scrollUtil.scroll);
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
         var7.a(7, DefaultVertexFormats.cfg);
         var7.H((double)this.left, (double)(this.top + 4), 0.0).s(0.0, 1.0).s(0, 0, 0, 0).Mj();
         var7.H((double)this.right, (double)(this.top + 4), 0.0).s(1.0, 1.0).s(0, 0, 0, 0).Mj();
         var7.H((double)this.right, (double)this.top, 0.0).s(1.0, 0.0).s(0, 0, 0, 255).Mj();
         var7.H((double)this.left, (double)this.top, 0.0).s(0.0, 0.0).s(0, 0, 0, 255).Mj();
         var6.qu();
         var7.a(7, DefaultVertexFormats.cfg);
         var7.H((double)this.left, (double)this.bottom, 0.0).s(0.0, 1.0).s(0, 0, 0, 255).Mj();
         var7.H((double)this.right, (double)this.bottom, 0.0).s(1.0, 1.0).s(0, 0, 0, 255).Mj();
         var7.H((double)this.right, (double)(this.bottom - 4), 0.0).s(1.0, 0.0).s(0, 0, 0, 0).Mj();
         var7.H((double)this.left, (double)(this.bottom - 4), 0.0).s(0.0, 0.0).s(0, 0, 0, 0).Mj();
         var6.qu();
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

   public void handleMouseInput() {
      if (this.isMouseYWithinSlotBounds(this.mouseY)) {
         if (Mouse.getEventButton() == 0 && Mouse.getEventButtonState() && this.mouseY >= this.top && this.mouseY <= this.bottom) {
            int var1 = (this.width - this.getListWidth()) / 2;
            int var2 = (this.width + this.getListWidth()) / 2;
            int var3 = this.mouseY - this.top - this.headerPadding + (int)this.amountScrolled - 4;
            int var4 = var3 / this.slotHeight;
            if (var4 < this.getSize() && this.mouseX >= var1 && this.mouseX <= var2 && var4 >= 0 && var3 >= 0) {
               this.elementClicked(var4, false, this.mouseX, this.mouseY);
               this.selectedElement = var4;
            } else if (this.mouseX >= var1 && this.mouseX <= var2 && var3 < 0) {
               this.func_148132_a(this.mouseX - var1, this.mouseY - this.top + (int)this.amountScrolled - 4);
            }
         }

         if (!Mouse.isButtonDown(0) || !this.getEnabled()) {
            this.initialClickY = -1;
         } else if (this.initialClickY == -1) {
            boolean var10 = true;
            if (this.mouseY >= this.top && this.mouseY <= this.bottom) {
               int var12 = (this.width - this.getListWidth()) / 2;
               int var13 = (this.width + this.getListWidth()) / 2;
               int var14 = this.mouseY - this.top - this.headerPadding + (int)this.amountScrolled - 4;
               int var5 = var14 / this.slotHeight;
               if (var5 < this.getSize() && this.mouseX >= var12 && this.mouseX <= var13 && var5 >= 0 && var14 >= 0) {
                  boolean var6 = var5 == this.selectedElement && net.minecraft.client.d.BV() - this.lastClicked < 250L;
                  this.elementClicked(var5, var6, this.mouseX, this.mouseY);
                  this.selectedElement = var5;
                  this.lastClicked = net.minecraft.client.d.BV();
               } else if (this.mouseX >= var12 && this.mouseX <= var13 && var14 < 0) {
                  this.func_148132_a(this.mouseX - var12, this.mouseY - this.top + (int)this.amountScrolled - 4);
                  var10 = false;
               }

               int var15 = this.getScrollBarX();
               int var7 = var15 + 6;
               if (this.mouseX >= var15 && this.mouseX <= var7) {
                  this.scrollMultiplier = -1.0F;
                  int var8 = this.func_148135_f();
                  if (var8 < 1) {
                     var8 = 1;
                  }

                  int var9 = (int)((float)((this.bottom - this.top) * (this.bottom - this.top)) / (float)this.getContentHeight());
                  var9 = net.minecraft.util.bt.F(var9, 32, this.bottom - this.top - 8);
                  this.scrollMultiplier = this.scrollMultiplier / ((float)(this.bottom - this.top - var9) / (float)var8);
               } else {
                  this.scrollMultiplier = 1.0F;
               }

               if (var10) {
                  this.initialClickY = this.mouseY;
               } else {
                  this.initialClickY = -2;
               }
            } else {
               this.initialClickY = -2;
            }
         } else if (this.initialClickY >= 0) {
            this.amountScrolled = this.amountScrolled - (float)(this.mouseY - this.initialClickY) * this.scrollMultiplier;
            this.initialClickY = this.mouseY;
         }

         int var11 = Mouse.getEventDWheel();
         if (var11 != 0) {
            if (var11 > 0) {
               var11 = -1;
            } else if (var11 < 0) {
               var11 = 1;
            }

            this.amountScrolled = this.amountScrolled + (float)(var11 * this.slotHeight / 2);
         }
      }
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public boolean getEnabled() {
      return this.enabled;
   }

   public int getListWidth() {
      return 220;
   }

   protected void drawSelectionBox(int var1, int var2, int var3, int var4) {
      int var5 = this.getSize();
      Tessellator var6 = Tessellator.LU();
      WorldRenderer var7 = var6.LV();

      for (int var8 = 0; var8 < var5; var8++) {
         int var9 = var2 + var8 * this.slotHeight + this.headerPadding;
         int var10 = this.slotHeight - 4;
         if (var9 > this.bottom || var9 + var10 < this.top) {
            this.func_178040_a(var8, var1, var9);
         }

         if (this.showSelectionBox && this.isSelected(var8)) {
            int var11 = this.left + (this.width / 2 - this.getListWidth() / 2);
            int var12 = this.left + this.width / 2 + this.getListWidth() / 2;
            GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.KA();
            var7.a(7, DefaultVertexFormats.cfg);
            var7.H((double)var11, (double)(var9 + var10 + 2), 0.0).s(0.0, 1.0).s(128, 128, 128, 255).Mj();
            var7.H((double)var12, (double)(var9 + var10 + 2), 0.0).s(1.0, 1.0).s(128, 128, 128, 255).Mj();
            var7.H((double)var12, (double)(var9 - 2), 0.0).s(1.0, 0.0).s(128, 128, 128, 255).Mj();
            var7.H((double)var11, (double)(var9 - 2), 0.0).s(0.0, 0.0).s(128, 128, 128, 255).Mj();
            var7.H((double)(var11 + 1), (double)(var9 + var10 + 1), 0.0).s(0.0, 1.0).s(0, 0, 0, 255).Mj();
            var7.H((double)(var12 - 1), (double)(var9 + var10 + 1), 0.0).s(1.0, 1.0).s(0, 0, 0, 255).Mj();
            var7.H((double)(var12 - 1), (double)(var9 - 1), 0.0).s(1.0, 0.0).s(0, 0, 0, 255).Mj();
            var7.H((double)(var11 + 1), (double)(var9 - 1), 0.0).s(0.0, 0.0).s(0, 0, 0, 255).Mj();
            var6.qu();
            GlStateManager.Kz();
         }

         if (!(this instanceof bn) || var9 >= this.top - this.slotHeight && var9 <= this.bottom) {
            this.drawSlot(var8, var1, var9, var10, var3, var4);
         }
      }
   }

   protected int getScrollBarX() {
      return this.width / 2 + 124;
   }

   protected void overlayBackground(int var1, int var2, int var3, int var4) {
      Tessellator var5 = Tessellator.LU();
      WorldRenderer var6 = var5.LV();
      this.mc.Cc().a(Gui.optionsBackground);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      float var7 = 32.0F;
      var6.a(7, DefaultVertexFormats.cfg);
      var6.H((double)this.left, (double)var2, 0.0).s(0.0, (double)((float)var2 / 32.0F)).s(64, 64, 64, var4).Mj();
      var6.H((double)(this.left + this.width), (double)var2, 0.0)
         .s((double)((float)this.width / 32.0F), (double)((float)var2 / 32.0F))
         .s(64, 64, 64, var4)
         .Mj();
      var6.H((double)(this.left + this.width), (double)var1, 0.0)
         .s((double)((float)this.width / 32.0F), (double)((float)var1 / 32.0F))
         .s(64, 64, 64, var3)
         .Mj();
      var6.H((double)this.left, (double)var1, 0.0).s(0.0, (double)((float)var1 / 32.0F)).s(64, 64, 64, var3).Mj();
      var5.qu();
   }

   public void setSlotXBoundsFromLeft(int var1) {
      this.left = var1;
      this.right = var1 + this.width;
   }

   public int getSlotHeight() {
      return this.slotHeight;
   }

   protected void drawContainerBackground(Tessellator var1) {
      WorldRenderer var2 = var1.LV();
      this.mc.Cc().a(Gui.optionsBackground);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      float var3 = 32.0F;
      var2.a(7, DefaultVertexFormats.cfg);
      var2.H((double)this.left, (double)this.bottom, 0.0)
         .s((double)((float)this.left / 32.0F), (double)((float)(this.bottom + (int)this.amountScrolled) / 32.0F))
         .s(32, 32, 32, 255)
         .Mj();
      var2.H((double)this.right, (double)this.bottom, 0.0)
         .s((double)((float)this.right / 32.0F), (double)((float)(this.bottom + (int)this.amountScrolled) / 32.0F))
         .s(32, 32, 32, 255)
         .Mj();
      var2.H((double)this.right, (double)this.top, 0.0)
         .s((double)((float)this.right / 32.0F), (double)((float)(this.top + (int)this.amountScrolled) / 32.0F))
         .s(32, 32, 32, 255)
         .Mj();
      var2.H((double)this.left, (double)this.top, 0.0)
         .s((double)((float)this.left / 32.0F), (double)((float)(this.top + (int)this.amountScrolled) / 32.0F))
         .s(32, 32, 32, 255)
         .Mj();
      var1.qu();
   }
}
