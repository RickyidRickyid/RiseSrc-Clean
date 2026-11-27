package net.minecraft.client.gui;

import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.LanguageManager;
import net.minecraft.client.settings.c;

public class af extends bp {
   protected bp boL;
   private static final net.minecraft.client.d brV = net.minecraft.client.d.BL();
   private ag brW;
   final net.minecraft.client.settings.a brX;
   final LanguageManager brY;
   as brZ;
   as bsa;

   public af(bp var1, net.minecraft.client.settings.a var2, LanguageManager var3) {
      this.boL = var1;
      this.brX = var2;
      this.brY = var3;
   }

   @Override
   public void initGui() {
      this.buttonList.add(this.brZ = new as(100, this.width / 2 - 155, this.height - 38, c.cnL, this.brX.c(c.cnL)));
      this.buttonList.add(this.bsa = new as(6, this.width / 2 - 155 + 160, this.height - 38, I18n.b("gui.done")));
      this.brW = new ag(this, brV);
      this.brW.registerScrollButtons(7, 8);
   }

   @Override
   public void handleMouseInput() {
      super.handleMouseInput();
      this.brW.handleMouseInput();
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled) {
         switch (var1.id) {
            case 5:
               break;
            case 6:
               brV.a(this.boL);
               break;
            case 100:
               if (var1 instanceof as) {
                  this.brX.a(((as)var1).FM(), 1);
                  var1.displayString = this.brX.c(c.cnL);
                  ScaledResolution var2 = new ScaledResolution(brV);
                  int var3 = var2.getScaledWidth();
                  int var4 = var2.getScaledHeight();
                  this.setWorldAndResolution(brV, var3, var4);
               }
               break;
            default:
               this.brW.actionPerformed(var1);
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.brW.drawScreen(var1, var2, var3);
      this.drawCenteredString(this.fontRendererObj, I18n.b("options.language"), this.width / 2, 16, 16777215);
      this.drawCenteredString(this.fontRendererObj, "(" + I18n.b("options.languageWarning") + ")", this.width / 2, this.height - 56, 8421504);
      super.drawScreen(var1, var2, var3);
   }
}
