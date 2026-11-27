package hackclient.rise;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public final class bl extends am {
   private static long dH = 250L;
   private static final Executor dI = Executors.newFixedThreadPool(1);
   private static final rip.vantage.commons.util.time.a dJ = new rip.vantage.commons.util.time.a();
   private static final rip.vantage.commons.util.time.a dK = new rip.vantage.commons.util.time.a();
   private static final long dL = 120000L;
   private static final long dM = 10000L;
   private static final long dN = 250L;
   @EventLink
   public final dk<ej> dO = var0 -> {
      if (dJ.T(10000L) && !dK.T(120000L)) {
         a(false);
         dJ.aX();
      }
   };

   public static long getPing() {
      if (dK.T(120000L)) {
         a(true);
         dK.aX();
         return 250L;
      } else {
         dK.aX();
         return dH;
      }
   }

   private static void a(boolean var0) {
      if (aHu.BR()) {
         dH = 0L;
      } else {
         dI.execute(() -> {
            dJ.aX();
            if (var0) {
               cg.a("Ping", "Please wait whilst Rise analyses your ping.", 7000);
            }

            aiu var1 = new aiu(bi.dx);
            dH = var1.vZ();
            if (var0) {
               cg.a("Success", "Successfully analysed ping, your features are ready to use.", 7000);
            }
         });
      }
   }
}
