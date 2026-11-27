package net.minecraft.realms;

import java.util.List;
import net.minecraft.util.ba;

public class a extends n {
   private final String dlC;
   private final ba dlD;
   private List<String> dlE;
   private final n dlF;
   private int dlG;

   public a(n var1, String var2, ba var3) {
      this.dlF = var1;
      this.dlC = getLocalizedString(var2);
      this.dlD = var3;
   }

   @Override
   public void init() {
      b.bY(false);
      this.buttonsClear();
      this.dlE = this.fontSplit(this.dlD.getFormattedText(), this.width() - 50);
      this.dlG = this.dlE.size() * this.fontLineHeight();
      this.buttonsAdd(newButton(0, this.width() / 2 - 100, this.height() / 2 + this.dlG / 2 + this.fontLineHeight(), getLocalizedString("gui.back")));
   }

   @Override
   public void keyPressed(char var1, int var2) {
      if (var2 == 1) {
         b.a(this.dlF);
      }
   }

   @Override
   public void buttonClicked(f var1) {
      if (var1.id() == 0) {
         b.a(this.dlF);
      }
   }

   @Override
   public void render(int var1, int var2, float var3) {
      this.renderBackground();
      this.drawCenteredString(this.dlC, this.width() / 2, this.height() / 2 - this.dlG / 2 - this.fontLineHeight() * 2, 11184810);
      int var4 = this.height() / 2 - this.dlG / 2;
      if (this.dlE != null) {
         for (String var6 : this.dlE) {
            this.drawCenteredString(var6, this.width() / 2, var4, 16777215);
            var4 += this.fontLineHeight();
         }
      }

      super.render(var1, var2, var3);
   }
}
