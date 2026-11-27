package net.minecraft.client.gui;

import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.c;

public class au extends bp implements cv {
   private static final c[] btE = new c[]{c.cnj};
   private final bp btF;
   private final net.minecraft.client.settings.a btG;
   private GuiButton btH;
   private ak btI;
   protected String btJ = "Options";

   public au(bp var1, net.minecraft.client.settings.a var2) {
      this.btF = var1;
      this.btG = var2;
   }

   @Override
   public void initGui() {
      int var1 = 0;
      this.btJ = I18n.b("options.title");

      for (c var5 : btE) {
         if (var5.RH()) {
            this.buttonList.add(new at(var5.RJ(), this.width / 2 - 155 + var1 % 2 * 160, this.height / 6 - 12 + 24 * (var1 >> 1), var5));
         } else {
            as var6 = new as(var5.RJ(), this.width / 2 - 155 + var1 % 2 * 160, this.height / 6 - 12 + 24 * (var1 >> 1), var5, this.btG.c(var5));
            this.buttonList.add(var6);
         }

         var1++;
      }

      if (aHu.bkd != null) {
         net.minecraft.world.f var7 = aHu.bkd.agY();
         this.btH = new GuiButton(108, this.width / 2 - 155 + var1 % 2 * 160, this.height / 6 - 12 + 24 * (var1 >> 1), 150, 20, this.a(var7));
         this.buttonList.add(this.btH);
         if (aHu.isSingleplayer() && !aHu.bkd.awt().aAh()) {
            this.btH.setWidth(this.btH.getButtonWidth() - 20);
            this.btI = new ak(109, this.btH.xPosition + this.btH.getButtonWidth(), this.btH.yPosition);
            this.buttonList.add(this.btI);
            this.btI.ac(aHu.bkd.awt().isDifficultyLocked());
            this.btI.enabled = !this.btI.Fs();
            this.btH.enabled = !this.btI.Fs();
         } else {
            this.btH.enabled = false;
         }
      } else {
         as var8 = new as(c.cnP.RJ(), this.width / 2 - 155 + var1 % 2 * 160, this.height / 6 - 12 + 24 * (var1 >> 1), c.cnP, this.btG.c(c.cnP));
         this.buttonList.add(var8);
      }

      this.buttonList.add(new GuiButton(110, this.width / 2 - 155, this.height / 6 + 48 - 6, 150, 20, I18n.b("options.skinCustomisation")));
      this.buttonList.add(new av(this, 8675309, this.width / 2 + 5, this.height / 6 + 48 - 6, 150, 20, "Super Secret Settings..."));
      this.buttonList.add(new GuiButton(106, this.width / 2 - 155, this.height / 6 + 72 - 6, 150, 20, I18n.b("options.sounds")));
      this.buttonList.add(new GuiButton(101, this.width / 2 - 155, this.height / 6 + 96 - 6, 150, 20, I18n.b("options.video")));
      this.buttonList.add(new GuiButton(100, this.width / 2 + 5, this.height / 6 + 96 - 6, 150, 20, I18n.b("options.controls")));
      this.buttonList.add(new GuiButton(102, this.width / 2 - 155, this.height / 6 + 120 - 6, 150, 20, I18n.b("options.language")));
      this.buttonList.add(new GuiButton(103, this.width / 2 + 5, this.height / 6 + 120 - 6, 150, 20, I18n.b("options.chat.title")));
      this.buttonList.add(new GuiButton(105, this.width / 2 - 155, this.height / 6 + 144 - 6, 150, 20, I18n.b("options.resourcepack")));
      this.buttonList.add(new GuiButton(104, this.width / 2 + 5, this.height / 6 + 144 - 6, 150, 20, I18n.b("options.snooper.view")));
      this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168, I18n.b("gui.done")));
   }

   public String a(net.minecraft.world.f var1) {
      net.minecraft.util.s var2 = new net.minecraft.util.s("");
      var2.n(new net.minecraft.util.t("options.difficulty"));
      var2.gc(": ");
      var2.n(new net.minecraft.util.t(var1.avM()));
      return var2.getFormattedText();
   }

   @Override
   public void confirmClicked(boolean var1, int var2) {
      aHu.a(this);
      if (var2 == 109 && var1 && aHu.bkd != null) {
         aHu.bkd.awt().cK(true);
         this.btI.ac(true);
         this.btI.enabled = false;
         this.btH.enabled = false;
      }
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id < 100 && var1 instanceof as) {
            c var2 = ((as)var1).FM();
            this.btG.a(var2, 1);
            var1.displayString = this.btG.c(c.dZ(var1.id));
         }

         if (var1.id == 108) {
            aHu.bkd.awt().c(net.minecraft.world.f.ib(aHu.bkd.agY().avL() + 1));
            this.btH.displayString = this.a(aHu.bkd.agY());
         }

         if (var1.id == 109) {
            aHu.a(
               new cu(
                  this,
                  new net.minecraft.util.t("difficulty.lock.title").getFormattedText(),
                  new net.minecraft.util.t("difficulty.lock.question", new net.minecraft.util.t(aHu.bkd.awt().agY().avM())).getFormattedText(),
                  109
               )
            );
         }

         if (var1.id == 110) {
            aHu.aLB.Rw();
            aHu.a(new n(this));
         }

         if (var1.id == 8675309) {
            aHu.bkr.JR();
         }

         if (var1.id == 101) {
            aHu.aLB.Rw();
            aHu.a(new cs(this, this.btG));
         }

         if (var1.id == 100) {
            aHu.aLB.Rw();
            aHu.a(new j(this, this.btG));
         }

         if (var1.id == 102) {
            aHu.aLB.Rw();
            aHu.a(new af(this, this.btG, aHu.Cf()));
         }

         if (var1.id == 103) {
            aHu.aLB.Rw();
            aHu.a(new da(this, this.btG));
         }

         if (var1.id == 104) {
            aHu.aLB.Rw();
            aHu.a(new cn(this, this.btG));
         }

         if (var1.id == 200) {
            aHu.aLB.Rw();
            aHu.a(this.btF);
         }

         if (var1.id == 105) {
            aHu.aLB.Rw();
            aHu.a(new cb(this));
         }

         if (var1.id == 106) {
            aHu.aLB.Rw();
            aHu.a(new by(this, this.btG));
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.btJ, this.width / 2, 15, 16777215);
      super.drawScreen(var1, var2, var3);
   }
}
