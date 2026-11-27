package hackclient.rise;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.aa;
import net.minecraft.network.play.server.t;
import net.minecraft.network.play.server.v;
import net.minecraft.network.play.server.w;
import net.minecraft.network.play.server.x;
import net.minecraft.network.play.server.y;
import net.minecraft.network.play.server.z;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public final class Velocity_WatchdogMode extends aks<VelocityModule> {
   private long ve = -1L;
   boolean vf = false;
   boolean vh = false;
   public final BooleanValue vS = new BooleanValue("Stack", this, true);
   boolean vj;
   public final BooleanValue vT = new BooleanValue("Ping Spoof", this, true);
   public final BooleanValue vU = new BooleanValue("Always Cancel Vertical", this, false);
   public final BooleanValue vV = new BooleanValue("Watchdog Backtrack", this, false);
   public final BooleanValue vW = new BooleanValue("Damage Boost (not for hypixel)", this, false);
   private final NumberValue vX = new NumberValue("Damage Boost Speed", this, 1, 1, 10, 0.01);
   public static boolean dj;
   public static boolean tv;
   public static boolean vs;
   private Vec3 pW = new Vec3(0.0, 0.0, 0.0);
   public Entity qa;
   private int sI;
   private final ArrayList<Packet<?>> vY = new ArrayList<>();
   @EventLink
   public final dk<Event_fi> vZ = var1x -> {
      if (!tv
         && !this.e(LongJumpModule.class).isEnabled()
         && !this.e(FlightModule.class).isEnabled()
         && (
            !this.e(JesusModule.class).isEnabled()
               || !this.e(JesusModule.class).DC.xq().getName().equals("Watchdog Dolphin 1.18+")
               || Jesus_WatchdogDolphin118Mode.MK >= 30
         )) {
         Packet var10000 = var1x.ds();
         Objects.requireNonNull(var10000);
         Object var2x = var10000;
         switch (var2x) {
            case t var4:
               if (var4.getEntityID() == aHu.bki.getEntityId()
                  && !aiv.we()
                  && (
                     aHu.bki.cuV <= 0
                        || !this.vU.xq()
                        || this.e(SpeedModule.class).isEnabled()
                        || aHu.bki.cyn
                        || aHu.aLB.ckO.RQ()
                        || this.vj
                        || !((double)var4.ahA() / 8000.0 > 0.08)
                        || aHu.bki.abP <= 11
                  )) {
                  if (this.vS.xq() && this.sI < 1 && !aHu.bki.aO && Math.random() < 0.73 && aHu.bki.tT <= 13
                     || aHu.bki.cvU
                     || this.e(ScaffoldModule.class).isEnabled()
                        && (
                           aHu.bki.tT <= 3
                              || !ait.isMoving()
                              || !this.e(SpeedModule.class).isEnabled()
                              || !Speed_WatchdogMode.Ua
                              || !(
                                 Math.hypot(ait.predictedMotion((double)var4.ahz() / 8000.0, 1), ait.predictedMotion((double)var4.ahB() / 8000.0, 1))
                                    > ait.speed()
                              )
                        )) {
                     this.sI++;
                     vs = true;
                     var1x.cF();
                     vs = false;
                  }

                  if (var1x.isCancelled()
                     || this.e(ScaffoldModule.class).isEnabled()
                     || aHu.bki.tT > 11
                     || aHu.bki.aO && (!aHu.bki.aO || ait.isMoving())
                     || (double)var4.ahA() / 8000.0 < 0.08 && !this.e(SpeedModule.class).isEnabled() && !this.e(LongJumpModule.class).isEnabled()
                     || !this.e(ScaffoldModule.class).isEnabled()
                        && aHu.bki.tT > 3
                        && ait.isMoving()
                        && this.e(SpeedModule.class).isEnabled()
                        && Speed_WatchdogMode.Ua
                        && Math.hypot((double)var4.ahz() / 8000.0, (double)var4.ahB() / 8000.0) > ait.speed()) {
                     if (!var1x.isCancelled()) {
                        if (Speed_WatchdogMode.Ua) {
                        }

                        if (!this.e(ScaffoldModule.class).isEnabled()) {
                           aHu.bki.ug = (double)var4.ahA() / 8000.0;
                        }

                        if (!this.e(SpeedModule.class).isEnabled()) {
                           var1x.cF();
                        }
                     }
                  } else {
                     this.sI = 0;
                     dj = true;
                     this.vY.add(var4);
                     var1x.cF();
                  }
               } else if (!var1x.isCancelled() && aiv.we()) {
                  var1x.cF();
               } else if (!var1x.isCancelled() && var4.getEntityID() == aHu.bki.getEntityId() && !this.e(LongJumpModule.class).isEnabled()) {
                  var4.dgi *= 0;
                  aHu.bki.uf *= 0.9;
                  aHu.bki.uh *= 0.9;
                  var1x.e(var4);
               }
               break;
            case net.minecraft.network.play.server.bc var5:
               if (dj && this.vT.xq()) {
                  this.vY.add(var5);
                  var1x.cF();
               }
               break;
            case net.minecraft.network.play.server.a var6:
               if (dj && this.vT.xq()) {
                  var1x.cF();
               }
               break;
            case x var7:
               if ((this.vf || dj) && this.vV.xq() && !this.vh) {
                  this.vY.add(var7);
                  var1x.cF();
               }
               break;
            case w var8:
               if ((this.vf || dj) && this.vV.xq() && !this.vh) {
                  this.vY.add(var8);
                  var1x.cF();
               }
               break;
            case y var9:
               if ((this.vf || dj) && this.vV.xq() && !this.vh) {
                  this.vY.add(var9);
                  var1x.cF();
               }
               break;
            case aa var10:
               if ((this.vf || dj) && this.vV.xq() && !this.vh) {
                  this.vY.add(var10);
                  var1x.cF();
               }
               break;
         
            default:
               break;
         }

         var var11 = bv.f(12.0);
         var11.sort(Comparator.comparingDouble(var0 -> (double)var0.cxN));
         if (var11.isEmpty()) {
            this.qa = null;
            if (this.vV.xq()) {
               tv = true;
               this.vY.stream().filter(this::f).forEach(ahu::q);
               this.vY.clear();
               tv = false;
               this.vf = false;
               this.vh = false;
            }
         } else {
            Entity var12 = (Entity)var11.get(0);
            if (this.vV.xq()) {
               if (var12 != this.qa) {
                  this.qa = var12;
                  this.pW.dDW = var12.gW;
                  this.pW.dDX = var12.gX;
                  this.pW.dDY = var12.gY;
               }

               Vec3 var13 = aHu.bki.aQ(1.0F);
               Vec3 var14 = new Vec3(this.pW.dDW, this.pW.dDX, this.pW.dDY);
               double var15 = var13.x(var14);
               if ((!(var15 > 4.5) || !dj) && (aHu.bki.tT <= 9 || !dj)) {
                  if (dj) {
                     this.vh = false;
                  }
               } else {
                  this.vh = true;
               }

               this.vf = var15 < 4.5;
               if (aHu.bki.cxK && var15 > 3.1 && var15 < 4.5 && this.e(KillAuraModule.class).isEnabled()) {
               }

               if (this.vf) {
                  if (this.ve == -1L) {
                     this.ve = System.currentTimeMillis();
                  }

                  if (System.currentTimeMillis() - this.ve >= Math.round(Math.random() * 150.0) + 100L) {
                     tv = true;
                     this.vY.stream().filter(this::f).forEach(ahu::q);
                     this.vY.clear();
                     tv = false;
                     this.vf = false;
                     this.ve = -1L;
                  }
               } else {
                  this.ve = -1L;
               }

               if (this.vh && dj) {
                  this.vf = false;
                  tv = true;
                  this.vY.stream().filter(this::f).forEach(ahu::q);
                  this.vY.clear();
                  tv = false;
               }

               if (aHu.bki.aUE < 100) {
                  this.vf = false;
                  tv = true;
                  this.vY.stream().filter(this::f).forEach(ahu::q);
                  this.vY.clear();
                  tv = false;
               }

               if (aHu.bki.cxN == 9) {
                  this.vf = false;
                  tv = true;
                  this.vY.stream().filter(this::f).forEach(ahu::q);
                  this.vY.clear();
                  tv = false;
               }

               if (var15 < 2.5) {
                  this.vf = false;
                  tv = true;
                  this.vY.stream().filter(this::f).forEach(ahu::q);
                  this.vY.clear();
                  tv = false;
               }

               if (var15 > 4.5) {
                  this.vf = false;
                  tv = true;
                  this.vY.stream().filter(this::f).forEach(ahu::q);
                  this.vY.clear();
                  tv = false;
               }

               Packet var16 = var1x.ds();
               if (var16 instanceof v var17) {
                  if (var17.cuU == this.qa.getEntityId()) {
                     this.pW.dDW = this.pW.dDW + (double)var17.ahD() / 32.0;
                     this.pW.dDX = this.pW.dDX + (double)var17.ahE() / 32.0;
                     this.pW.dDY = this.pW.dDY + (double)var17.ahF() / 32.0;
                  }
               } else if (var16 instanceof z var18 && var18.getEntityId() == this.qa.getEntityId()) {
                  this.pW = new Vec3((double)var18.xf() / 32.0, (double)var18.xg() / 32.0, (double)var18.xj() / 32.0);
               }
            }
         }
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ee> wa = var0 -> {
   };
   @EventLink(
      cH = 4
   )
   public final dk<ej> wb = var1x -> {
      if (Math.abs(aHu.bki.gX - (double)Math.round(aHu.bki.gX)) > 0.01 && aHu.bki.aO) {
         this.vj = true;
      } else {
         this.vj = false;
      }

      if (aHu.bki.ae == 1 && ait.isMoving() && (Math.abs(aHu.bki.gX - Math.floor(aHu.bki.gX)) < 0.03 || aHu.bki.ug < 0.0) && this.vU.xq()) {
         ait.strafe();
      } else if (aHu.bki.ae == 1 && (Math.abs(aHu.bki.gX - Math.floor(aHu.bki.gX)) < 0.03 || aHu.bki.ug < 0.0) && this.vU.xq()) {
         aHu.bki.uf *= -1.0;
         aHu.bki.uh *= -1.0;
      }

      if (this.vU.xq() && aHu.bki.ae < 5 && aHu.bki.aO) {
         aHu.bki.cvk = true;
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ek> wc = var1x -> {
      if (this.vf && !dj && this.vV.xq()) {
         bm.a(50, true, false, false, false, false, false);
      }

      if (BreakerModule.ir && dj) {
         dj = false;
         tv = true;
         Vector2d var2x = new Vector2d(aHu.bki.uf, aHu.bki.uh);
         double var3 = aHu.bki.ug;
         this.vY.forEach(ahu::q);
         this.vY.clear();
         aHu.bki.ug = var3;
         aHu.bki.uf = var2x.getX();
         aHu.bki.uh = var2x.getY();
         tv = false;
      }

      if (aHu.bki.aO && dj && !this.e(SpeedModule.class).isEnabled()) {
         dj = false;
         tv = true;
         this.vh = false;
         bm.dispatch();
         Vector2d var7 = new Vector2d(aHu.bki.uf, aHu.bki.uh);
         double var8 = aHu.bki.ug;
         this.vY.forEach(ahu::q);
         this.vY.clear();
         aHu.bki.jump();
         aHu.bki.uf = var7.getX();
         aHu.bki.uh = var7.getY();
         if (aHu.bki.cyn) {
            float var5 = aHu.bki.pr * (float) (Math.PI / 180.0);
            net.minecraft.client.d var6 = net.minecraft.client.d.BL();
            if (var6.bki.bob) {
               var5 = (float)(ait.direction() * (180.0 / Math.PI));
               var5 *= (float) (Math.PI / 180.0);
            }

            var6.bki.uf = var6.bki.uf - (double)(net.minecraft.util.bt.bx(var5) * 0.2F);
            var6.bki.uh = var6.bki.uh + (double)(net.minecraft.util.bt.bB(var5) * 0.2F);
         }

         tv = false;
      }
   };
   @EventLink(
      cH = 2
   )
   public final dk<Event_ee> wd = var1x -> {
      if (aHu.bki.aO && dj && this.e(SpeedModule.class).isEnabled()) {
         dj = false;
         tv = true;
         this.vh = false;
         bm.dispatch();
         Vector2d var2x = new Vector2d(aHu.bki.uf, aHu.bki.uh);
         this.vY.forEach(ahu::q);
         this.vY.clear();
         aHu.bki.uf = var2x.getX();
         aHu.bki.uh = var2x.getY();
         tv = false;
      }
   };
   @EventLink(
      cH = 2
   )
   public final dk<Event_ei> we = var1x -> {
      if (aHu.bki.tT > 12 && dj) {
         dj = false;
         tv = true;
         Vector2d var2x = new Vector2d(aHu.bki.uf, aHu.bki.uh);
         bm.dispatch();
         this.vY.forEach(ahu::q);
         this.vY.clear();
         if (!this.e(SpeedModule.class).isEnabled()) {
            aHu.bki.uf = var2x.getX();
            aHu.bki.uh = var2x.getY();
         }

         tv = false;
      }
   };
   @EventLink
   public final dk<Event_fu> wf = var1x -> {
      if (this.qa != null && this.vV.xq() && (this.vf || dj)) {
         GlStateManager.KH();
         GlStateManager.Ki();
         GlStateManager.uk();
         GlStateManager.KA();
         GlStateManager.Km();
         GL11.glDepthMask(false);
         double var2x = -0.14;
         RenderUtil.e(ajd.d(this.sj().sl(), 100));
         RenderUtil.g(aHu.bki.Ve().ag(-aHu.bki.gW, -aHu.bki.gX, -aHu.bki.gY).ag(this.pW.dDW, this.pW.dDX, this.pW.dDY).af(var2x, -0.3, var2x));
         GlStateManager.Kz();
         GlStateManager.Kl();
         GlStateManager.ul();
         GL11.glDepthMask(true);
         GlStateManager.Kj();
         GlStateManager.KI();
         GlStateManager.KJ();
      }
   };

   public Velocity_WatchdogMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }

   private boolean f(Packet<?> var1) {
      return var1 instanceof x || var1 instanceof w || var1 instanceof y || var1 instanceof aa || var1 instanceof z;
   }
}
