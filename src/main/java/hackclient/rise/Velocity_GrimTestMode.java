package hackclient.rise;

import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.block.BlockWeb;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.ab;
import net.minecraft.network.play.server.t;
import net.minecraft.util.Vec3;

public final class Velocity_GrimTestMode extends aks<VelocityModule> {
   private final BooleanModeValue sK = new BooleanModeValue("Type", this)
      .add(new SubMode("Reduce"))
      .add(new SubMode("Jump Reset"))
      .add(new SubMode("Grim Full"))
      .cr("Reduce");
   private final NumberValue sL = new NumberValue("Min Attacks", this, 2, 1, 5, 1, () -> !this.u("Reduce"));
   private final NumberValue sM = new NumberValue("Max Attacks", this, 3, 1, 10, 1, () -> !this.u("Reduce"));
   private final BooleanValue sN = new BooleanValue("Delay Release", this, false, () -> !this.u("Reduce"));
   private final NumberValue sO = new NumberValue("Delay Speed Threshold", this, 0.6, 0.1, 2, 0.05, () -> !this.u("Reduce") || !this.sN.xq());
   private final NumberValue sP = new NumberValue("Delay Timeout (ms)", this, 5000, 50, 10000, 50, () -> !this.u("Reduce") || !this.sN.xq());
   private final BooleanValue sQ = new BooleanValue("Delay Logging", this, false, () -> !this.u("Reduce") || !this.sN.xq());
   private final NumberValue sR = new NumberValue("Jump Reset Tick", this, 1, 0, 9, 1, () -> !this.u("Jump Reset"));
   private final NumberValue sS = new NumberValue("Grim Level", this, 0.001, 0.001, 0.1, 0.001, () -> !this.u("Grim Full"));
   private final BooleanValue sT = new BooleanValue("Logging", this, true);
   private Entity qa;
   private boolean sU;
   private int sV;
   private double sW;
   private int sX;
   private boolean sY;
   private long sZ;
   private boolean ta;
   private int tb;
   private final Random tc = new Random();
   private final Queue<Packet<?>> td = new ConcurrentLinkedQueue<>();
   private boolean te;
   private Vec3 tf;
   private long tg;
   private boolean th;
   private boolean ti;
   @EventLink
   public final dk<Event_fj> tj = var1x -> {
      if (aHu.bki != null && aHu.bkd != null) {
         if (this.u("Grim Full")) {
            if (var1x.ds() instanceof net.minecraft.network.play.client.e var3 && var3.agH()) {
               float var4 = var3.getYaw();
               float var5 = var3.getPitch();
               if (this.h(var4) || this.h(var5)) {
                  float var6 = this.sS.xq().floatValue();
                  var4 += (float)(this.tc.nextBoolean() ? 1 : -1) * var6;
                  var5 += (float)(this.tc.nextBoolean() ? 1 : -1) * var6;
                  if (var3 instanceof net.minecraft.network.play.client.h) {
                     var1x.e(new net.minecraft.network.play.client.h(var3.agE(), var3.agF(), var3.agG(), var4, var5, var3.isOnGround()));
                  } else if (var3 instanceof net.minecraft.network.play.client.g) {
                     var1x.e(new net.minecraft.network.play.client.g(var4, var5, var3.isOnGround()));
                  }
               }
            }
         }
      }
   };
   @EventLink
   public final dk<Event_fi> tk = var1x -> {
      if (aHu.bki != null && aHu.bkd != null) {
         Packet var2x = var1x.ds();
         if (this.u("Grim Full")) {
            if (var2x instanceof t var3 && var3.getEntityID() == aHu.bki.getEntityId()) {
               var1x.cF();
               return;
            }

            if (var2x instanceof net.minecraft.network.play.server.i var16) {
               aHu.bki.setPosition(var16.getX(), var16.getY(), var16.getZ());
               aHu.bki.R(0.0, 0.0, 0.0);
               var1x.cF();
               return;
            }
         }

         if (this.u("Reduce") && this.sN.xq() && var2x instanceof net.minecraft.network.play.server.i && !this.te) {
            this.ti = true;
            this.t("Flag detected, skipping next delay.");
         }

         if (var2x instanceof ab var13 && var13.l(aHu.bkd) == aHu.bki && var13.getOpCode() == 2) {
            this.sY = true;
         }

         if (var2x instanceof t var14) {
            if (var14.getEntityID() != aHu.bki.getEntityId()) {
               return;
            }

            this.sU = true;
            KillAuraModule var4 = this.e(KillAuraModule.class);
            this.qa = var4 != null ? var4.jF : null;
            double var5 = (double)var14.ahz() / 8000.0;
            double var7 = (double)var14.ahA() / 8000.0;
            double var9 = (double)var14.ahB() / 8000.0;
            double var11 = Math.sqrt(var5 * var5 + var9 * var9);
            this.sW = var11;
            if (this.u("Reduce")) {
               if (this.sY) {
                  this.sY = false;
                  if (this.gC()) {
                     return;
                  }

                  if (System.currentTimeMillis() - this.sZ < 1000L) {
                     return;
                  }

                  if (var11 < 0.1) {
                     return;
                  }

                  if (!aHu.bki.isSprinting()) {
                     return;
                  }

                  if (this.sN.xq() && !this.ti) {
                     if (var11 >= this.sO.xq().doubleValue()) {
                        var1x.cF();
                        this.te = true;
                        this.tf = new Vec3(var5, var7, var9);
                        this.tg = System.currentTimeMillis();
                        this.t("Strong KB (speed: " + String.format("%.3f", var11) + "), delay started.");
                        return;
                     }

                     this.t("Weak KB (speed: " + String.format("%.3f", var11) + "), normal reduce.");
                  }

                  if (this.ti) {
                     this.ti = false;
                     this.t("Flagged, using normal reduce this time.");
                  }

                  this.sX = this.gB();
                  this.ta = !aHu.bki.isSprinting();
               }
            } else if (this.u("Jump Reset")) {
               this.sV = this.sR.xq().intValue();
            }
         }

         if (this.te) {
            if (var2x instanceof net.minecraft.network.play.server.an
               || var2x instanceof net.minecraft.network.play.server.at
               || var2x instanceof net.minecraft.network.play.server.c) {
               return;
            }

            if (var2x instanceof net.minecraft.network.play.server.br || var2x instanceof net.minecraft.network.play.server.a) {
               return;
            }

            if (var2x instanceof net.minecraft.network.play.server.g var15) {
               if (var15.getHealth() <= 0.0F) {
                  this.t("Player died, releasing all packets.");
                  this.s(true);
               }

               return;
            }

            if (var2x instanceof net.minecraft.network.play.server.bt
               || var2x instanceof net.minecraft.network.play.server.h
               || var2x instanceof net.minecraft.network.play.server.i) {
               this.t("Critical packet received, releasing all packets.");
               this.s(true);
               return;
            }

            this.td.add(var2x);
            var1x.cF();
         }
      }
   };
   @EventLink
   public final dk<Event_ek> tl = var1x -> {
      if (aHu.bki != null) {
         if (aHu.bki.cxN == 0) {
            this.sU = false;
            this.sW = 0.0;
         }

         if (this.sV > 0) {
            this.sV--;
         }

         if (this.te && this.tf != null) {
            net.minecraft.util.ce var2x = aHu.bkA;
            if (var2x != null && var2x.dCM instanceof EntityPlayer var3) {
               int var4 = this.gB();
               double var5 = 1.0;

               for (int var7 = 0; var7 < var4; var7++) {
                  if (aHu.bki.isSprinting()) {
                     aHu.bki.setSprinting(false);
                  }

                  aHu.bjS.a(aHu.bki, var3);
                  aHu.bki.swingItem();
                  var5 *= 0.6;
               }

               aHu.bki.R(this.tf.dDW * var5, this.tf.dDX, this.tf.dDY * var5);
               this.t("Target acquired, attacks: " + var4 + ", KB reduced to " + String.format("%.1f%%", var5 * 100.0));
               this.th = true;
            }

            if (!this.th) {
               long var8 = System.currentTimeMillis() - this.tg;
               if (var8 >= this.sP.xq().longValue()) {
                  aHu.bki.R(this.tf.dDW, this.tf.dDX, this.tf.dDY);
                  this.t("Timeout (" + var8 + "ms), applying full KB.");
                  this.th = true;
               }
            }

            if (this.th) {
               this.s(true);
            }
         }

         if (this.ti && aHu.bki.cxN == 0) {
            this.ti = false;
         }

         if (this.u("Reduce") && this.qa != null && this.sX > 0) {
            if (this.ta) {
               aHu.BG().u(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deI));
            }

            while (this.sX >= 1) {
               aHu.BG().u(new net.minecraft.network.play.client.c(this.qa, net.minecraft.network.play.client.d.dek));
               aHu.bki.swingItem();
               aHu.bki.R(aHu.bki.uf * 0.6, aHu.bki.ug, aHu.bki.uh * 0.6);
               aHu.bki.aO = false;
               this.sX--;
            }

            if (this.ta) {
               aHu.BG().u(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deJ));
               this.ta = false;
            }
         }
      }
   };
   @EventLink
   public final dk<Event_ea> tm = var1x -> {
      if (aHu.bki != null && this.u("Jump Reset") && aHu.bki.aO && this.sV == 1) {
         var1x.setJump(true);
         this.sV = 0;
         var1x.setForward(1.0F);
      }
   };

   public Velocity_GrimTestMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.sZ = System.currentTimeMillis();
   }

   @Override
   public void onDisable() {
      this.sU = false;
      this.sV = 0;
      this.qa = null;
      this.sW = 0.0;
      this.sX = 0;
      this.sY = false;
      this.ta = false;
      this.s(true);
   }

   private void s(boolean var1) {
      this.te = false;
      if (var1) {
         bm.dispatch();

         while (!this.td.isEmpty()) {
            Packet var2 = this.td.poll();
            if (var2 != null) {
               ahu.q(var2);
            }
         }
      } else {
         this.td.clear();
      }

      this.tf = null;
      this.th = false;
      this.tg = 0L;
   }

   private void t(String var1) {
      if (this.sT.xq() && this.sQ.xq()) {
         ChatUtil.d("%s", "[Delay] " + var1);
      }
   }

   private boolean h(float var1) {
      float var2 = Math.abs(var1 % 90.0F);
      return var2 < 0.01F || var2 > 89.99F;
   }

   private int gB() {
      int var1 = this.sL.xq().intValue();
      int var2 = this.sM.xq().intValue();
      if (var1 < 1) {
         var1 = 1;
      }

      if (var2 < 1) {
         var2 = 1;
      }

      if (var1 > var2) {
         int var3 = var1;
         var1 = var2;
         var2 = var3;
      }

      if (var1 == var2) {
         this.tb = var1;
         return var1;
      } else {
         this.tb = ThreadLocalRandom.current().nextInt(var1, var2 + 1);
         return this.tb;
      }
   }

   private boolean gC() {
      if (aHu.bki == null || aHu.bkd == null) {
         return false;
      } else if (aHu.bki.isInWater() || aHu.bki.isInLava()) {
         return true;
      } else if (aHu.bki.isOnLadder()) {
         return true;
      } else {
         net.minecraft.util.b var1 = aHu.bki.yY();
         return aHu.bkd.L(var1).dg() instanceof BlockWeb;
      }
   }

   private boolean u(String var1) {
      return this.sK.xq() != null && this.sK.xq().getName().equalsIgnoreCase(var1);
   }
}
