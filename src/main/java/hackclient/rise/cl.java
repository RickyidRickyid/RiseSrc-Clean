package hackclient.rise;

public class cl extends am {
   public static double y;
   public static rip.vantage.commons.util.time.a bN = new rip.vantage.commons.util.time.a();
   @EventLink
   public final dk<ej> hO = var0 -> {
      if (!bN.T(80L)) {
         aHu.bki.aTt = 0.0F;
         aHu.bki.aTv = 0.0F;
      }
   };

   public static void setY(double var0) {
      bN.aX();
      y = var0;
   }

   public static void cn() {
      if (bN.T(80L)) {
         y = aHu.bki.cvD;
      }

      bN.aX();
   }
}
