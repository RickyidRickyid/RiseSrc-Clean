package hackclient.rise;

public final class Velocity_IntaveMode extends aks<VelocityModule> {
   private boolean py;
   private boolean uz;
   @EventLink
   public final dk<Event_ek> uA = var1x -> {
      if (!this.xk().qS.xq() || aHu.bki.cxK) {
         if (this.py && !this.uz && aHu.bki.isSprinting()) {
            aHu.bki.uf *= 0.6;
            aHu.bki.uh *= 0.6;
            aHu.bki.setSprinting(false);
         }

         this.py = false;
         this.uz = false;
      }
   };
   @EventLink
   public final dk<Event_ed> uB = var1x -> this.uz = true;
   @EventLink
   public final dk<Event_er> uC = var1x -> this.py = true;

   public Velocity_IntaveMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }
}
