package net.optifine;

public class as {
   private static boolean efS = false;
   private static long efT = -1L;
   private static int efU = 0;
   private static int efV = 0;
   private static boolean efW = false;
   private static boolean efX = false;
   private static final long efY = 3000L;
   private static final int efZ = 10;

   public static void aCe() {
      efS = true;
      if (efT < 0L) {
         efT = System.currentTimeMillis();
      }
   }

   public static boolean aX(int var0) {
      if (!efS) {
         return true;
      } else {
         efU++;
         if (efX) {
            efX = false;
            return true;
         } else {
            if (efW) {
               efV++;
            }

            return !efW;
         }
      }
   }
}
