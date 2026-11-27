package net.optifine.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.as;
import net.minecraft.client.gui.bp;
import net.minecraft.client.gui.cu;
import net.minecraft.client.gui.cv;
import net.minecraft.client.resources.I18n;

public class h extends bp implements cv {
   private final bp end;
   protected String aDm;
   private final net.minecraft.client.settings.a ene;
   private static final net.minecraft.client.settings.c[] enf = new net.minecraft.client.settings.c[]{
      net.minecraft.client.settings.c.cod,
      net.minecraft.client.settings.c.coB,
      net.minecraft.client.settings.c.coe,
      net.minecraft.client.settings.c.cpe,
      net.minecraft.client.settings.c.col,
      net.minecraft.client.settings.c.cos,
      net.minecraft.client.settings.c.cnC,
      net.minecraft.client.settings.c.coE,
      net.minecraft.client.settings.c.cno,
      net.minecraft.client.settings.c.cof,
      net.minecraft.client.settings.c.cpf,
      net.minecraft.client.settings.c.cpi
   };
   private final n eng = new n(this, new q());

   public h(bp var1, net.minecraft.client.settings.a var2) {
      this.end = var1;
      this.ene = var2;
   }

   @Override
   public void initGui() {
      this.aDm = I18n.b("of.options.otherTitle");
      this.buttonList.clear();

      for (int var1 = 0; var1 < enf.length; var1++) {
         net.minecraft.client.settings.c var2 = enf[var1];
         int var3 = this.width / 2 - 155 + var1 % 2 * 160;
         int var4 = this.height / 6 + 21 * (var1 / 2) - 12;
         if (!var2.RH()) {
            this.buttonList.add(new f(var2.RJ(), var3, var4, var2, this.ene.c(var2)));
         } else {
            this.buttonList.add(new g(var2.RJ(), var3, var4, var2));
         }
      }

      this.buttonList.add(new GuiButton(210, this.width / 2 - 100, this.height / 6 + 168 + 11 - 44, I18n.b("of.options.other.reset")));
      this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168 + 11, I18n.b("gui.done")));
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id < 200 && var1 instanceof as) {
            this.ene.a(((as)var1).FM(), 1);
            var1.displayString = this.ene.c(net.minecraft.client.settings.c.dZ(var1.id));
         }

         if (var1.id == 200) {
            aHu.aLB.Rw();
            aHu.a(this.end);
         }

         if (var1.id == 210) {
            aHu.aLB.Rw();
            cu var2 = new cu(this, I18n.b("of.message.other.reset"), "", 9999);
            aHu.a(var2);
         }
      }
   }

   @Override
   public void confirmClicked(boolean var1, int var2) {
      if (var1) {
         aHu.aLB.RE();
      }

      aHu.a(this);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.aDm, this.width / 2, 15, 16777215);
      super.drawScreen(var1, var2, var3);
      this.eng.b(var1, var2, this.buttonList);
   }
}
