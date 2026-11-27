package net.minecraft.world.gen.structure;

class aw {
   public Class<? extends av> dUt;
   public final int dUu;
   public int dUv;
   public int dUw;
   public boolean dUx;

   public aw(Class<? extends av> var1, int var2, int var3, boolean var4) {
      this.dUt = var1;
      this.dUu = var2;
      this.dUw = var3;
      this.dUx = var4;
   }

   public aw(Class<? extends av> var1, int var2, int var3) {
      this(var1, var2, var3, false);
   }

   public boolean iI(int var1) {
      return this.dUw == 0 || this.dUv < this.dUw;
   }

   public boolean azI() {
      return this.dUw == 0 || this.dUv < this.dUw;
   }
}
