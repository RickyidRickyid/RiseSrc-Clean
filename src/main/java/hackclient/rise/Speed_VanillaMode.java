package hackclient.rise;

public class Speed_VanillaMode extends aks<SpeedModule> {
   private final NumberValue Tn = new NumberValue("Speed", this, 1, 0.1, 9.5, 0.1);
   @EventLink
   public final dk<Event_ep> To = var1x -> {
      if (ait.isMoving() && aHu.bki.aO) {
         aHu.bki.jump();
      }

      var1x.setSpeed((double)this.Tn.xq().floatValue());
   };

   public Speed_VanillaMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }
}
