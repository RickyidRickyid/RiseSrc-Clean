package net.minecraft.client.gui;

import hackclient.rise.aeb;
import net.minecraft.client.resources.I18n;

public class r extends bp {
   private final net.minecraft.client.network.h bqf;
   private int bqg;
   private final net.optifine.ah bqh = net.optifine.ai.aBC();

   public r(net.minecraft.client.network.h var1) {
      this.bqf = var1;
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (var2 == 1) {
         aHu.Cz();
         aHu.a(new aq(new aeb()));
      }

      if (var2 == 28) {
         aHu.a((bp)null);
         if (aHu.bkp == null) {
            aHu.Bw();
         }
      }
   }

   @Override
   public void initGui() {
      this.buttonList.clear();
   }

   @Override
   public void updateScreen() {
      this.bqg++;
      if (this.bqg % 20 == 0) {
         this.bqf.u(new net.minecraft.network.play.client.a());
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      if (this.bqh != null) {
         this.bqh.bG(this.width, this.height);
      } else {
         this.drawBackground(0);
      }

      this.drawCenteredString(this.fontRendererObj, I18n.b("multiplayer.downloadingTerrain"), this.width / 2, this.height / 2 - 50, 16777215);
      this.drawCenteredString(this.fontRendererObj, "Press ESC to leave this menu", this.width / 2, this.height / 2 - 25, 16777215);
      this.drawCenteredString(
         this.fontRendererObj,
         "or press RETURN to force yourself into the server (features by " + hackclient.rise.a.b + ")",
         this.width / 2,
         this.height / 2 - 12,
         16777215
      );
      super.drawScreen(var1, var2, var3);
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }
}
