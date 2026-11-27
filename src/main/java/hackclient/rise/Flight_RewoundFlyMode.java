package hackclient.rise;

public final class Flight_RewoundFlyMode extends aks<FlightModule> {
   private static final double Jy = -1.0E-6;
   private static final double Jz = -0.04;
   private static final int JA = 40;
   private static final double JB = 3.0;
   private static final int JC = 90;
   private static final int JD = 200;
   private final NumberValue JE = new NumberValue("Speed", this, 1.2, 0.8, 2, 0.05);
   private final NumberValue JF = new NumberValue("Lift-off", this, 2.14, 1, 3, 0.01);
   private final NumberValue JG = new NumberValue("Friction", this, 159.9, 20, 400, 0.1);
   private final NumberValue JH = new NumberValue("Drop Speed", this, 4, 0.5, 8, 0.1);
   private final NumberValue JI = new NumberValue("Damage Timer", this, 1.0, 0.1, 3, 0.05);
   private final NumberValue JJ = new NumberValue("Boost Timer", this, 1.2, 0.1, 3, 0.05);
   private final NumberValue JK = new NumberValue("Boost Timer Duration (ms)", this, 1250, 50, 5000, 50);
   private final NumberValue JL = new NumberValue("Glide Timer", this, 1.0, 0.1, 3, 0.05);
   private final NumberValue JM = new NumberValue("Disabler Speed", this, 1.2, 0.2, 5, 0.05);
   private final BooleanValue JN = new BooleanValue("Vanilla Kick Bypass", this, true);
   private final BooleanValue JO = new BooleanValue("Always Boost (Test)", this, true);
   private nq JP;
   private double xw;
   private int FZ;
   private int hV;
   private int IB;
   private boolean IC;
   private int ID;
   private SpeedModule IE;
   @EventLink
   public final dk<ej> JQ = var1x -> {
      aHu.bka.dDF = switch (this.JP) {
         case JT -> this.hD();
         case JV -> this.JL.xq().floatValue();
         default -> 1.0F;
      };
      if (this.JP == nq.JT) {
         var1x.setOnGround(true);
      }
   };
   @EventLink
   public final dk<Event_fe> JR = var1x -> {
      if (this.JP == nq.JX || this.JP == nq.JW) {
         this.JP = nq.JY;
         this.IB = 0;
         cg.a("Rewound Fly", "Hover disabler active for 4.5 seconds", 3000);
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_fa> JS = var1x -> {
      this.hV++;
      this.IB++;
      switch (this.JP) {
         case JT:
            this.d(var1x);
            break;
         case JU:
            if (aHu.bki.aO) {
               this.hu();
               this.d(var1x);
            } else if (aHu.bki.gX < aHu.bki.aI - 3.0) {
               this.JP = nq.JV;
               cg.a("Rewound Fly", "Drop Fly is activated", 3000);
            }
            break;
         case JV:
            aHu.bki.ug = 0.0;
            var1x.setPosY(0.0);
            this.a(var1x, ait.isMoving() ? this.JH.xq().doubleValue() : 0.0);
            break;
         case JW:
            if (aHu.bki.ug <= 0.0) {
               this.JP = nq.JX;
               this.f(var1x);
            }
            break;
         case JX:
            this.f(var1x);
            if (this.IB > 200) {
               cg.a("Rewound Fly", "Hover disabler failed: no set-back", 3000);
               this.xk().toggle();
            }
            break;
         case JY:
            double var2x = this.JM.xq().doubleValue();
            double var4 = net.minecraft.client.settings.a.a(aHu.aLB.ckO) ? var2x / 2.0 : (net.minecraft.client.settings.a.a(aHu.aLB.ckP) ? -var2x / 2.0 : 0.0);
            aHu.bki.ug = var4;
            var1x.setPosY(var4);
            this.a(var1x, ait.isMoving() ? var2x : 0.0);
            if (this.IB >= 90) {
               cg.a("Rewound Fly", "Hover disabler ended", 2000);
               this.xk().toggle();
            }
      }
   };

   public Flight_RewoundFlyMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.xw = 0.0;
      this.FZ = 0;
      this.hV = 0;
      this.IB = 0;
      this.IC = false;
      if (!ait.isMoving()) {
         this.JP = aHu.bki.aO ? nq.JW : nq.JX;
         if (this.JP == nq.JW) {
            aHu.bki.jump();
         }

         cg.a("Rewound Fly", "Hover disabler: stay still until you are set back", 3000);
      } else if (!aHu.bki.aO) {
         this.JP = nq.JU;
         this.hC();
      } else {
         this.hu();
      }
   }

   @Override
   public void onDisable() {
      ait.stop();
      aHu.bka.dDF = 1.0F;
      if (this.IE != null) {
         this.IE.setEnabled(true);
         this.IE = null;
      }
   }

   private void hu() {
      this.JP = nq.JT;
      this.FZ = 0;
      this.hC();
      float var1 = 0.42F;
      int var2 = (int)Math.ceil((double)(ait.fallDistanceForDamage() / var1));
      ain.a(aio.aRL, (double)var1, var2, true, false);
   }

   private void d(Event_fa var1) {
      double var2 = ait.getAllowedHorizontalDistance();
      switch (this.FZ) {
         case 0:
            this.xw = var2;
            if (aHu.bki.aO && aHu.bki.ug > 0.0) {
               double var4 = ait.predictedMotion(0.0);
               aHu.bki.ug = var4;
               var1.setPosY(var4);
            }
            break;
         case 1:
            if (aHu.bki.aO) {
               aHu.bki.ug = 0.3999;
               var1.setPosY(0.3999);
               this.xw = var2 * this.JF.xq().doubleValue();
               this.IC = true;
               this.ID = this.hV;
            } else {
               this.e(var1);
            }
            break;
         case 2:
            if (this.IC || this.JO.xq()) {
               this.xw = this.JE.xq().doubleValue();
            }

            this.e(var1);
            break;
         default:
            this.e(var1);
      }

      this.FZ++;
      if (!this.JO.xq() && (!ait.isMoving() || aHu.bki.cvm)) {
         this.xw = Math.min(this.xw, var2);
      }

      if (this.JN.xq() && this.FZ > 2 && this.hV % 40 == 0) {
         aHu.bki.ug = 0.0;
         var1.setPosY(-0.04);
      }

      this.a(var1, ait.isMoving() ? Math.max(this.xw, var2) : 0.0);
   }

   private void hC() {
      SpeedModule var1 = this.e(SpeedModule.class);
      if (this.IE == null && var1 != null && var1.isEnabled()) {
         var1.setEnabled(false);
         this.IE = var1;
      }
   }

   private float hD() {
      if (!this.IC) {
         return this.FZ < 2 ? this.JI.xq().floatValue() : this.JL.xq().floatValue();
      } else {
         return (long)(this.hV - this.ID) * 50L < (long)this.JK.xq().intValue() ? this.JJ.xq().floatValue() : this.JL.xq().floatValue();
      }
   }

   private void e(Event_fa var1) {
      if (this.JO.xq()) {
         if (this.FZ >= 2) {
            this.xw = this.JE.xq().doubleValue();
         }
      } else {
         this.xw = this.xw - this.xw / this.JG.xq().doubleValue();
      }

      aHu.bki.ug = 0.0;
      var1.setPosY(-1.0E-6);
   }

   private void f(Event_fa var1) {
      aHu.bki.uf = 0.0;
      aHu.bki.ug = 0.0;
      aHu.bki.uh = 0.0;
      var1.setPosX(0.0);
      var1.setPosY(0.0);
      var1.setPosZ(0.0);
   }

   private void a(Event_fa var1, double var2) {
      double var4 = ait.direction();
      var1.setPosX(-Math.sin(var4) * var2);
      var1.setPosZ(Math.cos(var4) * var2);
   }
}
