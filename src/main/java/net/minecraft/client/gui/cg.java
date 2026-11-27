package net.minecraft.client.gui;

import net.minecraft.client.resources.I18n;

public class cg extends bp {
   private final bp bwi;
   private GuiButton bwj;
   private GuiButton bwk;
   private String bwl = "survival";
   private boolean bwm;

   public cg(bp var1) {
      this.bwi = var1;
   }

   @Override
   public void initGui() {
      this.buttonList.clear();
      this.buttonList.add(new GuiButton(101, this.width / 2 - 155, this.height - 28, 150, 20, I18n.b("lanServer.start")));
      this.buttonList.add(new GuiButton(102, this.width / 2 + 5, this.height - 28, 150, 20, I18n.b("gui.cancel")));
      this.buttonList.add(this.bwk = new GuiButton(104, this.width / 2 - 155, 100, 150, 20, I18n.b("selectWorld.gameMode")));
      this.buttonList.add(this.bwj = new GuiButton(103, this.width / 2 + 5, 100, 150, 20, I18n.b("selectWorld.allowCommands")));
      this.GC();
   }

   private void GC() {
      this.bwk.displayString = I18n.b("selectWorld.gameMode") + " " + I18n.b("selectWorld.gameMode." + this.bwl);
      this.bwj.displayString = I18n.b("selectWorld.allowCommands") + " ";
      if (this.bwm) {
         this.bwj.displayString = this.bwj.displayString + I18n.b("options.on");
      } else {
         this.bwj.displayString = this.bwj.displayString + I18n.b("options.off");
      }
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.id == 102) {
         aHu.a(this.bwi);
      } else if (var1.id == 104) {
         if (this.bwl.equals("spectator")) {
            this.bwl = "creative";
         } else if (this.bwl.equals("creative")) {
            this.bwl = "adventure";
         } else if (this.bwl.equals("adventure")) {
            this.bwl = "survival";
         } else {
            this.bwl = "spectator";
         }

         this.GC();
      } else if (var1.id == 103) {
         this.bwm = !this.bwm;
         this.GC();
      } else if (var1.id == 101) {
         aHu.a(null);
         String var2 = aHu.BS().a(net.minecraft.world.ao.gE(this.bwl), this.bwm);
         Object var3;
         if (var2 != null) {
            var3 = new net.minecraft.util.t("commands.publish.started", var2);
         } else {
            var3 = new net.minecraft.util.s("commands.publish.failed");
         }

         aHu.bky.Fk().c((net.minecraft.util.ba)var3);
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, I18n.b("lanServer.title"), this.width / 2, 50, 16777215);
      this.drawCenteredString(this.fontRendererObj, I18n.b("lanServer.otherPlayers"), this.width / 2, 82, 16777215);
      super.drawScreen(var1, var2, var3);
   }
}
