package net.minecraft.client.gui;

import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.c;

public class da extends bp {
   private static final c[] bxH = new c[]{c.cnw, c.cnx, c.cny, c.cnz, c.cnA, c.cnG, c.cnI, c.cnJ, c.cnH, c.cnN};
   private final bp bxI;
   private final net.minecraft.client.settings.a bxJ;
   private String bxK;
   private static final net.minecraft.client.d bxL = net.minecraft.client.d.BL();

   public da(bp var1, net.minecraft.client.settings.a var2) {
      this.bxI = var1;
      this.bxJ = var2;
   }

   @Override
   public void initGui() {
      int var1 = 0;
      this.bxK = I18n.b("options.chat.title");

      for (c var5 : bxH) {
         if (var5.RH()) {
            this.buttonList.add(new at(var5.RJ(), this.width / 2 - 155 + var1 % 2 * 160, this.height / 6 + 24 * (var1 >> 1), var5));
         } else {
            this.buttonList.add(new as(var5.RJ(), this.width / 2 - 155 + var1 % 2 * 160, this.height / 6 + 24 * (var1 >> 1), var5, this.bxJ.c(var5)));
         }

         var1++;
      }

      this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 120, I18n.b("gui.done")));
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         if (var1.id < 100 && var1 instanceof as) {
            this.bxJ.a(((as)var1).FM(), 1);
            var1.displayString = this.bxJ.c(c.dZ(var1.id));
         }

         if (var1.id == 200) {
            bxL.aLB.Rw();
            bxL.a(this.bxI);
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.bxK, this.width / 2, 20, 16777215);
      super.drawScreen(var1, var2, var3);
   }
}
