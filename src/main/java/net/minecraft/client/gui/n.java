package net.minecraft.client.gui;

import net.minecraft.client.resources.I18n;
import net.optifine.gui.b;

public class n extends bp {
   private final bp bpC;
   private String aDm;

   public n(bp var1) {
      this.bpC = var1;
   }

   @Override
   public void initGui() {
      int var1 = 0;
      this.aDm = I18n.b("options.skinCustomisation.title");

      for (net.minecraft.entity.player.f var5 : net.minecraft.entity.player.f.values()) {
         this.buttonList.add(new o(this, var5.adm(), this.width / 2 - 155 + var1 % 2 * 160, this.height / 6 + 24 * (var1 >> 1), 150, 20, var5));
         var1++;
      }

      if (var1 % 2 == 1) {
         var1++;
      }

      this.buttonList.add(new b(210, this.width / 2 - 100, this.height / 6 + 24 * (var1 >> 1), I18n.b("of.options.skinCustomisation.ofCape")));
      var1 += 2;
      this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 24 * (var1 >> 1), I18n.b("gui.done")));
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id == 210) {
            aHu.a(new net.optifine.gui.k(this));
         }

         if (var1.id == 200) {
            aHu.aLB.Rw();
            aHu.a(this.bpC);
         } else if (var1 instanceof o) {
            net.minecraft.entity.player.f var2 = ((o)var1).bpD;
            aHu.aLB.b(var2);
            var1.displayString = this.a(var2);
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.aDm, this.width / 2, 20, 16777215);
      super.drawScreen(var1, var2, var3);
   }

   String a(net.minecraft.entity.player.f var1) {
      String var2;
      if (aHu.aLB.Ry().contains(var1)) {
         var2 = I18n.b("options.on");
      } else {
         var2 = I18n.b("options.off");
      }

      return var1.ado().getFormattedText() + ": " + var2;
   }
}
