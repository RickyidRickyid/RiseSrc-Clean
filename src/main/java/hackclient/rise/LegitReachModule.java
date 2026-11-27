package hackclient.rise;

import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.v;
import net.minecraft.network.play.server.z;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"module.combat.legitreach.name", "Back Track"},
   description = "module.combat.legitreach.description",
   category = Category.COMBAT
)
public final class LegitReachModule extends gj {
   public static AxisAlignedBB pS;
   public NumberValue pT = new NumberValue("Max Ping Spoof", this, 1000, 50, 10000, 1);
   public BooleanValue pU = new BooleanValue("Render Real Location", this, true);
   public BooleanValue pV = new BooleanValue("Watchdog Mode", this, false);
   private Vec3 pW = new Vec3(0.0, 0.0, 0.0);
   private final afq pX = new afq(afr.aJz, 50L);
   private final afq pY = new afq(afr.aJz, 50L);
   private final afq pZ = new afq(afr.aJz, 50L);
   public Entity qa;
   public boolean qb;
   @EventLink
   public final dk<Event_eh> qc = var1 -> {
      List var2 = bv.f(9.0);
      if (var2.isEmpty()) {
         this.qb = true;
         this.qa = null;
      } else {
         Entity var3 = (Entity)var2.get(0);
         if (var3 != this.qa) {
            this.qa = var3;
            this.pW.dDW = var3.gW;
            this.pW.dDX = var3.gX;
            this.pW.dDY = var3.gY;
         }

         SpeedModule var4 = this.e(SpeedModule.class);
         boolean var5 = var4.isEnabled() && var4.hn().xq() instanceof Speed_GrimMode && ((Speed_GrimMode)var4.hn().xq()).Sb.xq();
         if (this.qa != null
            && (aHu.bki.cxK || this.e(KillAuraModule.class).isEnabled())
            && !var5
            && !Velocity_WatchdogMode.dj
            && !Velocity_WatchdogPredictionMode.dj
            && !Velocity_GrimMode.dj
            && !Velocity_GrimReduceMode.dj) {
            double var6 = (double)this.qa.width / 2.0;
            double var8 = (double)this.qa.height;
            pS = new AxisAlignedBB(this.pW.dDW - var6, this.pW.dDX, this.pW.dDY - var6, this.pW.dDW + var6, this.pW.dDX + var8, this.pW.dDY + var6);
            double var10 = this.pW.N(aHu.bki);
            double var12 = (double)this.qa.T(aHu.bki);
            boolean var14 = this.pV.xq()
               ? var10 > var12
                  && var10 > 2.5
                  && var10 < 4.4
                  && !Velocity_WatchdogMode.dj
                  && !Velocity_WatchdogPredictionMode.dj
                  && !Velocity_GrimMode.dj
                  && !Velocity_GrimReduceMode.dj
                  && aHu.bki.ae > 2
               : var10 > var12 && var10 > 2.5 && var10 < 6.0 && !Velocity_WatchdogPredictionMode.dj && !Velocity_GrimMode.dj && !Velocity_GrimReduceMode.dj;
            if (var14) {
               bm.a(this.pT.xq().intValue(), true, true, false, true);
            } else {
               bm.disable();
               bm.dispatch();
            }
         }
      }
   };
   @EventLink
   public final dk<Event_fi> qd = var1 -> {
      Packet var2 = var1.ds();
      if (this.qa != null) {
         if (var2 instanceof v var3) {
            if (var3.cuU == this.qa.getEntityId()) {
               this.pW.dDW = this.pW.dDW + (double)var3.ahD() / 32.0;
               this.pW.dDX = this.pW.dDX + (double)var3.ahE() / 32.0;
               this.pW.dDY = this.pW.dDY + (double)var3.ahF() / 32.0;
            }
         } else if (var2 instanceof z var4 && var4.getEntityId() == this.qa.getEntityId()) {
            this.pW = new Vec3((double)var4.xf() / 32.0, (double)var4.xg() / 32.0, (double)var4.xj() / 32.0);
         }
      }
   };
   @EventLink
   public final dk<ft> qe = var1 -> {
      if (this.qa != null && aHu.bki != null) {
         double var2 = this.pW.N(aHu.bki);
         double var4 = (double)this.qa.T(aHu.bki);
         boolean var6 = this.pV.xq() ? var2 > var4 && var2 > 2.8 && var2 < 4.4 && !Velocity_WatchdogMode.dj : var2 > var4 && var2 > 2.5 && var2 < 6.0;
         if (aHu.bki.cxK && var6 && var2 > 3.0 && this.pV.xq()) {
            aHu.fontRendererObj.b("Reach: " + var2, (double)aHu.ka.getScaledWidth() / 2.0, (double)aHu.ka.getScaledHeight() / 2.0 + 20.0, -1);
         }
      }
   };
   @EventLink
   public final dk<Event_fu> qf = var1 -> {
      if (this.qa != null && this.pU.xq()) {
         if (this.pV.xq()) {
            this.pX.h(0L);
            this.pY.h(0L);
            this.pZ.h(0L);
         } else {
            this.pX.h(150L);
            this.pY.h(150L);
            this.pZ.h(150L);
         }

         this.pX.S(this.pW.dDW);
         this.pY.S(this.pW.dDX);
         this.pZ.S(this.pW.dDY);
         GlStateManager.KH();
         GlStateManager.Ki();
         GlStateManager.uk();
         GlStateManager.KA();
         GlStateManager.Km();
         GL11.glDepthMask(false);
         double var2 = 0.14;
         RenderUtil.e(ajd.d(this.sj().sk(), 50));
         RenderUtil.g(aHu.bki.Ve().ag(-aHu.bki.gW, -aHu.bki.gX, -aHu.bki.gY).ag(this.pX.tp(), this.pY.tp(), this.pZ.tp()).af(var2, var2, var2));
         GlStateManager.Kz();
         GlStateManager.Kl();
         GlStateManager.ul();
         GL11.glDepthMask(true);
         GlStateManager.Kj();
         GlStateManager.KI();
         GlStateManager.KJ();
      }
   };
}
