package net.minecraft.entity.passive;

import net.minecraft.entity.ai.bk;

class s extends bk {
   private final l cKl;

   public s(l var1) {
      super(var1);
      this.cKl = var1;
   }

   @Override
   public void XY() {
      if (this.cKl.aO && !this.cKl.abE()) {
         this.cKl.av(0.0);
      }

      super.XY();
   }
}
