package net.minecraft.client.gui;

public class cm extends cl {
   private final net.minecraft.realms.o bwv;

   public cm(net.minecraft.realms.o var1, int var2, int var3, int var4, int var5, int var6) {
      super(net.minecraft.client.d.BL(), var2, var3, var4, var5, var6);
      this.bwv = var1;
   }

   @Override
   protected int getSize() {
      return this.bwv.getItemCount();
   }

   @Override
   protected void elementClicked(int var1, boolean var2, int var3, int var4) {
      this.bwv.selectItem(var1, var2, var3, var4);
   }

   @Override
   protected boolean isSelected(int var1) {
      return this.bwv.isSelectedItem(var1);
   }

   @Override
   protected void drawBackground() {
      this.bwv.renderBackground();
   }

   @Override
   protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.bwv.renderItem(var1, var2, var3, var4, var5, var6);
   }

   public int GH() {
      return super.width;
   }

   public int GI() {
      return super.mouseY;
   }

   public int GJ() {
      return super.mouseX;
   }

   @Override
   protected int getContentHeight() {
      return this.bwv.getMaxPosition();
   }

   @Override
   protected int getScrollBarX() {
      return this.bwv.getScrollbarPosition();
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
   }
}
