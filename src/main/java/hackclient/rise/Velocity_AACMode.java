package hackclient.rise;

public final class Velocity_AACMode extends aks<VelocityModule> {
   private boolean gD;
   @EventLink
   public final dk<ej> sz = var1x -> {
      if (!this.xk().qS.xq() || aHu.bki.cxK) {
         bv.f(7.0);
         if (aHu.bki.aO && aHu.bki.cxN > 0 && !bb.a(false, true, false, false, false)) {
            aHu.bki.uf *= 0.6;
            aHu.bki.uh *= 0.6;
         }

         this.gD = false;
      }
   };
   @EventLink
   public final dk<Event_ea> sA = var1x -> {
      if (!this.xk().qS.xq() || aHu.bki.cxK) {
         if (this.gD) {
            var1x.setJump(true);
         }
      }
   };

   public Velocity_AACMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }
}
