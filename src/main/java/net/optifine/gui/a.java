package net.optifine.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.as;
import net.minecraft.client.gui.bp;
import net.minecraft.client.resources.I18n;
import net.optifine.aw;

public class a extends bp {
   private final bp emP;
   protected String aDm;
   private final net.minecraft.client.settings.a emQ;
   private static final net.minecraft.client.settings.c[] emR = new net.minecraft.client.settings.c[]{
      net.minecraft.client.settings.c.cnY,
      net.minecraft.client.settings.c.cnZ,
      net.minecraft.client.settings.c.coa,
      net.minecraft.client.settings.c.cob,
      net.minecraft.client.settings.c.coh,
      net.minecraft.client.settings.c.coi,
      net.minecraft.client.settings.c.coj,
      net.minecraft.client.settings.c.cok,
      net.minecraft.client.settings.c.cov,
      net.minecraft.client.settings.c.cow,
      net.minecraft.client.settings.c.cox,
      net.minecraft.client.settings.c.coy,
      net.minecraft.client.settings.c.coz,
      net.minecraft.client.settings.c.coC,
      net.minecraft.client.settings.c.coF,
      net.minecraft.client.settings.c.coQ,
      net.minecraft.client.settings.c.coA,
      net.minecraft.client.settings.c.cnv
   };

   public a(bp var1, net.minecraft.client.settings.a var2) {
      this.emP = var1;
      this.emQ = var2;
   }

   @Override
   public void initGui() {
      this.aDm = I18n.b("of.options.animationsTitle");
      this.buttonList.clear();

      for (int var1 = 0; var1 < emR.length; var1++) {
         net.minecraft.client.settings.c var2 = emR[var1];
         int var3 = this.width / 2 - 155 + var1 % 2 * 160;
         int var4 = this.height / 6 + 21 * (var1 / 2) - 12;
         if (!var2.RH()) {
            this.buttonList.add(new f(var2.RJ(), var3, var4, var2, this.emQ.c(var2)));
         } else {
            this.buttonList.add(new g(var2.RJ(), var3, var4, var2));
         }
      }

      this.buttonList.add(new GuiButton(210, this.width / 2 - 155, this.height / 6 + 168 + 11, 70, 20, aw.cf("of.options.animation.allOn")));
      this.buttonList.add(new GuiButton(211, this.width / 2 - 155 + 80, this.height / 6 + 168 + 11, 70, 20, aw.cf("of.options.animation.allOff")));
      this.buttonList.add(new as(200, this.width / 2 + 5, this.height / 6 + 168 + 11, I18n.b("gui.done")));
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id < 200 && var1 instanceof as) {
            this.emQ.a(((as)var1).FM(), 1);
            var1.displayString = this.emQ.c(net.minecraft.client.settings.c.dZ(var1.id));
         }

         if (var1.id == 200) {
            aHu.aLB.Rw();
            aHu.a(this.emP);
         }

         if (var1.id == 210) {
            aHu.aLB.ay(true);
         }

         if (var1.id == 211) {
            aHu.aLB.ay(false);
         }

         ScaledResolution var2 = aHu.ka;
         this.setWorldAndResolution(aHu, var2.getScaledWidth(), var2.getScaledHeight());
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.aDm, this.width / 2, 15, 16777215);
      super.drawScreen(var1, var2, var3);
   }
}
