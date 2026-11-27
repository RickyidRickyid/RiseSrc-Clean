package net.minecraft.world;

public class b {
   public final int dFa;
   public final int dFb;
   private int dFc = 0;

   public b(int var1, int var2) {
      this.dFa = var1;
      this.dFb = var2;
   }

   public static long aM(int var0, int var1) {
      return (long)var0 & 4294967295L | ((long)var1 & 4294967295L) << 32;
   }

   @Override
   public int hashCode() {
      if (this.dFc == 0) {
         int var1 = 1664525 * this.dFa + 1013904223;
         int var2 = 1664525 * (this.dFb ^ -559038737) + 1013904223;
         this.dFc = var1 ^ var2;
      }

      return this.dFc;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof b var2) ? false : this.dFa == var2.dFa && this.dFb == var2.dFb;
      }
   }

   public int avA() {
      return (this.dFa << 4) + 8;
   }

   public int avB() {
      return (this.dFb << 4) + 8;
   }

   public int avC() {
      return this.dFa << 4;
   }

   public int avD() {
      return this.dFb << 4;
   }

   public int avE() {
      return (this.dFa << 4) + 15;
   }

   public int avF() {
      return (this.dFb << 4) + 15;
   }

   public net.minecraft.util.b J(int var1, int var2, int var3) {
      return new net.minecraft.util.b((this.dFa << 4) + var1, var2, (this.dFb << 4) + var3);
   }

   public net.minecraft.util.b ia(int var1) {
      return new net.minecraft.util.b(this.avA(), var1, this.avB());
   }

   @Override
   public String toString() {
      return "[" + this.dFa + ", " + this.dFb + "]";
   }
}
