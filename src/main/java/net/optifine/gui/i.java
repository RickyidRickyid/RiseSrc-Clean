package net.optifine.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.as;
import net.minecraft.client.gui.bp;
import net.minecraft.client.resources.I18n;

public class i extends bp {
   private final bp enh;
   protected String aDm;
   private final net.minecraft.client.settings.a eni;
   private static final net.minecraft.client.settings.c[] enj = new net.minecraft.client.settings.c[]{
      net.minecraft.client.settings.c.cnT,
      net.minecraft.client.settings.c.cou,
      net.minecraft.client.settings.c.coY,
      net.minecraft.client.settings.c.coX,
      net.minecraft.client.settings.c.coq,
      net.minecraft.client.settings.c.cor,
      net.minecraft.client.settings.c.cph,
      net.minecraft.client.settings.c.coV,
      net.minecraft.client.settings.c.cpj
   };
   private final n enk = new n(this, new q());

   public i(bp var1, net.minecraft.client.settings.a var2) {
      this.enh = var1;
      this.eni = var2;
   }

   @Override
   public void initGui() {
      this.aDm = I18n.b("of.options.performanceTitle");
      this.buttonList.clear();

      for (int var1 = 0; var1 < enj.length; var1++) {
         net.minecraft.client.settings.c var2 = enj[var1];
         int var3 = this.width / 2 - 155 + var1 % 2 * 160;
         int var4 = this.height / 6 + 21 * (var1 / 2) - 12;
         if (!var2.RH()) {
            this.buttonList.add(new f(var2.RJ(), var3, var4, var2, this.eni.c(var2)));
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
            this.eni.a(((as)var1).FM(), 1);
            var1.displayString = this.eni.c(net.minecraft.client.settings.c.dZ(var1.id));
         }

         if (var1.id == 200) {
            aHu.aLB.Rw();
            aHu.a(this.enh);
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.aDm, this.width / 2, 15, 16777215);
      super.drawScreen(var1, var2, var3);
      this.enk.b(var1, var2, this.buttonList);
   }
}
