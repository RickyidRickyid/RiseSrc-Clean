package net.minecraft.client.gui;

import net.minecraft.client.resources.I18n;
import org.lwjgl.input.Keyboard;

public class cc extends bp {
   private final bp bvL;
   private final net.minecraft.client.multiplayer.f bvM;
   private cq bvN;

   public cc(bp var1, net.minecraft.client.multiplayer.f var2) {
      this.bvL = var1;
      this.bvM = var2;
   }

   @Override
   public void updateScreen() {
      this.bvN.GN();
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 96 + 12, I18n.b("selectServer.select")));
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 120 + 12, I18n.b("gui.cancel")));
      this.bvN = new cq(2, this.fontRendererObj, this.width / 2 - 100, 116, 200, 20);
      this.bvN.bV(128);
      this.bvN.ah(true);
      this.bvN.bX(aHu.aLB.clq);
      this.buttonList.get(0).enabled = this.bvN.getText().length() > 0 && this.bvN.getText().split(":").length > 0;
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
      aHu.aLB.clq = this.bvN.getText();
      aHu.aLB.Rw();
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id == 1) {
            this.bvL.confirmClicked(false, 0);
         } else if (var1.id == 0) {
            this.bvM.bHf = this.bvN.getText();
            this.bvL.confirmClicked(true, 0);
         }
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (this.bvN.f(var1, var2)) {
         this.buttonList.get(0).enabled = this.bvN.getText().length() > 0 && this.bvN.getText().split(":").length > 0;
      } else if (var2 == 28 || var2 == 156) {
         this.actionPerformed(this.buttonList.get(0));
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
      this.bvN.mouseClicked(var1, var2, var3);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, I18n.b("selectServer.direct"), this.width / 2, 20, 16777215);
      this.drawString(this.fontRendererObj, I18n.b("addServer.enterIp"), this.width / 2 - 100, 100, 10526880);
      this.bvN.GR();
      super.drawScreen(var1, var2, var3);
   }
}
