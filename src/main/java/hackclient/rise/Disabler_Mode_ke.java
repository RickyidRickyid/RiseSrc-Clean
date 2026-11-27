package hackclient.rise;

public class Disabler_Mode_ke extends aks<DisablerModule> {
   private float jp;
   private float jq;
   @EventLink(
      cH = 3
   )
   dk<Event_ea> yt = var1x -> {
      this.jp = var1x.getForward();
      this.jq = var1x.getStrafe();
   };
   @EventLink(
      cH = 1
   )
   dk<Event_ek> dq = var1x -> {
      if (aHu.bki != null && aHu.bkd != null && aHu.bki.aUE >= 50) {
         if (ait.enoughMovementForSprinting() && !aHu.aLB.ckK.RQ()) {
            bs.a(new Vector2f((float)Math.toDegrees(ait.h(this.jp, this.jq)), aHu.bki.po), 10.0, cb.gH);
         }
      }
   };

   public Disabler_Mode_ke(String var1, DisablerModule var2) {
      super(var1, var2);
   }
}
