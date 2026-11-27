package net.minecraft.client.gui;

import hackclient.rise.aeb;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;

public class x extends bp implements cv {
   private int bqO;

   @Override
   public void initGui() {
      this.buttonList.clear();
      if (aHu.bkd.awt().aAh()) {
         if (aHu.BR()) {
            this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 96, I18n.b("deathScreen.deleteWorld")));
         } else {
            this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 96, I18n.b("deathScreen.leaveServer")));
         }
      } else {
         this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 72, I18n.b("deathScreen.respawn")));
         this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 96, I18n.b("deathScreen.titleScreen")));
         if (aHu.BX() == null) {
            this.buttonList.get(1).enabled = false;
         }
      }

      for (GuiButton var2 : this.buttonList) {
         var2.enabled = false;
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      switch (var1.id) {
         case 0:
            aHu.bki.Eb();
            aHu.a(null);
            break;
         case 1:
            if (aHu.bkd.awt().aAh()) {
               aHu.a(new aeb());
            } else {
               cu var2 = new cu(this, I18n.b("deathScreen.quit.confirm"), "", I18n.b("deathScreen.titleScreen"), I18n.b("deathScreen.respawn"), 0);
               aHu.a(var2);
               var2.bZ(20);
            }
      }
   }

   @Override
   public void confirmClicked(boolean var1, int var2) {
      if (var1) {
         aHu.bkd.IB();
         aHu.a(null);
         aHu.a(new aeb());
      } else {
         aHu.bki.Eb();
         aHu.a(null);
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawGradientRect(0, 0, this.width, this.height, 1615855616, -1602211792);
      GlStateManager.KH();
      GlStateManager.i(2.0F, 2.0F, 2.0F);
      boolean var4 = aHu.bkd.awt().aAh();
      String var5 = var4 ? I18n.b("deathScreen.title.hardcore") : I18n.b("deathScreen.title");
      this.drawCenteredString(this.fontRendererObj, var5, this.width / 2 / 2, 30, 16777215);
      GlStateManager.KI();
      if (var4) {
         this.drawCenteredString(this.fontRendererObj, I18n.b("deathScreen.hardcoreInfo"), this.width / 2, 144, 16777215);
      }

      this.drawCenteredString(
         this.fontRendererObj, I18n.b("deathScreen.score") + ": " + net.minecraft.util.an.dzp + aHu.bki.acy(), this.width / 2, 100, 16777215
      );
      super.drawScreen(var1, var2, var3);
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   @Override
   public void updateScreen() {
      super.updateScreen();
      this.bqO++;
      if (this.bqO == 20) {
         for (GuiButton var2 : this.buttonList) {
            var2.enabled = true;
         }
      }
   }
}
