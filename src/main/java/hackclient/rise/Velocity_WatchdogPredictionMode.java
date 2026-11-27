package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;
import net.minecraft.network.play.server.v;
import net.minecraft.network.play.server.z;

public class Velocity_WatchdogPredictionMode extends aks<VelocityModule> {
   public final NumberValue vA = new NumberValue("Velocity to let through", this, 0.3, 0, 0.6, 0.01);
   private final BooleanValue vB = new BooleanValue("Prevent Ghosting", this, true);
   public static boolean dj = false;
   public static boolean tv;
   private int tT;
   private final ArrayList<Packet<?>> vC = new ArrayList<>();
   private float ud;
   private double vD;
   private double vE;
   private boolean gD;
   private int dE;
   @EventLink(
      cH = 2
   )
   public final dk<Event_fi> vF = var1x -> {
      if (!tv && (!this.e(LongJumpModule.class).isEnabled() || aHu.bki.tT >= 29) && !this.e(FlightModule.class).isEnabled() && aHu.bki.aUE >= 50) {
         Packet var10000 = var1x.ds();
         Objects.requireNonNull(var10000);
         Object var2x = var10000;
         switch (var2x) {
            case t var4:
               if (var4.getEntityID() == aHu.bki.getEntityId() && !var1x.isCancelled()) {
                  if (var4.getEntityID() == aHu.bki.getEntityId() && var4.dgi > 0 || aHu.bki.ae <= 14 || aHu.bki.cuV <= 1) {
                     this.gD = true;
                  }

                  if (!aHu.bki.aO && aHu.bki.abP > 4) {
                     dj = true;
                     double var11 = (double)var4.ahz() / 8000.0;
                     double var12 = (double)var4.ahB() / 8000.0;
                     this.ud = (float)Math.toDegrees(Math.atan2(var12, var11));
                     if (this.ud < -180.0F) {
                        this.ud += 360.0F;
                     }

                     if (this.ud > 180.0F) {
                        this.ud -= 360.0F;
                     }

                     this.vC.add(var4);
                     var1x.cF();
                     this.vD = var11;
                     this.vE = var12;
                  }
               }
               break;
            case net.minecraft.network.play.server.bc var5:
               if (dj) {
                  var1x.cF();
                  this.vC.add(var5);
               }
               break;
            case net.minecraft.network.play.server.a var6:
               if (dj) {
                  var1x.cF();
                  this.vC.add(var6);
               }
               break;
            case z var7:
               break;
            case v var13:
               break;
            default:
               if (var1x.ds() instanceof net.minecraft.network.play.server.bn
                  || var1x.ds() instanceof net.minecraft.network.play.server.bo
                  || var1x.ds() instanceof net.minecraft.network.play.server.bq
                  || var1x.ds() instanceof net.minecraft.network.play.server.br) {
                  return;
               }

               Packet var9 = var1x.ds();
               String var10 = var9.getClass().getName();
               if (dj && var10.startsWith("net.minecraft.network.play.server.")) {
                  var1x.cF();
                  this.vC.add(var9);
               }
         }
      }
   };
   @EventLink
   public final dk<Event_ek> vG = var0 -> {
      if (dj) {
      }

      if (bm.enabled) {
         dj = true;
      }

      List var1x = bv.f(7.0);
      if (!var1x.isEmpty()) {
         ;
      }
   };
   @EventLink
   public final dk<Event_ek> vH = var1x -> {
      if (dj && aHu.bki.aO) {
      }

      if (this.e(KillAuraModule.class).lX.xq().getName().equals("Watchdog 1.8")
         && !ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_13)
         && bi.dx != null
         && bi.dx.contains("hypixel")
         && aHu.bki.aUE % 5 == 0) {
         ChatUtil.b("don't use this velocity with this autoblock instead use legit or any other mode");
      }

      if (dj || aHu.bki.abP == 1) {
         float var2x = aHu.bki.pn % 360.0F;
         if (var2x < -180.0F) {
            var2x += 360.0F;
         }

         if (var2x > 180.0F) {
            var2x -= 360.0F;
         }

         float var3 = Math.abs(var2x - this.ud);
         float var4 = 15.0F;
         if (!aHu.bki.aO && (!(Math.random() > 0.98) || !this.vB.xq())) {
            if (var3 <= var4 || var3 >= 360.0F - var4) {
               tv = true;
               dj = false;
               this.vC.stream().filter(var0 -> !(var0 instanceof net.minecraft.network.status.server.b)).forEach(ahu::q);
               this.vC.clear();
               tv = false;
               this.tT = 0;
            } else if (aHu.bki.tT > 13) {
               tv = true;
               dj = false;
               this.vC.stream().filter(var0 -> !(var0 instanceof net.minecraft.network.status.server.b)).forEach(ahu::q);
               this.vC.clear();
               tv = false;
            }
         } else {
            if (aHu.bki.tT > 3 && aHu.aLB.ckO.RQ() && this.vB.xq() && Math.hypot(aHu.bki.cvP, aHu.bki.cvR) < this.vA.xq().doubleValue()) {
            }

            tv = true;
            dj = false;
            this.vC.stream().filter(var0 -> !(var0 instanceof net.minecraft.network.status.server.b)).forEach(ahu::q);
            this.vC.clear();
            tv = false;
         }
      }
   };
   @EventLink
   public final dk<Event_ee> vI = var1x -> this.dE++;
   @EventLink
   public final dk<Event_ea> vJ = var1x -> {
      if (this.gD) {
         if (!ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_12_1) || !aHu.bki.cyn) {
            var1x.setJump(true);
         }

         this.gD = false;
      }

      if (dj || tv) {
         this.gD = false;
      }

      if (!dj && tv) {
      }
   };

   public Velocity_WatchdogPredictionMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }
}
