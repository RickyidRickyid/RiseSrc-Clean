package hackclient.rise;

public final class Velocity_BounceMode extends aks<VelocityModule> {
   private final NumberValue sB = new NumberValue("Tick", this, 0, 0, 6, 1);
   private final BooleanValue sC = new BooleanValue("Vertical", this, false);
   private final BooleanValue sD = new BooleanValue("Horizontal", this, false);
   @EventLink
   public final dk<ej> sE = var1x -> {
      if (!this.xk().qS.xq() || aHu.bki.cxK) {
         if (aHu.bki.cxN == 9 - this.sB.xq().intValue()) {
            if (this.sD.xq()) {
               if (ait.isMoving()) {
                  ait.strafe();
               } else {
                  aHu.bki.uh *= -1.0;
                  aHu.bki.uf *= -1.0;
               }
            }

            if (this.sC.xq()) {
               aHu.bki.ug *= -1.0;
            }
         }
      }
   };

   public Velocity_BounceMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }
}
