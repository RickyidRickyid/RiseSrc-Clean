package net.minecraft.client.gui;

import org.lwjgl.input.Mouse;

public class g extends cl {
   private final net.minecraft.realms.g boy;

   public g(net.minecraft.realms.g var1, int var2, int var3, int var4, int var5, int var6) {
      super(net.minecraft.client.d.BL(), var2, var3, var4, var5, var6);
      this.boy = var1;
   }

   @Override
   protected int getSize() {
      return this.boy.getItemCount();
   }

   @Override
   protected void elementClicked(int var1, boolean var2, int var3, int var4) {
      this.boy.selectItem(var1, var2, var3, var4);
   }

   @Override
   protected boolean isSelected(int var1) {
      return this.boy.isSelectedItem(var1);
   }

   @Override
   protected void drawBackground() {
      this.boy.renderBackground();
   }

   @Override
   protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.boy.renderItem(var1, var2, var3, var4, var5, var6);
   }

   public int EH() {
      return super.width;
   }

   public int EI() {
      return super.mouseY;
   }

   public int EJ() {
      return super.mouseX;
   }

   @Override
   protected int getContentHeight() {
      return this.boy.getMaxPosition();
   }

   @Override
   protected int getScrollBarX() {
      return this.boy.getScrollbarPosition();
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
      if (this.scrollMultiplier > 0.0F && Mouse.getEventButtonState()) {
         this.boy.customMouseEvent(this.top, this.bottom, this.headerPadding, this.amountScrolled, this.slotHeight);
      }
   }

   public void a(int var1, int var2, int var3, net.minecraft.realms.y var4) {
      this.boy.renderSelected(var1, var2, var3, var4);
   }

   @Override
   protected void drawSelectionBox(int var1, int var2, int var3, int var4) {
      int var5 = this.getSize();

      for (int var6 = 0; var6 < var5; var6++) {
         int var7 = var2 + var6 * this.slotHeight + this.headerPadding;
         int var8 = this.slotHeight - 4;
         if (var7 > this.bottom || var7 + var8 < this.top) {
            this.func_178040_a(var6, var1, var7);
         }

         if (this.showSelectionBox && this.isSelected(var6)) {
            this.a(this.width, var7, var8, net.minecraft.realms.y.dmD);
         }

         this.drawSlot(var6, var1, var7, var8, var3, var4);
      }
   }
}
