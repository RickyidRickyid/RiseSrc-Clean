package net.minecraft.client.gui.spectator;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.cp;
import net.minecraft.util.ba;
import net.minecraft.util.s;

class h implements b {
   h() {
   }

   @Override
   public void b(f var1) {
      var1.HG();
   }

   @Override
   public ba HB() {
      return new s("Close menu");
   }

   @Override
   public void a(float var1, int var2) {
      net.minecraft.client.d.BL().Cc().a(cp.bwG);
      Gui.drawModalRectWithCustomSizedTexture(0.0F, 0.0F, 128.0F, 0.0F, 16.0F, 16.0F, 256.0F, 256.0F);
   }

   @Override
   public boolean HC() {
      return true;
   }
}
