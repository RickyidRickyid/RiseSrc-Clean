package net.optifine.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.as;
import net.minecraft.client.gui.bp;
import net.minecraft.client.resources.I18n;

public class j extends bp {
   private final bp enl;
   protected String aDm;
   private final net.minecraft.client.settings.a enm;
   private static final net.minecraft.client.settings.c[] enn = new net.minecraft.client.settings.c[]{
      net.minecraft.client.settings.c.cnK,
      net.minecraft.client.settings.c.cnS,
      net.minecraft.client.settings.c.coP,
      net.minecraft.client.settings.c.coO,
      net.minecraft.client.settings.c.cot,
      net.minecraft.client.settings.c.coH,
      net.minecraft.client.settings.c.cog,
      net.minecraft.client.settings.c.coD,
      net.minecraft.client.settings.c.coJ,
      net.minecraft.client.settings.c.coK,
      net.minecraft.client.settings.c.coM,
      net.minecraft.client.settings.c.coR,
      net.minecraft.client.settings.c.coW,
      net.minecraft.client.settings.c.coNN,
      net.minecraft.client.settings.c.cpd,
      net.minecraft.client.settings.c.cpg,
      net.minecraft.client.settings.c.coS
   };
   private final n eno = new n(this, new q());

   public j(bp var1, net.minecraft.client.settings.a var2) {
      this.enl = var1;
      this.enm = var2;
   }

   @Override
   public void initGui() {
      this.aDm = I18n.b("of.options.qualityTitle");
      this.buttonList.clear();

      for (int var1 = 0; var1 < enn.length; var1++) {
         net.minecraft.client.settings.c var2 = enn[var1];
         int var3 = this.width / 2 - 155 + var1 % 2 * 160;
         int var4 = this.height / 6 + 21 * (var1 / 2) - 12;
         if (!var2.RH()) {
            this.buttonList.add(new f(var2.RJ(), var3, var4, var2, this.enm.c(var2)));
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
            this.enm.a(((as)var1).FM(), 1);
            var1.displayString = this.enm.c(net.minecraft.client.settings.c.dZ(var1.id));
         }

         if (var1.id == 200) {
            aHu.aLB.Rw();
            aHu.a(this.enl);
         }

         if (var1.id != net.minecraft.client.settings.c.coO.ordinal()) {
            ScaledResolution var2 = new ScaledResolution(aHu);
            this.setWorldAndResolution(aHu, var2.getScaledWidth(), var2.getScaledHeight());
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.aDm, this.width / 2, 15, 16777215);
      super.drawScreen(var1, var2, var3);
      this.eno.b(var1, var2, this.buttonList);
   }
}
