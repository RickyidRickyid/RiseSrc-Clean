package net.minecraft.world.chunk;

public class i {
   private final byte[] dMB;

   public i() {
      this.dMB = new byte[2048];
   }

   public i(byte[] var1) {
      this.dMB = var1;
      if (var1.length != 2048) {
         throw new IllegalArgumentException("ChunkNibbleArrays should be 2048 bytes not: " + var1.length);
      }
   }

   public int T(int var1, int var2, int var3) {
      return this.it(this.U(var1, var2, var3));
   }

   public void u(int var1, int var2, int var3, int var4) {
      this.ba(this.U(var1, var2, var3), var4);
   }

   private int U(int var1, int var2, int var3) {
      return var2 << 8 | var3 << 4 | var1;
   }

   public int it(int var1) {
      int var2 = this.iv(var1);
      return this.iu(var1) ? this.dMB[var2] & 15 : this.dMB[var2] >> 4 & 15;
   }

   public void ba(int var1, int var2) {
      int var3 = this.iv(var1);
      if (this.iu(var1)) {
         this.dMB[var3] = (byte)(this.dMB[var3] & 240 | var2 & 15);
      } else {
         this.dMB[var3] = (byte)(this.dMB[var3] & 15 | (var2 & 15) << 4);
      }
   }

   private boolean iu(int var1) {
      return (var1 & 1) == 0;
   }

   private int iv(int var1) {
      return var1 >> 1;
   }

   public byte[] ayC() {
      return this.dMB;
   }
}
