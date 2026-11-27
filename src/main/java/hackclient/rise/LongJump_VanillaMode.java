package hackclient.rise;

public class LongJump_VanillaMode extends aks<LongJumpModule> {
   private final NumberValue Ob = new NumberValue("Height", this, 0.5, 0.1, 1, 0.01);
   private final NumberValue Oc = new NumberValue("Speed", this, 1, 0.1, 9.5, 0.1);
   @EventLink
   public final dk<Event_ep> Od = var1x -> {
      if (aHu.bki.aO) {
         aHu.bki.ug = (double)this.Ob.xq().floatValue();
      }

      var1x.setSpeed((double)this.Oc.xq().floatValue());
   };

   public LongJump_VanillaMode(String var1, LongJumpModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      ait.stop();
   }
}
