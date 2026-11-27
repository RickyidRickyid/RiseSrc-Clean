package net.minecraft.entity.passive;

import net.minecraft.entity.ai.ao;

class o extends ao {
   private final l cJV;

   public o(l var1, double var2) {
      super(var1, var2);
      this.cJV = var1;
   }

   @Override
   public void Xr() {
      super.Xr();
      this.cJV.av(this.NV);
   }
}
