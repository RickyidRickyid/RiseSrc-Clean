package net.minecraft.client.gui;

import com.google.common.base.Predicate;
import net.minecraft.client.resources.I18n;
import org.lwjgl.input.Keyboard;

public class bq extends bp {
   private final bp buC;
   private final net.minecraft.client.multiplayer.f buD;
   private cq buE;
   private cq buF;
   private GuiButton buG;
   private final Predicate<String> buH = new br(this);

   public bq(bp var1, net.minecraft.client.multiplayer.f var2) {
      this.buC = var1;
      this.buD = var2;
   }

   @Override
   public void updateScreen() {
      this.buF.GN();
      this.buE.GN();
   }

   @Override
   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 96 + 18, I18n.b("addServer.add")));
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 120 + 18, I18n.b("gui.cancel")));
      this.buttonList
         .add(
            this.buG = new GuiButton(
               2, this.width / 2 - 100, this.height / 4 + 72, I18n.b("addServer.resourcePack") + ": " + this.buD.Iq().It().getFormattedText()
            )
         );
      this.buF = new cq(0, this.fontRendererObj, this.width / 2 - 100, 66, 200, 20);
      this.buF.ah(true);
      this.buF.bX(this.buD.fc);
      this.buE = new cq(1, this.fontRendererObj, this.width / 2 - 100, 106, 200, 20);
      this.buE.bV(128);
      this.buE.bX(this.buD.bHf);
      this.buE.b(this.buH);
      this.buttonList.get(0).enabled = this.buE.getText().length() > 0 && this.buE.getText().split(":").length > 0 && this.buF.getText().length() > 0;
   }

   @Override
   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id == 2) {
            this.buD.a(net.minecraft.client.multiplayer.g.values()[(this.buD.Iq().ordinal() + 1) % net.minecraft.client.multiplayer.g.values().length]);
            this.buG.displayString = I18n.b("addServer.resourcePack") + ": " + this.buD.Iq().It().getFormattedText();
         } else if (var1.id == 1) {
            this.buC.confirmClicked(false, 0);
         } else if (var1.id == 0) {
            this.buD.fc = this.buF.getText();
            this.buD.bHf = this.buE.getText();
            this.buC.confirmClicked(true, 0);
         }
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      this.buF.f(var1, var2);
      this.buE.f(var1, var2);
      if (var2 == 15) {
         this.buF.ah(!this.buF.GV());
         this.buE.ah(!this.buE.GV());
      }

      if (var2 == 28 || var2 == 156) {
         this.actionPerformed(this.buttonList.get(0));
      }

      this.buttonList.get(0).enabled = this.buE.getText().length() > 0 && this.buE.getText().split(":").length > 0 && this.buF.getText().length() > 0;
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
      this.buE.mouseClicked(var1, var2, var3);
      this.buF.mouseClicked(var1, var2, var3);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, I18n.b("addServer.title"), this.width / 2, 17, 16777215);
      this.drawString(this.fontRendererObj, I18n.b("addServer.enterName"), this.width / 2 - 100, 53, 10526880);
      this.drawString(this.fontRendererObj, I18n.b("addServer.enterIp"), this.width / 2 - 100, 94, 10526880);
      this.buF.GR();
      this.buE.GR();
      super.drawScreen(var1, var2, var3);
   }
}
