package net.minecraft.client.gui.achievement;

import net.minecraft.client.gui.cl;
import net.minecraft.stats.n;

class g extends cl {
   public g(c var1, net.minecraft.client.d var2) {
      super(var2, var1.width, var1.height, 32, var1.height - 64, 10);
      this.bzb = var1;
      this.setShowSelectionBox(false);
   }

   @Override
   protected int getSize() {
      return n.dsT.size();
   }

   @Override
   protected void elementClicked(int var1, boolean var2, int var3, int var4) {
   }

   @Override
   protected boolean isSelected(int var1) {
      return false;
   }

   @Override
   protected int getContentHeight() {
      return this.getSize() * 10;
   }

   @Override
   protected void drawBackground() {
      this.bzb.drawDefaultBackground();
   }

   @Override
   protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
      net.minecraft.stats.f var7 = n.dsT.get(var1);
      this.bzb.drawString(c.i(this.bzb), var7.aqb().asc(), var2 + 2, var3 + 1, var1 % 2 == 0 ? 16777215 : 9474192);
      String var8 = var7.hj(this.bzb.byO.c(var7));
      this.bzb.drawString(c.j(this.bzb), var8, var2 + 2 + 213 - c.k(this.bzb).bQ(var8), var3 + 1, var1 % 2 == 0 ? 16777215 : 9474192);
   }
}
