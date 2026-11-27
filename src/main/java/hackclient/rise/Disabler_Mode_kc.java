package hackclient.rise;

public class Disabler_Mode_kc extends aks<DisablerModule> {
   boolean enabled;
   @EventLink
   public final dk<ej> ym = var1x -> {
      if (aHu.bki.aUE > 20 && aHu.bki.aUE <= 40 && aHu.bki.aO) {
         this.enabled = true;
      } else if (aHu.bki.aUE == 100) {
         this.enabled = false;
      }

      if (this.enabled) {
         var1x.setOnGround(true);
         var1x.setPosX(aHu.bki.gW - 0.1 * (double)(aHu.bki.aUE % 2 == 0 ? 1 : -1));
         var1x.setPosZ(aHu.bki.gY - 0.1 * (double)(aHu.bki.aUE % 2 == 0 ? 1 : -1));
         var1x.setPosY(ait.roundToGround(aHu.bki.gX + 1.0));
      }
   };
   @EventLink
   public final dk<Event_fe> yn = var1x -> this.enabled = false;
   @EventLink
   public final dk<Event_ea> yo = var1x -> {
      if (this.enabled) {
         var1x.setForward(0.0F);
         var1x.setStrafe(0.0F);
         var1x.setJump(false);
      }
   };

   public Disabler_Mode_kc(String var1, DisablerModule var2) {
      super(var1, var2);
   }
}
