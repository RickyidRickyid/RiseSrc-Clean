package net.minecraft.client.gui;

import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.resources.I18n;

public class by extends bp {
   private final bp bvu;
   final net.minecraft.client.settings.a bvv;
   protected String bvw = "Options";
   private String bvx;

   public by(bp var1, net.minecraft.client.settings.a var2) {
      this.bvu = var1;
      this.bvv = var2;
   }

   @Override
   public void initGui() {
      int var1 = 0;
      this.bvw = I18n.b("options.sounds.title");
      this.bvx = I18n.b("options.off");
      this.buttonList
         .add(new bz(this, SoundCategory.bmf.Dg(), this.width / 2 - 155 + var1 % 2 * 160, this.height / 6 - 12 + 24 * (var1 >> 1), SoundCategory.bmf, true));
      var1 += 2;

      for (SoundCategory var5 : SoundCategory.values()) {
         if (var5 != SoundCategory.bmf) {
            this.buttonList.add(new bz(this, var5.Dg(), this.width / 2 - 155 + var1 % 2 * 160, this.height / 6 - 12 + 24 * (var1 >> 1), var5, false));
            var1++;
         }
      }

      this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168, I18n.b("gui.done")));
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.enabled && var1.id == 200) {
         aHu.aLB.Rw();
         aHu.a(this.bvu);
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRendererObj, this.bvw, this.width / 2, 15, 16777215);
      super.drawScreen(var1, var2, var3);
   }

   protected String c(SoundCategory var1) {
      float var2 = this.bvv.d(var1);
      return var2 == 0.0F ? this.bvx : (int)(var2 * 100.0F) + "%";
   }
}
