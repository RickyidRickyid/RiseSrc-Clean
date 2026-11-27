package net.minecraft.client.gui;

import net.minecraft.client.resources.I18n;

public class t extends bp {
   private final String bqx;
   private final String bqy;
   private static final net.minecraft.client.d bqz = net.minecraft.client.d.BL();

   public t(String var1, String var2) {
      this.bqx = var1;
      this.bqy = var2;
   }

   @Override
   public void initGui() {
      super.initGui();
      this.buttonList.add(new GuiButton(0, this.width / 2 - 100, 140, I18n.b("gui.cancel")));
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawGradientRect(0, 0, this.width, this.height, -12574688, -11530224);
      this.drawCenteredString(this.fontRendererObj, this.bqx, this.width / 2, 90, 16777215);
      this.drawCenteredString(this.fontRendererObj, this.bqy, this.width / 2, 110, 16777215);
      super.drawScreen(var1, var2, var3);
   }

   @Override
   protected void keyTyped(char var1, int var2) {
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      bqz.a(null);
   }
}
