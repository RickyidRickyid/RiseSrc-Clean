package net.minecraft.util;

public final class g extends b {
   int aom;
   int aon;
   int aUP;

   public g() {
      this(0, 0, 0);
   }

   public g(int var1, int var2, int var3) {
      super(0, 0, 0);
      this.aom = var1;
      this.aon = var2;
      this.aUP = var3;
   }

   @Override
   public int xf() {
      return this.aom;
   }

   @Override
   public int xg() {
      return this.aon;
   }

   @Override
   public int xj() {
      return this.aUP;
   }

   public g E(int var1, int var2, int var3) {
      this.aom = var1;
      this.aon = var2;
      this.aUP = var3;
      return this;
   }
}
