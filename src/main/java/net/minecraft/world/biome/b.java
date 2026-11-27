package net.minecraft.world.biome;

public class b {
   public float[] dIk = new float[256];
   public j[] dIl = new j[256];
   public int xPosition;
   public int dIm;
   public long dIn;

   public b(a var1, int var2, int var3) {
      this.xPosition = var2;
      this.dIm = var3;
      var1.dIg.a(this.dIk, var2 << 4, var3 << 4, 16, 16);
      var1.dIg.a(this.dIl, var2 << 4, var3 << 4, 16, 16, false);
   }

   public j aU(int var1, int var2) {
      return this.dIl[var1 & 15 | (var2 & 15) << 4];
   }
}
