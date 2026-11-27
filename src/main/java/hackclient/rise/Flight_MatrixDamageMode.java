package hackclient.rise;

public class Flight_MatrixDamageMode extends aks<FlightModule> {
   private final NumberValue Kj = new NumberValue("Timer Speed", this, 30, 1.0, 100.0, 0.1);
   private final NumberValue Kk = new NumberValue("Speed", this, 0.07, 0.0, 1.0, 0.01);
   private final BooleanValue Kl = new BooleanValue("No Speed", this, false);
   private final BooleanValue Km = new BooleanValue("Detect Damage", this, true);
   private final BooleanValue Kn = new BooleanValue("Auto Disable", this, true);
   private final NumberValue Ko = new NumberValue("Fly Ticks", this, 1000, 0.0, 1600.0, 10.0, () -> !this.Km.xq());
   private final BooleanValue Kp = new BooleanValue("Self Damage", this, true);
   private final BooleanValue Kq = new BooleanValue("New Self Damage", this, false);
   private final BooleanValue Kr = new BooleanValue("Packet", this, true);
   private final BooleanModeValue Ks = new BooleanModeValue("Motion Y", this)
      .add(new SubMode("None"))
      .add(new SubMode("Simple"))
      .add(new SubMode("Multiply"))
      .cr("None");
   private final NumberValue Kt = new NumberValue("Motion", this, -0.01, -0.3, 0.3, 0.01, () -> this.Ks.xq().getName().equals("None"));
   private float Ku;
   private float Kv;
   private int Kw;
   private int Hd;
   private int Kx;
   private boolean Ky;
   @EventLink
   public final dk<ej> Kz = var1x -> {
      if (this.Kp.xq() && aHu.bki.cxN <= 0 && this.Hd < 4) {
         var1x.setOnGround(false);
      }

      if (this.Kq.xq() && bd.cY > 3.0F) {
         var1x.setOnGround(true);
         aHu.bki.aO = true;
         aHu.bki.ug = 0.0;
         bd.cY = 0.0F;
      }
   };
   @EventLink
   public final dk<Event_ea> KA = var1x -> {
      if (this.Kp.xq() && !this.Ky && (this.Hd < 4 || !aHu.bki.aO)) {
         var1x.setSneak(false);
         var1x.setJump(false);
         var1x.setStrafe(0.0F);
         var1x.setForward(0.0F);
      }
   };
   @EventLink
   public final dk<Event_ek> KB = var1x -> {
      if (aHu.bki.cxN > 0 && !this.Ky) {
         if (aHu.bki.cxN <= 8) {
         }

         if (aHu.bki.tT >= 3) {
            this.Kx = 20 * this.Kj.xq().intValue();
            this.Ky = true;
         }
      }

      if (this.Kp.xq() && aHu.bki.cxN <= 0 && this.Hd < 4 && aHu.bki.aO) {
         aHu.bki.jump();
         this.Hd++;
      }

      if (!this.Km.xq() || this.Kw <= this.Ko.xq().intValue() && this.Ky) {
         double var2x = this.Kx > 0 ? this.Kk.xq().doubleValue() : 0.03;
         if (!this.Kl.xq()) {
            ait.strafe(var2x);
         }

         label77: {
            label76: {
               aHu.bka.dDF = this.Kj.xq().floatValue();
               String var4 = this.Ks.xq().getName();
               byte var5 = -1;
               switch (var4.hashCode()) {
                  case -1808631973:
                     if (!var4.equals("Stable")) {
                        break label77;
                     }

                     boolean var7 = true;
                     break;
                  case 2433880:
                     if (!var4.equals("None")) {
                        break label77;
                     }

                     boolean var6 = false;
                     break label76;
                  case 718473796:
                     if (!var4.equals("Multiply")) {
                        break label77;
                     }

                     var5 = 2;
                  default:
                     switch (var5) {
                        case 0:
                           break label76;
                        case 1:
                           break;
                        case 2:
                           aHu.bki.ug = aHu.bki.ug * this.Kt.xq().doubleValue();
                        default:
                           break label77;
                     }
               }

               aHu.bki.ug = this.Kt.xq().doubleValue();
               break label77;
            }

            aHu.bki.ug *= 0.039;
         }

         if (this.Kx > 0) {
            this.Kx--;
         }

         this.Kw++;
      }

      if (this.Km.xq() && this.Ky) {
         if (!this.Kn.xq()) {
            if (this.Kw >= this.Ko.xq().intValue()) {
               this.xk().toggle();
            }
         } else if (this.Kx <= 0) {
            this.xk().toggle();
         }
      }
   };

   public Flight_MatrixDamageMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.Kw = 0;
      this.Hd = 0;
      this.Kx = 0;
      this.Ky = false;
      this.Ku = aHu.bki.pn;
      this.Kv = aHu.bki.po;
   }

   @Override
   public void onDisable() {
      this.Kw = 0;
      this.Hd = 0;
      this.Kx = 0;
      this.Ky = false;
      aHu.bka.dDF = 1.0F;
      if (this.Kr.xq()) {
         ahu.n(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, aHu.bki.pn, aHu.bki.po, false));
         ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, false));
         ahu.n(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, aHu.bki.pn, aHu.bki.po, false));
      }
   }
}
