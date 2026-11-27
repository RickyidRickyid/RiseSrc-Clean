package net.minecraft.client.gui.spectator;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.cp;
import net.minecraft.util.ba;
import net.minecraft.util.s;

class i implements b {
   private final int bAX;
   private final boolean bAY;

   public i(int var1, boolean var2) {
      this.bAX = var1;
      this.bAY = var2;
   }

   @Override
   public void b(f var1) {
      var1.bAW = this.bAX;
   }

   @Override
   public ba HB() {
      return this.bAX < 0 ? new s("Previous Page") : new s("Next Page");
   }

   @Override
   public void a(float var1, int var2) {
      net.minecraft.client.d.BL().Cc().a(cp.bwG);
      if (this.bAX < 0) {
         Gui.drawModalRectWithCustomSizedTexture(0.0F, 0.0F, 144.0F, 0.0F, 16.0F, 16.0F, 256.0F, 256.0F);
      } else {
         Gui.drawModalRectWithCustomSizedTexture(0.0F, 0.0F, 160.0F, 0.0F, 16.0F, 16.0F, 256.0F, 256.0F);
      }
   }

   @Override
   public boolean HC() {
      return this.bAY;
   }
}
