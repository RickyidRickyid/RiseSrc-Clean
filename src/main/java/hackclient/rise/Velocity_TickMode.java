package hackclient.rise;

public final class Velocity_TickMode extends aks<VelocityModule> {
   private final NumberValue vb = new NumberValue("Tick Velocity", this, 1, 1, 6, 1);
   @EventLink
   public final dk<ej> vc = var1x -> {
      if (!this.xk().qS.xq() || aHu.bki.cxK) {
         if (aHu.bki.cxN == 10 - this.vb.xq().intValue()) {
            ait.stop();
         }
      }
   };

   public Velocity_TickMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }
}
