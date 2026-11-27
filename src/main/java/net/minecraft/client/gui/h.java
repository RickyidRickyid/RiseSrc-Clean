package net.minecraft.client.gui;

import hackclient.rise.RiseFontRenderer;
import io.netty.buffer.Unpooled;
import net.minecraft.client.resources.I18n;
import org.lwjgl.input.Keyboard;

public class h extends bp {
   private cq boz;
   private cq boA;
   private final net.minecraft.command.server.e boB;
   private GuiButton boC;
   private GuiButton boD;
   private GuiButton boE;
   private boolean boF;

   public h(net.minecraft.command.server.e var1) {
      this.boB = var1;
   }

   @Override
   public void updateScreen() {
      this.boz.GN();
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      this.buttonList.add(this.boC = new GuiButton(0, this.width / 2 - 4 - 150, this.height / 4 + 120 + 12, 150, 20, I18n.b("gui.done")));
      this.buttonList.add(this.boD = new GuiButton(1, this.width / 2 + 4, this.height / 4 + 120 + 12, 150, 20, I18n.b("gui.cancel")));
      this.buttonList.add(this.boE = new GuiButton(4, this.width / 2 + 150 - 20, 150, 20, 20, "O"));
      this.boz = new cq(2, this.fontRendererObj, this.width / 2 - 150, 50, 300, 20);
      this.boz.bV(32767);
      this.boz.ah(true);
      this.boz.bX(this.boB.Tk());
      this.boA = new cq(3, this.fontRendererObj, this.width / 2 - 150, 150, 276, 20);
      this.boA.bV(32767);
      this.boA.setEnabled(false);
      this.boA.bX("-");
      this.boF = this.boB.Tn();
      this.EK();
      this.boC.enabled = this.boz.getText().trim().length() > 0;
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id == 1) {
            this.boB.aB(this.boF);
            aHu.a(null);
         } else if (var1.id == 0) {
            net.minecraft.network.ak var2 = new net.minecraft.network.ak(Unpooled.buffer());
            var2.writeByte(this.boB.Tm());
            this.boB.b(var2);
            var2.eV(this.boz.getText());
            var2.writeBoolean(this.boB.Tn());
            aHu.BG().u(new net.minecraft.network.play.client.ab("MC|AdvCdm", var2));
            if (!this.boB.Tn()) {
               this.boB.h(null);
            }

            aHu.a(null);
         } else if (var1.id == 4) {
            this.boB.aB(!this.boB.Tn());
            this.EK();
         }
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      this.boz.f(var1, var2);
      this.boA.f(var1, var2);
      this.boC.enabled = this.boz.getText().trim().length() > 0;
      if (var2 == 28 || var2 == 156) {
         this.actionPerformed(this.boC);
      } else if (var2 == 1) {
         this.actionPerformed(this.boD);
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
      this.boz.mouseClicked(var1, var2, var3);
      this.boA.mouseClicked(var1, var2, var3);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, I18n.b("advMode.setCommand"), this.width / 2, 20, 16777215);
      this.drawString(this.fontRendererObj, I18n.b("advMode.command"), this.width / 2 - 150, 37, 10526880);
      this.boz.GR();
      int var4 = 75;
      int var5 = 0;
      this.drawString(this.fontRendererObj, I18n.b("advMode.nearestPlayer"), this.width / 2 - 150, var4 + var5++ * RiseFontRenderer.aLi, 10526880);
      this.drawString(this.fontRendererObj, I18n.b("advMode.randomPlayer"), this.width / 2 - 150, var4 + var5++ * RiseFontRenderer.aLi, 10526880);
      this.drawString(this.fontRendererObj, I18n.b("advMode.allPlayers"), this.width / 2 - 150, var4 + var5++ * RiseFontRenderer.aLi, 10526880);
      this.drawString(this.fontRendererObj, I18n.b("advMode.allEntities"), this.width / 2 - 150, var4 + var5++ * RiseFontRenderer.aLi, 10526880);
      this.drawString(this.fontRendererObj, "", this.width / 2 - 150, var4 + var5++ * RiseFontRenderer.aLi, 10526880);
      if (this.boA.getText().length() > 0) {
         var4 = var4 + var5 * RiseFontRenderer.aLi + 16;
         this.drawString(this.fontRendererObj, I18n.b("advMode.previousOutput"), this.width / 2 - 150, var4, 10526880);
         this.boA.GR();
      }

      super.drawScreen(var1, var2, var3);
   }

   private void EK() {
      if (this.boB.Tn()) {
         this.boE.displayString = "O";
         if (this.boB.Tj() != null) {
            this.boA.bX(this.boB.Tj().asc());
         }
      } else {
         this.boE.displayString = "X";
         this.boA.bX("-");
      }
   }
}
