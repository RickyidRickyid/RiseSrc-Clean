package hackclient.rise;

import java.awt.Color;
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

public final class Velocity_VulcanMode extends aks<VelocityModule> {
   private long ve = -1L;
   boolean vf = false;
   boolean vg;
   boolean vh = false;
   public final BooleanValue vi = new BooleanValue("Stack", this, true);
   boolean vj;
   public final BooleanValue vk = new BooleanValue("Ping Spoof", this, true);
   private double vl;
   private double vm;
   private double vn;
   public final BooleanValue vo = new BooleanValue("Always Cancel Vertical", this, true);
   public final BooleanValue vp = new BooleanValue("Backtrack", this, false);
   public final BooleanValue vq = new BooleanValue("Damage Boost", this, false);
   private final NumberValue vr = new NumberValue("Damage Boost Speed", this, 1, 1, 10, 0.01);
   private boolean dj;
   private boolean tv;
   private boolean vs;
   private Vec3 pW = new Vec3(0.0, 0.0, 0.0);
   public Entity qa;
   private int sI;
   private final ArrayList<Packet<?>> vt = new ArrayList<>();
   @EventLink
   public final dk<Event_fi> vu = var1x -> {
      if (!this.tv
         && !this.e(LongJumpModule.class).isEnabled()
         && !this.e(FlightModule.class).isEnabled()
         && (
            !this.e(JesusModule.class).isEnabled()
               || !this.e(JesusModule.class).DC.xq().getName().equals("Watchdog Dolphin 1.18+")
               || Jesus_WatchdogDolphin118Mode.MK >= 30
         )
         && !this.e(SpeedModule.class).isEnabled()) {
         Packet var10000 = var1x.ds();
         Objects.requireNonNull(var10000);
         Object var2x = var10000;
         switch (var2x) {
            case t var4:
               if (var4.getEntityID() == aHu.bki.getEntityId()
                  && !aiv.we()
                  && (
                     aHu.bki.cuV <= 0
                        || !this.vo.xq()
                        || this.e(SpeedModule.class).isEnabled()
                        || aHu.bki.cyn
                        || aHu.aLB.ckO.RQ()
                        || this.vj
                        || !((double)var4.ahA() / 8000.0 > 0.08)
                        || aHu.bki.abP <= 11
                  )) {
                  if (this.vi.xq() && this.sI < 1 && !aHu.bki.aO && Math.random() < 0.73 && aHu.bki.tT <= 13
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
                     this.vs = true;
                     var1x.cF();
                     this.vs = false;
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
                     this.dj = true;
                     this.vt.add(var4);
                     var1x.cF();
                  }
               } else if (!var1x.isCancelled() && aiv.we()) {
                  var1x.cF();
               } else if (!var1x.isCancelled() && var4.getEntityID() == aHu.bki.getEntityId() && !this.e(LongJumpModule.class).isEnabled()) {
                  this.vg = true;
                  this.vt.add(var4);
                  this.vl = (double)var4.ahz() / 8000.0;
                  this.vm = (double)var4.ahB() / 8000.0;
                  this.vn = (double)var4.ahA() / 8000.0;
                  var1x.cF();
               }
               break;
            case net.minecraft.network.play.server.bc var5:
               if (this.dj && this.vk.xq()) {
                  this.vt.add(var5);
                  var1x.cF();
               }
               break;
            case net.minecraft.network.play.server.a var6:
               if (this.dj && this.vk.xq()) {
                  var1x.cF();
               }
               break;
            case x var7:
               if ((this.vf || this.dj) && this.vp.xq() && !this.vh) {
                  this.vt.add(var7);
                  var1x.cF();
               }
               break;
            case w var8:
               if ((this.vf || this.dj) && this.vp.xq() && !this.vh) {
                  this.vt.add(var8);
                  var1x.cF();
               }
               break;
            case y var9:
               if ((this.vf || this.dj) && this.vp.xq() && !this.vh) {
                  this.vt.add(var9);
                  var1x.cF();
               }
               break;
            case aa var10:
               if ((this.vf || this.dj) && this.vp.xq() && !this.vh) {
                  this.vt.add(var10);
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
            if (this.vp.xq()) {
               this.tv = true;
               this.vt.stream().filter(this::f).forEach(ahu::q);
               this.vt.clear();
               this.tv = false;
               this.vf = false;
               this.vh = false;
            }
         } else {
            Entity var12 = (Entity)var11.get(0);
            if (this.vp.xq()) {
               if (var12 != this.qa) {
                  this.qa = var12;
                  this.pW.dDW = var12.gW;
                  this.pW.dDX = var12.gX;
                  this.pW.dDY = var12.gY;
               }

               Vec3 var13 = aHu.bki.aQ(1.0F);
               Vec3 var14 = new Vec3(this.pW.dDW, this.pW.dDX, this.pW.dDY);
               double var15 = var13.x(var14);
               if ((!(var15 > 4.5) || !this.dj) && (aHu.bki.tT <= 9 || !this.dj)) {
                  if (this.dj) {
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
                     this.tv = true;
                     this.vt.stream().filter(this::f).forEach(ahu::q);
                     this.vt.clear();
                     this.tv = false;
                     this.vf = false;
                     this.ve = -1L;
                  }
               } else {
                  this.ve = -1L;
               }

               if (this.vh && this.dj) {
                  this.vf = false;
                  this.tv = true;
                  this.vt.stream().filter(this::f).forEach(ahu::q);
                  this.vt.clear();
                  this.tv = false;
               }

               if (aHu.bki.aUE < 100) {
                  this.vf = false;
                  this.tv = true;
                  this.vt.stream().filter(this::f).forEach(ahu::q);
                  this.vt.clear();
                  this.tv = false;
               }

               if (aHu.bki.cxN == 9) {
                  this.vf = false;
                  this.tv = true;
                  this.vt.stream().filter(this::f).forEach(ahu::q);
                  this.vt.clear();
                  this.tv = false;
               }

               if (var15 < 2.5) {
                  this.vf = false;
                  this.tv = true;
                  this.vt.stream().filter(this::f).forEach(ahu::q);
                  this.vt.clear();
                  this.tv = false;
               }

               if (var15 > 4.5) {
                  this.vf = false;
                  this.tv = true;
                  this.vt.stream().filter(this::f).forEach(ahu::q);
                  this.vt.clear();
                  this.tv = false;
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
   public final dk<Event_ee> vv = var0 -> {
   };
   @EventLink(
      cH = 4
   )
   public final dk<ej> vw = var1x -> {
      if ((aHu.bki.ae != 1 || !ait.isMoving()) && aHu.bki.ae == 1) {
         aHu.bki.uf *= -1.0;
         aHu.bki.uh *= -1.0;
      }

      if (this.vg && aHu.bki.aO) {
         this.vg = false;
         this.tv = true;
         Vector2d var2x = new Vector2d(aHu.bki.uf, aHu.bki.uh);
         double var3 = aHu.bki.ug;
         this.vt.forEach(ahu::q);
         this.vt.clear();
         aHu.bki.ug = var3;
         aHu.bki.uf = var2x.getX();
         aHu.bki.uh = var2x.getY();
         var1x.setPosY(var1x.getPosY() + this.vn);
         this.tv = false;
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ek> vx = var1x -> {
      if (BreakerModule.ir && this.dj) {
         this.dj = false;
         this.tv = true;
         Vector2d var2x = new Vector2d(aHu.bki.uf, aHu.bki.uh);
         double var3 = aHu.bki.ug;
         this.vt.forEach(ahu::q);
         this.vt.clear();
         aHu.bki.ug = var3;
         aHu.bki.uf = var2x.getX();
         aHu.bki.uh = var2x.getY();
         this.tv = false;
      }

      if (aHu.bki.aO && this.dj && !this.vg && !this.e(SpeedModule.class).isEnabled()) {
         this.dj = false;
         this.tv = true;
         this.vh = false;
         bm.dispatch();
         Vector2d var7 = new Vector2d(aHu.bki.uf, aHu.bki.uh);
         double var8 = aHu.bki.ug;
         this.vt.forEach(ahu::q);
         this.vt.clear();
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

         this.tv = false;
      }

      if (this.vf && !this.dj && this.vp.xq()) {
         bm.a(50, true, false, false, false, true, false);
      }
   };
   @EventLink(
      cH = 2
   )
   public final dk<Event_ei> vy = var1x -> {
      if (aHu.bki.tT > 12 && this.dj) {
         this.dj = false;
         this.tv = true;
         Vector2d var2x = new Vector2d(aHu.bki.uf, aHu.bki.uh);
         bm.dispatch();
         this.vt.forEach(ahu::q);
         this.vt.clear();
         if (!this.e(SpeedModule.class).isEnabled()) {
            aHu.bki.uf = var2x.getX();
            aHu.bki.uh = var2x.getY();
         }

         this.tv = false;
      }
   };
   @EventLink
   public final dk<Event_fu> vz = var1x -> {
      if (this.qa != null && this.vp.xq() && (this.vf || this.dj)) {
         GlStateManager.KH();
         GlStateManager.Ki();
         GlStateManager.uk();
         GlStateManager.KA();
         GlStateManager.Km();
         GL11.glDepthMask(false);
         double var2x = -0.14;
         RenderUtil.e(Color.red, 45);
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

   public Velocity_VulcanMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }

   private boolean f(Packet<?> var1) {
      return var1 instanceof x || var1 instanceof w || var1 instanceof y || var1 instanceof aa || var1 instanceof z;
   }
}
