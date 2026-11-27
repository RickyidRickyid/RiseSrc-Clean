package net.minecraft.client.gui;

import hackclient.rise.RiseFontRenderer;

class co extends cl {
   public co(cn var1) {
      super(cn.aHu, var1.width, var1.height, 80, var1.height - 40, RiseFontRenderer.aLi + 1);
      this.bwE = var1;
   }

   @Override
   protected int getSize() {
      return this.bwE.bwy.size();
   }

   @Override
   protected void elementClicked(int var1, boolean var2, int var3, int var4) {
   }

   @Override
   protected boolean isSelected(int var1) {
      return false;
   }

   @Override
   protected void drawBackground() {
   }

   @Override
   protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.bwE.fontRendererObj.a(this.bwE.bwy.get(var1), 10.0, (double)var3, 16777215);
      this.bwE.fontRendererObj.a(this.bwE.bwz.get(var1), 230.0, (double)var3, 16777215);
   }

   @Override
   protected int getScrollBarX() {
      return this.width - 10;
   }
}
