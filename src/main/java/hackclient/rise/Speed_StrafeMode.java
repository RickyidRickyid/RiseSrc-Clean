package hackclient.rise;

public final class Speed_StrafeMode extends aks<SpeedModule> {
   private final BooleanValue Ta = new BooleanValue("Hurt Boost", this, false);
   private final NumberValue Tb = new NumberValue("Boost Speed", this, 1, 0.1, 9.5, 0.1);
   @EventLink
   public final dk<Event_ep> Tc = var1x -> {
      if (!ait.isMoving()) {
         ait.stop();
      } else {
         if (aHu.bki.aO) {
            aHu.bki.jump();
         }

         if (this.Ta.xq() && aHu.bki.cxN == 9) {
            ait.strafe(this.Tb.xq().doubleValue());
         }

         ait.strafe();
      }
   };
   @EventLink
   public final dk<Event_ea> Td = var0 -> var0.setJump(false);

   public Speed_StrafeMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }
}
