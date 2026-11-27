package net.minecraft.realms;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.ResourceLocation;

public class f {
   protected static final ResourceLocation WIDGETS_LOCATION = new ResourceLocation("textures/gui/widgets.png");
   private final net.minecraft.client.gui.e proxy;

   public f(int var1, int var2, int var3, String var4) {
      this.proxy = new net.minecraft.client.gui.e(this, var1, var2, var3, var4);
   }

   public f(int var1, int var2, int var3, int var4, int var5, String var6) {
      this.proxy = new net.minecraft.client.gui.e(this, var1, var2, var3, var6, var4, var5);
   }

   public GuiButton getProxy() {
      return this.proxy;
   }

   public int id() {
      return this.proxy.getId();
   }

   public boolean active() {
      return this.proxy.getEnabled();
   }

   public void active(boolean var1) {
      this.proxy.setEnabled(var1);
   }

   public void msg(String var1) {
      this.proxy.bX(var1);
   }

   public int getWidth() {
      return this.proxy.getButtonWidth();
   }

   public int getHeight() {
      return this.proxy.EF();
   }

   public int y() {
      return this.proxy.ED();
   }

   public void render(int var1, int var2) {
      this.proxy.drawButton(net.minecraft.client.d.BL(), var1, var2);
   }

   public void clicked(int var1, int var2) {
   }

   public void released(int var1, int var2) {
   }

   public void blit(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.proxy.drawTexturedModalRect((float)var1, var2, var3, var4, var5, var6);
   }

   public void renderBg(int var1, int var2) {
   }

   public int getYImage(boolean var1) {
      return this.proxy.X(var1);
   }
}
