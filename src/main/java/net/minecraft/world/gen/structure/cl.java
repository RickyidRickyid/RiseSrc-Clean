package net.minecraft.world.gen.structure;

class cl {
   public Class<? extends cv> dVx;
   public final int dVy;
   public int dVz;
   public int dVA;

   public cl(Class<? extends cv> var1, int var2, int var3) {
      this.dVx = var1;
      this.dVy = var2;
      this.dVA = var3;
   }

   public boolean iK(int var1) {
      return this.dVA == 0 || this.dVz < this.dVA;
   }

   public boolean azU() {
      return this.dVA == 0 || this.dVz < this.dVA;
   }
}
