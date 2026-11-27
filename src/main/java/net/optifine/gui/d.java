package net.optifine.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.as;
import net.minecraft.client.gui.bp;
import net.minecraft.client.resources.I18n;

public class d extends bp {
   private final bp emU;
   protected String aDm;
   private final net.minecraft.client.settings.a emV;
   private static final net.minecraft.client.settings.c[] emW = new net.minecraft.client.settings.c[]{
      net.minecraft.client.settings.c.cnU,
      net.minecraft.client.settings.c.cnV,
      net.minecraft.client.settings.c.cnW,
      net.minecraft.client.settings.c.cnX,
      net.minecraft.client.settings.c.com,
      net.minecraft.client.settings.c.conn,
      net.minecraft.client.settings.c.coo,
      net.minecraft.client.settings.c.coL,
      net.minecraft.client.settings.c.cnQ,
      net.minecraft.client.settings.c.cnR,
      net.minecraft.client.settings.c.coZ,
      net.minecraft.client.settings.c.coT,
      net.minecraft.client.settings.c.coU,
      net.minecraft.client.settings.c.cnO,
      net.minecraft.client.settings.c.cop,
      net.minecraft.client.settings.c.cpc,
      net.minecraft.client.settings.c.coG,
      net.minecraft.client.settings.c.coI
   };
   private final n emX = new n(this, new q());

   public d(bp var1, net.minecraft.client.settings.a var2) {
      this.emU = var1;
      this.emV = var2;
   }

   @Override
   public void initGui() {
      this.aDm = I18n.b("of.options.detailsTitle");
      this.buttonList.clear();

      for (int var1 = 0; var1 < emW.length; var1++) {
         net.minecraft.client.settings.c var2 = emW[var1];
         int var3 = this.width / 2 - 155 + var1 % 2 * 160;
         int var4 = this.height / 6 + 21 * (var1 / 2) - 12;
         if (!var2.RH()) {
            this.buttonList.add(new f(var2.RJ(), var3, var4, var2, this.emV.c(var2)));
         } else {
            this.buttonList.add(new g(var2.RJ(), var3, var4, var2));
         }
      }

      this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168 + 11, I18n.b("gui.done")));
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id < 200 && var1 instanceof as) {
            this.emV.a(((as)var1).FM(), 1);
            var1.displayString = this.emV.c(net.minecraft.client.settings.c.dZ(var1.id));
         }

         if (var1.id == 200) {
            aHu.aLB.Rw();
            aHu.a(this.emU);
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.aDm, this.width / 2, 15, 16777215);
      super.drawScreen(var1, var2, var3);
      this.emX.b(var1, var2, this.buttonList);
   }
}
