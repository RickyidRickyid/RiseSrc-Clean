package net.optifine.shaders.gui;

import net.minecraft.client.gui.cv;

class j implements cv {
   j(i var1, int var2) {
      this.eLZ = var1;
      this.eLY = var2;
   }

   @Override
   public void confirmClicked(boolean var1, int var2) {
      if (var1) {
         this.eLZ.ko(this.eLY);
      }

      i.a(this.eLZ).a(this.eLZ.eLX);
   }
}
