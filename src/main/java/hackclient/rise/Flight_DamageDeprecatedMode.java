package hackclient.rise;

public class Flight_DamageDeprecatedMode extends aks<FlightModule> {
   private final NumberValue LG = new NumberValue("Speed", this, 1, 0.1, 9.5, 0.1);
   @EventLink
   public final dk<Event_ep> LH = var1x -> {
      float var2x = this.LG.xq().floatValue();
      var1x.setSpeed((double)var2x);
   };
   @EventLink
   public final dk<ej> LI = var1x -> {
      float var2x = this.LG.xq().floatValue();
      aHu.bki.ug = 0.0 + (aHu.aLB.ckO.RQ() ? (double)var2x : 0.0) - (aHu.aLB.ckP.RQ() ? (double)var2x : 0.0);
   };
   @EventLink
   public final dk<Event_ea> LJ = var0 -> var0.setSneak(false);

   public Flight_DamageDeprecatedMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      ain.a(aio.aRL, 3.42F, 1, false, false);
   }

   @Override
   public void onDisable() {
      ait.stop();
   }
}
