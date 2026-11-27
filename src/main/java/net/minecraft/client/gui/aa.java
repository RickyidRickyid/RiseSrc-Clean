package net.minecraft.client.gui;

import hackclient.rise.aeb;
import net.minecraft.client.gui.achievement.b;
import net.minecraft.client.gui.achievement.c;
import net.minecraft.client.resources.I18n;

public class aa extends bp {
   private int brt;
   private int bru;

   @Override
   public void initGui() {
      this.brt = 0;
      this.buttonList.clear();
      byte var1 = -16;
      byte var2 = 3;
      if (!aHu.BR()) {
         this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 120 + -16, 100 - var2, 20, "Disconnect"));
         this.buttonList.add(new GuiButton(8, this.width / 2 + var2, this.height / 4 + 120 + -16, 100 - var2, 20, "Reconnect"));
         this.buttonList.get(0).displayString = I18n.b("menu.disconnect");
      } else {
         this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 120 + -16, I18n.b("menu.returnToMenu")));
      }

      this.buttonList.add(new GuiButton(4, this.width / 2 - 100, this.height / 4 + 24 + -16, I18n.b("menu.returnToGame")));
      this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 96 + -16, 98, 20, I18n.b("menu.options")));
      GuiButton var3;
      this.buttonList.add(var3 = new GuiButton(7, this.width / 2 + 2, this.height / 4 + 96 + -16, 98, 20, I18n.b("menu.shareToLan")));
      this.buttonList.add(new GuiButton(5, this.width / 2 - 100, this.height / 4 + 48 + -16, 98, 20, I18n.b("gui.achievements")));
      this.buttonList.add(new GuiButton(6, this.width / 2 + 2, this.height / 4 + 48 + -16, 98, 20, I18n.b("gui.stats")));
      var3.enabled = aHu.isSingleplayer() && !aHu.BS().amN();
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      switch (var1.id) {
         case 0:
            aHu.a(new au(this, aHu.aLB));
            break;
         case 1:
            var1.enabled = false;
            aHu.Cz();
         case 2:
         case 3:
         default:
            break;
         case 4:
            aHu.a(null);
            aHu.Bw();
            break;
         case 5:
            aHu.a(new b(this, aHu.bki.Ej()));
            break;
         case 6:
            aHu.a(new c(this, aHu.bki.Ej()));
            break;
         case 7:
            aHu.a(new cg(this));
         case 8:
            aHu.Cz();
            aHu.a(new net.minecraft.client.multiplayer.b(new aq(new aeb()), aHu, new net.minecraft.client.multiplayer.f("", hackclient.rise.bi.dx, false)));
      }
   }

   @Override
   public void updateScreen() {
      super.updateScreen();
      this.bru++;
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, I18n.b("menu.game"), this.width / 2, 40, 16777215);
      super.drawScreen(var1, var2, var3);
   }
}
