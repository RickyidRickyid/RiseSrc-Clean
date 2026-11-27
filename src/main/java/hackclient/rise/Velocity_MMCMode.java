package hackclient.rise;

import net.minecraft.network.play.server.t;

public final class Velocity_MMCMode extends aks<VelocityModule> {
   private boolean gD;
   @EventLink
   public final dk<Event_fi> uJ = var1x -> {
      if (var1x.ds() instanceof t var2x && var2x.getEntityID() == aHu.bki.getEntityId()) {
         this.gD = true;
      }
   };
   @EventLink
   public final dk<ej> uK = var1x -> {
      if (!this.xk().qS.xq() || aHu.bki.cxK) {
         bv.f(7.0);
         if (aHu.bki.aO && aHu.bki.cxN > 0 && !bb.a(false, true, false, false, false)) {
         }

         if (aHu.bki.ae == 1) {
            aHu.bki.uf *= 0.0;
            aHu.bki.uh *= 0.0;
         }

         if (aHu.bki.ae == 1 && (aHu.bki.cyn || this.e(SpeedModule.class).isEnabled())) {
            aHu.bki.ug -= 9.0;
         }

         if (aHu.bki.cuV == 1 && aHu.bki.ae < 4 && ait.speed() < 0.31) {
            ait.moveFlying(0.05);
         }
      }
   };
   @EventLink
   public final dk<Event_ea> uL = var1x -> {
      if (!this.xk().qS.xq() || aHu.bki.cxK) {
         if (this.gD) {
         }
      }
   };

   public Velocity_MMCMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }
}
