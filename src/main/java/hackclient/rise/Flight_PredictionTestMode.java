package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;

public final class Flight_PredictionTestMode extends aks<FlightModule> {
   private static final double HT = -1.0E-6;
   private static final double HU = -0.04;
   private static final int HV = 40;
   private static final double HW = 3.0;
   private static final int HX = 90;
   private static final int HY = 200;
   private static final double HZ = 0.892;
   private static final double Ia = 5.2;
   private static final double Ib = 2.5;
   private static final double Ic = 0.41;
   private static final double Id = 1.2;
   private static final double Ie = 0.15;
   private static final double If = 0.35;
   private static final double Ig = 0.7;
   private final BooleanValue Ih = new BooleanValue("Follow Server Motion", this, false);
   private final NumberValue Ii = new NumberValue("Speed", this, 1.2, 0.8, 2, 0.05);
   private final NumberValue Ij = new NumberValue("Lift-off", this, 2.14, 1, 3, 0.01);
   private final NumberValue Ik = new NumberValue("Friction", this, 159.9, 20, 400, 0.1);
   private final NumberValue Il = new NumberValue("Drop Speed", this, 4, 0.5, 8, 0.1);
   private final NumberValue Im = new NumberValue("Damage Timer", this, 1.0, 0.1, 3, 0.05);
   private final NumberValue In = new NumberValue("Boost Timer", this, 1.0, 0.1, 3, 0.05);
   private final NumberValue Io = new NumberValue("Boost Timer Duration (ms)", this, 1250, 50, 5000, 50);
   private final NumberValue Ip = new NumberValue("Glide Timer", this, 1.0, 0.1, 3, 0.05);
   private final NumberValue Iq = new NumberValue("Disabler Speed", this, 1.2, 0.2, 5, 0.05);
   private final BooleanValue Ir = new BooleanValue("Vanilla Kick Bypass", this, false);
   private final BooleanValue Is = new BooleanValue("Always Boost (Test)", this, true);
   private final BooleanValue It = new BooleanValue("Hide Flight", this, false);
   private final NumberValue Iu = new NumberValue("Camera Smoothing", this, 0, 0, 20, 0.5);
   private final BooleanValue Iv = new BooleanValue("Predict Teleports", this, true, () -> !this.It.xq());
   private final BooleanValue Iw = new BooleanValue("Early Confirm (Test)", this, true);
   private final NumberValue Ix = new NumberValue("Early Accept Delay (ticks)", this, 1, 0, 10, 1, () -> !this.Iw.xq());
   private final BooleanValue Iy = new BooleanValue("Debug Log", this, true);
   private final NumberValue Iz = new NumberValue("Extra Lead (ms)", this, 0, -200, 400, 10, () -> !this.It.xq() || !this.Iv.xq());
   private nn IA;
   private double xw;
   private int FZ;
   private int hV;
   private int IB;
   private boolean IC;
   private int ID;
   private SpeedModule IE;
   private double IF = 0.17153846153846153;
   private double IG = 5.2;
   private boolean IH;
   private double II;
   private double IJ;
   private int IK;
   private final ahw IL = new ahw();
   private boolean IM;
   private String IN;
   private Event_fj IO;
   private int IP = -1;
   private boolean IQ;
   private float IR;
   private float IS;
   private double IT;
   private int IU;
   private double IV;
   private double IW;
   private double IX;
   private double IY;
   private double IZ;
   private double Ja;
   private int xz;
   private double Jb;
   private double Jc;
   private double Jd;
   private double Je;
   private double Jf;
   private double Jg;
   private static final String Jh = "predict-v23-delayed-accept";
   @EventLink(
      cH = -1
   )
   public final dk<Event_dz> Ji = var1x -> {
      if (this.IQ && this.IA == nn.Jr) {
         this.hv();
         var1x.cF();
      }
   };
   @EventLink(
      cH = -1
   )
   public final dk<Event_ek> Jj = var1x -> {
      this.hV++;
      this.IB++;
      this.hv();
   };
   @EventLink(
      cH = -1
   )
   public final dk<ej> Jk = var1x -> {
      aHu.bka.dDF = switch (this.IA) {
         case Jr -> this.hD();
         case Jt -> this.Ip.xq().floatValue();
         default -> 1.0F;
      };
      if (this.IA == nn.Jr) {
         if (this.IQ) {
            this.hv();
            var1x.setYaw(this.IR);
            var1x.setPitch(this.IS);
         }

         var1x.setOnGround(true);
      }
   };
   @EventLink
   public final dk<Event_eh> Jl = var1x -> {
      if (this.IA == nn.Jq) {
         this.a(
            "SERVER_MOTION pos=(%a,%a,%a) motion=(%a,%a,%a) onGround=%s", aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, aHu.bki.uf, aHu.bki.ug, aHu.bki.uh, aHu.bki.aO
         );
      } else {
         this.hz();
         if (this.Iv.xq() && aje.hI()) {
            this.hB();
         } else {
            this.a(
               "TICK no prediction: predict=%s frozen=%s hideFlight=%s player=%s frames=%d %s",
               this.Iv.xq(),
               aje.hI(),
               this.It.xq(),
               this.ht(),
               aje.wB(),
               aje.wC()
            );
            aje.tick();
            aje.ai(this.Iu.xq().doubleValue());
         }
      }
   };
   @EventLink(
      cH = -1
   )
   public final dk<Event_fj> Jm = var1x -> {
      if (this.IA == nn.Jr && var1x.ds() instanceof net.minecraft.network.play.client.e) {
         this.IO = var1x;
         this.IP = this.hV;
      }
   };
   @EventLink
   public final dk<fh> Jn = var1x -> {
      this.IQ = false;
      this.IL.aX();
      this.IM = false;
      this.IN = null;
      this.IH = false;
      this.IO = null;
      this.IP = -1;
   };
   @EventLink
   public final dk<Event_fe> Jo = var1x -> {
      if (!var1x.isCancelled()) {
         this.hv();
         double var2x = var1x.dp().contains(net.minecraft.network.play.server.j.dfD) ? aHu.bki.gW + var1x.getPosX() : var1x.getPosX();
         double var4 = var1x.dp().contains(net.minecraft.network.play.server.j.dfE) ? aHu.bki.gX + var1x.getPosY() : var1x.getPosY();
         double var6 = var1x.dp().contains(net.minecraft.network.play.server.j.dfF) ? aHu.bki.gY + var1x.getPosZ() : var1x.getPosZ();
         float var8 = var1x.dp().contains(net.minecraft.network.play.server.j.dfG) ? aHu.bki.pn + var1x.getYaw() : var1x.getYaw();
         float var9 = var1x.dp().contains(net.minecraft.network.play.server.j.dfH) ? aHu.bki.po + var1x.getPitch() : var1x.getPitch();
         if (this.IA == nn.Jq) {
            this.a(
               "SERVER_MOTION received teleport xyz=(%a,%a,%a) yaw=%a pitch=%a flags=%s; native handler applies and replies",
               var2x,
               var4,
               var6,
               var8,
               var9,
               var1x.dp()
            );
         } else {
            if (this.Iw.xq() && this.IA == nn.Jr) {
               if (var1x.dp().contains(net.minecraft.network.play.server.j.dfD)
                  || var1x.dp().contains(net.minecraft.network.play.server.j.dfE)
                  || var1x.dp().contains(net.minecraft.network.play.server.j.dfF)) {
                  this.IL.cg("relative position correction requires native handling");
               }

               ahz var10 = new ahz(var2x, var4, var6, var8, var9);
               int var11 = this.IL.vz();
               ahx var12 = this.IL.a(var10);
               int var13 = this.IL.vA() < 0 ? -1 : this.hV - this.IL.vA();
               this.a(
                  "EARLY_CONFIRM observed=%s %s flags=%s rawYaw=%a rawPitch=%a replyAge=%d pending=%d->%d",
                  var12,
                  var10,
                  var1x.dp(),
                  var1x.getYaw(),
                  var1x.getPitch(),
                  var13,
                  var11,
                  this.IL.vz()
               );
               if (var12 == ahx.aQS) {
                  this.IU = Math.max(this.IU, var13);
                  var1x.cF();
                  this.a("EARLY_CONFIRM silent match: skipped player rewind and duplicate reply");
               }

               this.hA();
            } else if (this.IA == nn.Jr) {
               this.a(
                  "NORMAL_CONFIRM target=%s flags=%s; native correction/reply before next normal movement", new ahz(var2x, var4, var6, var8, var9), var1x.dp()
               );
            }

            if (this.IQ && !var1x.isCancelled()) {
               this.IT = this.IT + Math.toRadians((double)(var8 % 360.0F - this.IR));
               this.IR = var8 % 360.0F;
               this.IS = var9;
            }

            if (aje.hI()) {
               if (this.Iv.xq()) {
                  this.d(var2x, var4, var6);
               } else {
                  this.a("TELEPORT (prediction off, view follows it) tp=(%.3f, %.3f, %.3f) player=%s", var2x, var4, var6, this.ht());
                  aje.s(var2x, var4, var6);
               }
            } else if (this.Iw.xq() && this.IA == nn.Jr) {
               this.d(var2x, var4, var6);
            } else {
               this.a(
                  "TELEPORT ignored by view: camera not frozen (hideFlight=%s) raw=(%.3f, %.3f, %.3f) flags=%s player=%s",
                  this.It.xq(),
                  var1x.getPosX(),
                  var1x.getPosY(),
                  var1x.getPosZ(),
                  var1x.dp(),
                  this.ht()
               );
            }

            if (this.IA == nn.Jv || this.IA == nn.Ju) {
               this.IA = nn.Jw;
               this.IB = 0;
               cg.a("Rewound Fly", "Hover disabler active for 4.5 seconds", 3000);
            }
         }
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_fa> Jp = var1x -> {
      this.hv();
      this.IV = aHu.bki.gW;
      this.IW = aHu.bki.gX;
      this.IX = aHu.bki.gY;
      switch (this.IA) {
         case Jq:
         default:
            break;
         case Jr:
            this.d(var1x);
            break;
         case Js:
            if (aHu.bki.aO) {
               this.hu();
               this.d(var1x);
            } else if (aHu.bki.gX < aHu.bki.aI - 3.0) {
               this.IA = nn.Jt;
               cg.a("Rewound Fly", "Drop Fly is activated", 3000);
            }
            break;
         case Jt:
            aHu.bki.ug = 0.0;
            var1x.setPosY(0.0);
            this.a(var1x, ait.isMoving() ? this.Il.xq().doubleValue() : 0.0);
            break;
         case Ju:
            if (aHu.bki.ug <= 0.0) {
               this.IA = nn.Jv;
               this.f(var1x);
            }
            break;
         case Jv:
            this.f(var1x);
            if (this.IB > 200) {
               cg.a("Rewound Fly", "Hover disabler failed: no set-back", 3000);
               this.xk().toggle();
            }
            break;
         case Jw:
            double var2x = this.Iq.xq().doubleValue();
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

   public Flight_PredictionTestMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   private void a(String var1, Object... var2) {
      if (this.Iy.xq()) {
         System.out.println("[PTF] " + System.currentTimeMillis() + " t=" + this.hV + " " + this.IA + " " + String.format(var1, var2));
      }
   }

   private double hs() {
      return Math.max(0.0, this.IG - 1.2);
   }

   private String ht() {
      return String.format("(%.3f, %.3f, %.3f)", aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);
   }

   @Override
   public void onEnable() {
      this.xw = 0.0;
      this.FZ = 0;
      this.hV = 0;
      this.IB = 0;
      this.IC = false;
      this.IH = false;
      this.IL.aX();
      this.IM = false;
      this.IN = null;
      this.IO = null;
      this.IP = -1;
      this.IQ = false;
      this.IU = 0;
      this.a(
         "ENABLE build=%s player=%s onGround=%s moving=%s | serverMotion=%s hideFlight=%s predict=%s earlyConfirm=%s delayTicks=%d ahead=%.0fms smoothing=%.1f speed=%.2f | carried rate=%.4f b/tick interval=%.2f ticks",
         "predict-v23-delayed-accept",
         this.ht(),
         aHu.bki.aO,
         ait.isMoving(),
         this.Ih.xq(),
         this.It.xq(),
         this.Iv.xq(),
         this.Iw.xq(),
         this.Ix.xq().intValue(),
         this.Iz.xq().doubleValue(),
         this.Iu.xq().doubleValue(),
         this.Ii.xq().doubleValue(),
         this.IF,
         this.IG
      );
      if (this.Ih.xq()) {
         this.IA = nn.Jq;
         aje.qp();
         aHu.bka.dDF = 1.0F;
         this.hC();
         this.a("SERVER_MOTION active: native XYZ position, velocity, friction and gravity; no damage sequence or speculative replies");
      } else {
         if (!ait.isMoving()) {
            this.IA = aHu.bki.aO ? nn.Ju : nn.Jv;
            if (this.IA == nn.Ju) {
               aHu.bki.jump();
            }

            cg.a("Rewound Fly", "Hover disabler: stay still until you are set back", 3000);
         } else if (!aHu.bki.aO) {
            this.IA = nn.Js;
            this.hC();
         } else {
            this.hu();
         }
      }
   }

   @Override
   public void onDisable() {
      this.a(
         "DISABLE player=%s view=(%.3f, %.3f, %.3f) anchor=(%.3f, %.3f, %.3f) hadTeleport=%s rate=%.4f interval=%.2f frozen=%s",
         this.ht(),
         this.Je,
         this.Jf,
         this.Jg,
         this.Jb,
         this.Jc,
         this.Jd,
         this.IH,
         this.IF,
         this.IG,
         aje.hI()
      );
      aje.qp();
      this.IQ = false;
      this.IL.aX();
      this.IO = null;
      if (this.IA != nn.Jq) {
         ait.stop();
      }

      aHu.bka.dDF = 1.0F;
      if (this.IE != null) {
         this.IE.setEnabled(true);
         this.IE = null;
      }
   }

   private void hu() {
      this.IA = nn.Jr;
      this.FZ = 0;
      this.hC();
      this.IR = aHu.bki.pn % 360.0F;
      this.IS = aHu.bki.po;
      this.IT = ait.direction(this.IR, (double)aHu.bki.cyp, (double)aHu.bki.cyo);
      this.IQ = true;
      this.hv();
      this.IU = Math.max(1, (int)Math.ceil(this.IG));
      this.IF = 0.892 / this.IG;
      this.IK = this.hV;
      this.II = aHu.bki.gW;
      this.IJ = aHu.bki.gY;
      this.xz = this.hV;
      this.IL.aX();
      this.IM = false;
      this.IN = null;
      this.Jb = this.Je = aHu.bki.gW;
      this.Jc = this.Jf = aHu.bki.gX;
      this.Jd = this.Jg = aHu.bki.gY;
      if (this.It.xq()) {
         aje.ai(this.Iu.xq().doubleValue());
         aje.x(aHu.bki);
      }

      this.a("START_FLY player=%s frozen=%s (hideFlight=%s)", this.ht(), aje.hI(), this.It.xq());
      this.a("ROTATION_LOCK yaw=%a pitch=%a direction=%a; mouse rotation disabled until flight ends", this.IR, this.IS, this.IT);
      float var1 = 0.42F;
      int var2 = (int)Math.ceil((double)(ait.fallDistanceForDamage() / var1));
      ain.a(aio.aRL, (double)var1, var2, true, false);
   }

   private void hv() {
      if (this.IQ && this.IA == nn.Jr) {
         aHu.bki.pn = aHu.bki.cvh = this.IR;
         aHu.bki.po = aHu.bki.cvj = this.IS;
         aHu.bki.pr = aHu.bki.ps = this.IR;
         aHu.bki.pp = aHu.bki.cya = this.IR;
         aHu.bki.cxY = aHu.bki.cxZ = this.IR;
         aHu.bki.pq = this.IS;
      }
   }

   private double hw() {
      return this.IQ && this.IA == nn.Jr ? this.IT : ait.direction();
   }

   private boolean hx() {
      if (!this.Iw.xq()) {
         this.IL.aX();
         this.IM = false;
         this.IN = null;
         return false;
      } else if (this.IA != nn.Jr) {
         return false;
      } else {
         if (ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_8)) {
            this.IL.cg("early replies require the 1.8 acknowledgement path");
         } else if (bc.cR || !bc.cQ.isEmpty() || bm.enabled) {
            this.IL.cg("packet delay component active: blink=" + bc.cR + " queued=" + bc.cQ.size() + " pingSpoof=" + bm.enabled);
         } else if (!ait.isMoving() || aHu.bki.cvm) {
            this.IL.cg("movement stopped or collided");
         }

         this.hA();
         return this.IL.vB() == null;
      }
   }

   private int hy() {
      this.IU = Math.max(this.IU, (int)Math.ceil(this.IG));
      return Math.max(1, (int)Math.ceil((double)this.IU * 2.5));
   }

   private void hz() {
      if (this.hx()) {
         int var1 = this.hy();
         if (this.IO != null && this.IP == this.hV && !this.IO.isCancelled() && this.IO.ds() instanceof net.minecraft.network.play.client.e var2 && var2.den) {
            ahz var10 = new ahz(this.IV, this.IW, this.IX, aHu.bki.pn, aHu.bki.po);
            ahz var4 = new ahz(var2.x, var2.y, var2.z, aHu.bki.pn, aHu.bki.po);
            ahz var5 = new ahz(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, aHu.bki.pn, aHu.bki.po);
            if (!var4.c(var5)) {
               this.IL.cg("another module changed outgoing movement coordinates");
            }

            if (var2.nU
               && (Float.floatToRawIntBits(var2.gZ) != Float.floatToRawIntBits(this.IR) || Float.floatToRawIntBits(var2.ha) != Float.floatToRawIntBits(this.IS))
               )
             {
               this.IL.cg("another module changed outgoing locked rotation");
            }

            int var6 = Math.max(3, this.IU + 2);
            if (!this.IL.vv()) {
               ahz var7 = this.IL.a(this.hV, var1, var6, this.Ix.xq().intValue(), var10, var4);
               if (var7 != null) {
                  this.a(
                     "EARLY_CONFIRM PLAN start=%s move=%s ground=%s target=%s moveTick=%d acceptTick=%d; normal fly continues while waiting",
                     var10,
                     var4,
                     var2.aO,
                     var7,
                     this.hV,
                     this.IL.vx()
                  );
               }
            }

            int var11 = this.IL.vw();
            int var8 = this.IL.vx();
            ahz var9 = this.IL.o(this.hV, var1);
            if (var9 != null) {
               aHu.bki.uf = aHu.bki.ug = aHu.bki.uh = 0.0;
               aHu.bki.a(var9.aQY, var9.aQZ, var9.aRa, var9.aRb, var9.aRc);
               ahu.n(var9.vD());
               this.a(
                  "EARLY_CONFIRM ACCEPT moveTick=%d acceptTick=%d reply=%s replyGround=false pending=%d; tick ends at target",
                  var11,
                  this.hV,
                  var9,
                  this.IL.vz()
               );
            } else if (this.IL.vv()) {
               this.a("EARLY_CONFIRM WAIT moveTick=%d acceptTick=%d normalMove=%s ground=%s; normal movement dispatched, no rebase", var11, var8, var4, var2.aO);
            }

            this.hA();
         } else {
            this.IL.cg("normal movement was not dispatched this tick");
            this.hA();
         }
      }
   }

   private void hA() {
      if (!this.IM && this.IL.vB() != null) {
         this.a("EARLY_CONFIRM stopped for this flight: %s; normal teleports/replies resume", this.IL.vB());
         this.IM = true;
      }

      String var1 = this.IL.vy();
      if (this.IL.vB() == null && var1 != null && !var1.equals(this.IN)) {
         this.a("EARLY_CONFIRM waiting: %s; pending=%d; normal movement continues, no new speculative replies", var1, this.IL.vz());
      } else if (var1 == null && this.IN != null && this.IL.vB() == null) {
         this.a("EARLY_CONFIRM resynced from real correction; learning a fresh vector");
      }

      this.IN = var1;
   }

   private void hB() {
      boolean var1 = ait.isMoving();
      boolean var2 = (double)(this.hV - this.xz) > this.IG * 2.5;
      boolean var3 = this.IA == nn.Jr && var1 && !var2;
      double var4 = this.Je;
      double var6 = this.Jg;
      if (var3 && !this.IH && Math.hypot(this.Jb - this.II, this.Jd - this.IJ) >= 0.41) {
         var3 = false;
      }

      if (var3) {
         double var8 = this.hw();
         double var10 = -Math.sin(var8) * this.IF;
         double var12 = Math.cos(var8) * this.IF;
         this.Jb += var10;
         this.Jd += var12;
         this.Je += var10;
         this.Jg += var12;
      }

      double var14 = this.Iu.xq().doubleValue();
      double var15 = var14 <= 0.0 ? 1.0 : 1.0 - Math.exp(-var14 / 20.0);
      this.Je = this.Je + (this.Jb - this.Je) * var15;
      this.Jf = this.Jf + (this.Jc - this.Jf) * var15;
      this.Jg = this.Jg + (this.Jd - this.Jg) * var15;
      aje.ai(0.0);
      aje.tick();
      aje.s(this.Je, this.Jf, this.Jg);
      this.a(
         "TICK advancing=%s (moving=%s overdue=%s sinceTp=%d) dir=%.1f rate=%.4f | view=(%.3f, %.3f, %.3f) moved=%.4f | anchor=(%.3f, %.3f, %.3f) viewBehindAnchor=%.4f | player=%s | hasTp=%s frames=%d %s",
         var3,
         var1,
         var2,
         this.hV - this.xz,
         Math.toDegrees(this.hw()),
         this.IF,
         this.Je,
         this.Jf,
         this.Jg,
         Math.hypot(this.Je - var4, this.Jg - var6),
         this.Jb,
         this.Jc,
         this.Jd,
         Math.hypot(this.Jb - this.Je, this.Jd - this.Jg),
         this.ht(),
         this.IH,
         aje.wB(),
         aje.wC()
      );
   }

   private void d(double var1, double var3, double var5) {
      double var7 = this.Jb;
      double var9 = this.Jc;
      double var11 = this.Jd;
      double var13 = this.IF;
      int var15 = this.hV - this.xz;
      double var16 = this.IH ? Math.hypot(var1 - this.IY, var5 - this.Ja) : -1.0;
      boolean var18 = !this.IH;
      if (var18) {
         this.IG = Math.max(1.5, (double)(this.hV - this.IK) + 1.2);
         this.IF = 0.892 / this.IG;
      } else {
         int var19 = this.hV - this.xz;
         if (var19 > 0 && var19 <= 40) {
            double var20 = Math.hypot(var1 - this.IY, var5 - this.Ja) / (double)var19;
            this.IF = this.IF + (var20 - this.IF) * 0.15;
            this.IG = this.IG + ((double)var19 - this.IG) * 0.15;
         }
      }

      this.IH = true;
      this.IY = var1;
      this.IZ = var3;
      this.Ja = var5;
      this.xz = this.hV;
      double var34 = this.IA == nn.Jr && ait.isMoving() ? this.IF * Math.max(0.0, this.hs() / 2.0 + this.Iz.xq().doubleValue() / 50.0) : 0.0;
      double var21 = this.hw();
      double var23 = var1 - Math.sin(var21) * var34;
      double var25 = var5 + Math.cos(var21) * var34;
      boolean var27 = var18 || Math.hypot(var23 - this.Jb, var25 - this.Jd) > 0.7;
      double var28 = var27 ? 1.0 : 0.35;
      this.Jb = this.Jb + (var23 - this.Jb) * var28;
      this.Jd = this.Jd + (var25 - this.Jd) * var28;
      this.Jc = var3;
      double var30 = -Math.sin(var21);
      double var32 = Math.cos(var21);
      this.a(
         "TELEPORT%s tp=(%.3f, %.3f, %.3f) sinceLast=%d ticks step=%.3f | viewAhead=%.3f anchorAhead=%.3f viewY-tpY=%.3f | lead=%.3f correction=%.3f | rate %.4f -> %.4f interval=%.2f | player=%s",
         var18 ? " (first)" : "",
         var1,
         var3,
         var5,
         var15,
         var16,
         (this.Je - var1) * var30 + (this.Jg - var5) * var32,
         (var7 - var1) * var30 + (var11 - var5) * var32,
         this.Jf - var3,
         var34,
         Math.sqrt(Math.pow(this.Jb - var7, 2.0) + Math.pow(this.Jc - var9, 2.0) + Math.pow(this.Jd - var11, 2.0)),
         var13,
         this.IF,
         this.IG,
         this.ht()
      );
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
               this.xw = var2 * this.Ij.xq().doubleValue();
               this.IC = true;
               this.ID = this.hV;
            } else {
               this.e(var1);
            }
            break;
         case 2:
            if (this.IC || this.Is.xq()) {
               this.xw = this.Ii.xq().doubleValue();
            }

            this.e(var1);
            break;
         default:
            this.e(var1);
      }

      this.FZ++;
      if (!this.Is.xq() && (!ait.isMoving() || aHu.bki.cvm)) {
         this.xw = Math.min(this.xw, var2);
      }

      if (this.Ir.xq() && this.FZ > 2 && this.hV % 40 == 0) {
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
         return this.FZ < 2 ? this.Im.xq().floatValue() : this.Ip.xq().floatValue();
      } else {
         return (long)(this.hV - this.ID) * 50L < (long)this.Io.xq().intValue() ? this.In.xq().floatValue() : this.Ip.xq().floatValue();
      }
   }

   private void e(Event_fa var1) {
      if (this.Is.xq()) {
         if (this.FZ >= 2) {
            this.xw = this.Ii.xq().doubleValue();
         }
      } else {
         this.xw = this.xw - this.xw / this.Ik.xq().doubleValue();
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
      double var4 = this.hw();
      var1.setPosX(-Math.sin(var4) * var2);
      var1.setPosZ(Math.cos(var4) * var2);
   }
}
