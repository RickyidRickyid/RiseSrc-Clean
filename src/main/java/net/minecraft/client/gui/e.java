package net.minecraft.client.gui;

public class e extends GuiButton {
   private final net.minecraft.realms.f boo;

   public e(net.minecraft.realms.f var1, int var2, int var3, int var4, String var5) {
      super(var2, var3, var4, var5);
      this.boo = var1;
   }

   public e(net.minecraft.realms.f var1, int var2, int var3, int var4, String var5, int var6, int var7) {
      super(var2, var3, var4, var6, var7, var5);
      this.boo = var1;
   }

   public int getId() {
      return super.id;
   }

   public boolean getEnabled() {
      return super.enabled;
   }

   public void setEnabled(boolean var1) {
      super.enabled = var1;
   }

   public void bX(String var1) {
      super.displayString = var1;
   }

   @Override
   public int getButtonWidth() {
      return super.getButtonWidth();
   }

   public int ED() {
      return super.yPosition;
   }

   @Override
   public boolean mousePressed(net.minecraft.client.d var1, int var2, int var3) {
      if (super.mousePressed(var1, var2, var3)) {
         this.boo.clicked(var2, var3);
      }

      return super.mousePressed(var1, var2, var3);
   }

   @Override
   public void mouseReleased(int var1, int var2) {
      this.boo.released(var1, var2);
   }

   @Override
   public void mouseDragged(net.minecraft.client.d var1, int var2, int var3) {
      this.boo.renderBg(var2, var3);
   }

   public net.minecraft.realms.f EE() {
      return this.boo;
   }

   @Override
   public int getHoverState(boolean var1) {
      return this.boo.getYImage(var1);
   }

   public int X(boolean var1) {
      return super.getHoverState(var1);
   }

   public int EF() {
      return this.height;
   }
}
