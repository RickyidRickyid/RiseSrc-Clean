package net.minecraft.client.gui;

import net.minecraft.client.resources.I18n;
import net.minecraft.world.storage.c;
import org.lwjgl.input.Keyboard;

public class bk extends bp {
   private final bp but;
   private cq buu;
   private final String buv;

   public bk(bp var1, String var2) {
      this.but = var1;
      this.buv = var2;
   }

   @Override
   public void updateScreen() {
      this.buu.GN();
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 96 + 12, I18n.b("selectWorld.renameButton")));
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 120 + 12, I18n.b("gui.cancel")));
      c var1 = aHu.Bn();
      net.minecraft.world.storage.o var2 = var1.gM(this.buv);
      String var3 = var2.alZ();
      this.buu = new cq(2, this.fontRendererObj, this.width / 2 - 100, 60, 200, 20);
      this.buu.ah(true);
      this.buu.bX(var3);
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id == 1) {
            aHu.a(this.but);
         } else if (var1.id == 0) {
            c var2 = aHu.Bn();
            var2.Z(this.buv, this.buu.getText().trim());
            aHu.a(this.but);
         }
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      this.buu.f(var1, var2);
      this.buttonList.get(0).enabled = this.buu.getText().trim().length() > 0;
      if (var2 == 28 || var2 == 156) {
         this.actionPerformed(this.buttonList.get(0));
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
      this.buu.mouseClicked(var1, var2, var3);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, I18n.b("selectWorld.renameTitle"), this.width / 2, 20, 16777215);
      this.drawString(this.fontRendererObj, I18n.b("selectWorld.enterName"), this.width / 2 - 100, 47, 10526880);
      this.buu.GR();
      super.drawScreen(var1, var2, var3);
   }
}
