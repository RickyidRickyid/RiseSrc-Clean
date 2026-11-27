package hackclient.rise;

public class Speed_WatchdogPredictionMode extends aks<SpeedModule> {
   private final NumberValue Sl = new NumberValue("Speed", this, 1, 1, 10, 1);
   private double tW;
   private final double Sm = 0.03;
   private final double Sn = 0.053299998353843775;
   private final double So = 1.0;
   private int ua;
   private boolean ub;
   private Vector3d uc;
   @EventLink
   public final dk<ej> Sp = var0 -> {
   };
   @EventLink
   public final dk<Event_ep> Sq = var0 -> {
   };
   @EventLink
   public final dk<Event_ei> Sr = var1x -> {
      if (aHu.bki.aO && ait.isMoving() && !aHu.bki.cvU) {
         aHu.bki.jump();
      }

      if (aHu.bki.tT == 5 && aHu.bki.ae > 7) {
         this.uc = new Vector3d(aHu.bki.uf, aHu.bki.ug, aHu.bki.uh);
         aHu.bki.ug = 0.0;
         ait.stop();
      } else if (this.uc != null && aHu.bki.ae > 7 && aHu.bki.tT == 6) {
         if (Math.abs(this.uc.getX()) < 0.005) {
            this.uc.setX(0.0);
         }

         if (Math.abs(this.uc.getY()) < 0.005) {
            this.uc.setY(0.0);
         }

         if (Math.abs(this.uc.getZ()) < 0.005) {
            this.uc.setZ(0.0);
         }

         double var6 = aHu.bki.tT <= 1 ? 0.5460000157356262 : 1.0;
         aHu.bki.uf = this.uc.getX() * var6;
         aHu.bki.ug = this.uc.getY() - 0.02 * var6;
         aHu.bki.uh = this.uc.getZ() * var6;
         if (KillAuraModule.nS) {
            ait.moveFlying(0.1);
         } else {
            ait.moveFlying(0.1);
         }

         this.uc = null;
         this.ub = true;
      } else if (this.ub && aHu.bki.ae > 7 && !KillAuraModule.nS && aHu.bki.tT == 7) {
         double var2x = aHu.bki.tT <= 1 ? 0.5460000157356262 : 1.0;
         ait.moveFlying(0.06);
         this.ub = false;
      }

      if (aHu.bki.tT > 5) {
      }

      if (aHu.bki.cvU) {
         aHu.aLB.ckO.az(true);
         if ((aHu.bki.tT - 1) % 3 == 0 && aHu.bki.ae > 1) {
            this.uc = new Vector3d(aHu.bki.uf, aHu.bki.ug, aHu.bki.uh);
            aHu.bki.ug = 0.0;
            ait.stop();
         } else if (this.uc != null && aHu.bki.ae > 2) {
            if (Math.abs(this.uc.getX()) < 0.005) {
               this.uc.setX(0.0);
            }

            if (Math.abs(this.uc.getY()) < 0.005) {
               this.uc.setY(0.0);
            }

            if (Math.abs(this.uc.getZ()) < 0.005) {
               this.uc.setZ(0.0);
            }

            double var7 = aHu.bki.tT <= 1 ? 0.5460000157356262 : 1.0;
            double var4 = 1.0;
            aHu.bki.uf = this.uc.getX() * var7;
            aHu.bki.ug = (this.uc.getY() - 1.0E-14) * var4;
            aHu.bki.uh = this.uc.getZ() * var7;
            if (!KillAuraModule.nS) {
               ait.moveFlying(0.087);
            } else {
               ait.moveFlying(0.063);
            }

            this.uc = null;
            this.ub = true;
         } else if (this.ub && aHu.bki.ae > 2) {
            this.ub = false;
            if (!KillAuraModule.nS) {
               ait.moveFlying(0.086);
            } else {
               ait.moveFlying(0.063);
            }
         }
      }

      if (aHu.bki.abP == 1) {
      }
   };

   public Speed_WatchdogPredictionMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      this.tW = 0.0;
      if (aHu.aLB.ckO.RQ()) {
         aHu.aLB.ckO.az(false);
      }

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
      this.tW = 0.0;
      this.ua = 0;
   }
}
