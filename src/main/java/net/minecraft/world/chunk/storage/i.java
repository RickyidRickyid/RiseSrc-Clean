package net.minecraft.world.chunk.storage;

public class i {
   public final byte[] dNa;
   private final int dNb;
   private final int dNc;

   public i(byte[] var1, int var2) {
      this.dNa = var1;
      this.dNb = var2;
      this.dNc = var2 + 4;
   }

   public int T(int var1, int var2, int var3) {
      int var4 = var1 << this.dNc | var3 << this.dNb | var2;
      int var5 = var4 >> 1;
      int var6 = var4 & 1;
      return var6 == 0 ? this.dNa[var5] & 15 : this.dNa[var5] >> 4 & 15;
   }
}
