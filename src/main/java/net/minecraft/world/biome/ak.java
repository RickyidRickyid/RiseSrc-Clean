package net.minecraft.world.biome;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class ak extends aj {
   private final j dLE;
   private final float dLF;

   public ak(j var1, float var2) {
      this.dLE = var1;
      this.dLF = var2;
   }

   @Override
   public j bl(net.minecraft.util.b var1) {
      return this.dLE;
   }

   @Override
   public j[] a(j[] var1, int var2, int var3, int var4, int var5) {
      if (var1 == null || var1.length < var4 * var5) {
         var1 = new j[var4 * var5];
      }

      Arrays.fill(var1, 0, var4 * var5, this.dLE);
      return var1;
   }

   @Override
   public float[] a(float[] var1, int var2, int var3, int var4, int var5) {
      if (var1 == null || var1.length < var4 * var5) {
         var1 = new float[var4 * var5];
      }

      Arrays.fill(var1, 0, var4 * var5, this.dLF);
      return var1;
   }

   @Override
   public j[] b(j[] var1, int var2, int var3, int var4, int var5) {
      if (var1 == null || var1.length < var4 * var5) {
         var1 = new j[var4 * var5];
      }

      Arrays.fill(var1, 0, var4 * var5, this.dLE);
      return var1;
   }

   @Override
   public j[] a(j[] var1, int var2, int var3, int var4, int var5, boolean var6) {
      return this.b(var1, var2, var3, var4, var5);
   }

   @Override
   public net.minecraft.util.b a(int var1, int var2, int var3, List<j> var4, Random var5) {
      return var4.contains(this.dLE) ? new net.minecraft.util.b(var1 - var3 + var5.nextInt(var3 * 2 + 1), 0, var2 - var3 + var5.nextInt(var3 * 2 + 1)) : null;
   }

   @Override
   public boolean a(int var1, int var2, int var3, List<j> var4) {
      return var4.contains(this.dLE);
   }
}
