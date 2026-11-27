package hackclient.rise;

public class Flight_WatchdogPrediction2Mode extends aks<FlightModule> {
   private double tW;
   private final double Kd = 0.03;
   private final double Ke = 0.053299998353843775;
   private final double Kf = 1.0;
   private int ua;
   private boolean ub;
   private Vector3d uc;
   @EventLink
   public final dk<ej> Kg = var0 -> {
   };
   @EventLink
   public final dk<Event_ep> Kh = var0 -> {
      if (aHu.bki.tT == 5) {
      }

      if ((aHu.bki.tT - 1) % 3 == 0) {
      }
   };
   @EventLink
   public final dk<Event_ei> Ki = var1x -> {
      if (aHu.bki.aO) {
         aHu.bki.jump();
      } else if ((aHu.bki.tT - 1) % 3 == 0) {
         this.uc = new Vector3d(aHu.bki.uf, aHu.bki.ug, aHu.bki.uh);
         aHu.bki.ug = 0.0;
         ait.stop();
      } else if (this.uc != null) {
         if (Math.abs(this.uc.getX()) < 0.005) {
            this.uc.setX(0.0);
         }

         if (Math.abs(this.uc.getY()) < 0.005) {
            this.uc.setY(0.0);
         }

         if (Math.abs(this.uc.getZ()) < 0.005) {
            this.uc.setZ(0.0);
         }

         double var2x = aHu.bki.tT <= 1 ? 0.5460000157356262 : 1.0;
         aHu.bki.uf = this.uc.getX() * var2x;
         aHu.bki.ug = this.uc.getY() * var2x;
         aHu.bki.uh = this.uc.getZ() * var2x;
         if (!KillAuraModule.nS) {
         }

         this.uc = null;
         this.ub = true;
      } else if (this.ub) {
         this.ub = false;
         if (!KillAuraModule.nS) {
         }
      }

      if (aHu.bki.tT > 5) {
      }

      if (aHu.bki.ae == 1) {
      }
   };

   public Flight_WatchdogPrediction2Mode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      this.tW = 0.0;
      aHu.bka.dDF = 1.0F;
      if (this.uc != null) {
         aHu.bki.uf = this.uc.getX() * 0.91F;
         aHu.bki.ug = this.uc.getY();
         aHu.bki.uh = this.uc.getZ() * 0.91F;
         this.uc = null;
      }
   }

   @Override
   public void onEnable() {
      if (this.e(SpeedModule.class).isEnabled()) {
         this.e(SpeedModule.class).setEnabled(false);
      }

      this.tW = 0.0;
      this.ua = 0;
   }
}
