package net.minecraft.client.gui;

import hackclient.rise.RiseFontRenderer;
import net.minecraft.client.resources.I18n;

public class ad implements aj {
   private final net.minecraft.client.settings.d brC;
   private final String brD;
   private final GuiButton brE;
   private final GuiButton brF;

   ad(ab var1, net.minecraft.client.settings.d var2) {
      this.brG = var1;
      this.brC = var2;
      this.brD = I18n.b(var2.RU());
      this.brE = new GuiButton(0, 0, 0, 75, 20, I18n.b(var2.RU()));
      this.brF = new GuiButton(0, 0, 0, 50, 20, I18n.b("controls.reset"));
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      boolean var9 = this.brG.brv.boO == this.brC;
      this.brG.brw.fontRendererObj.a(this.brD, (double)(var2 + 90 - this.brG.bry), (double)(var3 + var5 / 2 - RiseFontRenderer.aLi / 2), 16777215);
      this.brF.xPosition = var2 + 190;
      this.brF.yPosition = var3;
      this.brF.enabled = this.brC.cO() != this.brC.RV();
      this.brF.drawButton(this.brG.brw, var6, var7);
      this.brE.xPosition = var2 + 105;
      this.brE.yPosition = var3;
      this.brE.displayString = net.minecraft.client.settings.a.dY(this.brC.cO());
      boolean var10 = false;
      if (this.brC.cO() != 0) {
         for (net.minecraft.client.settings.d var14 : this.brG.brw.aLB.clj) {
            if (var14 != this.brC && var14.cO() == this.brC.cO()) {
               var10 = true;
               break;
            }
         }
      }

      if (var9) {
         this.brE.displayString = net.minecraft.util.an.dzq + "> " + net.minecraft.util.an.dzp + this.brE.displayString + net.minecraft.util.an.dzq + " <";
      } else if (var10) {
         this.brE.displayString = net.minecraft.util.an.dzn + this.brE.displayString;
      }

      this.brE.drawButton(this.brG.brw, var6, var7);
   }

   @Override
   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (this.brE.mousePressed(this.brG.brw, var2, var3)) {
         this.brG.brv.boO = this.brC;
         return true;
      } else if (this.brF.mousePressed(this.brG.brw, var2, var3)) {
         this.brG.brw.aLB.a(this.brC, this.brC.RV());
         net.minecraft.client.settings.d.RO();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.brE.mouseReleased(var2, var3);
      this.brF.mouseReleased(var2, var3);
   }

   @Override
   public void o(int var1, int var2, int var3) {
   }
}
