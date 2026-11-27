package hackclient.rise;

import lombok.Generated;

public final class bk extends am {
   private static boolean dj;
   private static float dD;
   private static int dE;
   @EventLink
   public final dk<ej> dF = var0 -> {
      if (dj) {
         if (dE < 4) {
            aHu.bka.dDF = dD;
            if (aHu.bki.aO) {
               aHu.bki.jump();
               dE++;
            }

            var0.setOnGround(false);
         } else if (aHu.bki.tT >= 11) {
            aHu.bka.dDF = 1.0F;
            dj = false;
            dD = 1.0F;
            dE = 0;
         }
      }
   };
   @EventLink
   public final dk<Event_ei> dG = var0 -> {
      if (dj) {
         ait.stop();
      }
   };

   public static void a(float var0) {
      dj = true;
      dD = var0;
      dE = 0;
   }

   @Generated
   public static boolean bd() {
      return dj;
   }

   @Generated
   public static int be() {
      return dE;
   }
}
