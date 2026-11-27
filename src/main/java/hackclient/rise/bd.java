package hackclient.rise;

public final class bd extends am {
   public static float cY;
   @EventLink(
      cH = 0
   )
   public final dk<ej> cZ = var0 -> {
      double var1 = aHu.bki.cvD - aHu.bki.gX;
      if (var1 > 0.0) {
         cY = (float)((double)cY + var1);
      }

      if (var0.isOnGround()) {
         cY = 0.0F;
      }
   };
}
