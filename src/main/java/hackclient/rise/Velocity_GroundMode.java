package hackclient.rise;

public final class Velocity_GroundMode extends aks<VelocityModule> {
   private final NumberValue uw = new NumberValue("Delay", this, 1, 0, 20, 1);
   private int hV;
   @EventLink
   public final dk<ej> ux = var1x -> {
      if (!this.xk().qS.xq() || aHu.bki.cxK) {
         if (aHu.bki.ae == this.uw.xq().intValue()) {
            aHu.bki.aO = true;
         }
      }
   };
   @EventLink
   public final dk<Event_ea> uy = var1x -> {
      if (aHu.bki.ae == this.uw.xq().intValue() + 1) {
         var1x.setJump(false);
      }
   };

   public Velocity_GroundMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }
}
