package net.minecraft.world;

public class c {
   private static int[] dFd = new int[65536];

   public static void l(int[] var0) {
      dFd = var0;
   }

   public static int A(double var0, double var2) {
      var2 *= var0;
      int var4 = (int)((1.0 - var0) * 255.0);
      int var5 = (int)((1.0 - var2) * 255.0);
      return dFd[var5 << 8 | var4];
   }

   public static int avG() {
      return 6396257;
   }

   public static int avH() {
      return 8431445;
   }

   public static int avI() {
      return 4764952;
   }
}
