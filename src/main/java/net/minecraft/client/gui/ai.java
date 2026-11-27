package net.minecraft.client.gui;

public abstract class ai extends cl {
   public ai(net.minecraft.client.d var1, int var2, int var3, int var4, int var5, int var6) {
      super(var1, var2, var3, var4, var5, var6);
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
      this.bB(var1).a(var1, var2, var3, this.getListWidth(), var4, var5, var6, this.getSlotIndexFromScreenCoords(var5, var6) == var1);
   }

   @Override
   protected void func_178040_a(int var1, int var2, int var3) {
      this.bB(var1).o(var1, var2, var3);
   }

   public boolean mouseClicked(int var1, int var2, int var3) {
      if (this.isMouseYWithinSlotBounds(var2)) {
         int var4 = this.getSlotIndexFromScreenCoords(var1, var2);
         if (var4 >= 0) {
            int var5 = this.left + this.width / 2 - this.getListWidth() / 2 + 2;
            int var6 = this.top + 4 - this.getAmountScrolled() + var4 * this.slotHeight + this.headerPadding;
            int var7 = var1 - var5;
            int var8 = var2 - var6;
            if (this.bB(var4).a(var4, var1, var2, var3, var7, var8)) {
               this.setEnabled(false);
               return true;
            }
         }
      }

      return false;
   }

   public boolean p(int var1, int var2, int var3) {
      for (int var4 = 0; var4 < this.getSize(); var4++) {
         int var5 = this.left + this.width / 2 - this.getListWidth() / 2 + 2;
         int var6 = this.top + 4 - this.getAmountScrolled() + var4 * this.slotHeight + this.headerPadding;
         int var7 = var1 - var5;
         int var8 = var2 - var6;
         this.bB(var4).b(var4, var1, var2, var3, var7, var8);
      }

      this.setEnabled(true);
      return false;
   }

   public abstract aj bB(int var1);
}
