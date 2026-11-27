package hackclient.rise;

public class Flight_VanillaMode extends aks<FlightModule> {
   private static final double KI = 10.0;
   private final NumberValue KJ = new NumberValue("Speed", this, 1, 0.1, 10, 0.1);
   @EventLink
   public final dk<ej> KK = var1x -> {
      float var2x = this.KJ.xq().floatValue();
      double var3 = (aHu.aLB.ckO.RQ() ? (double)var2x : 0.0) - (aHu.aLB.ckP.RQ() ? (double)var2x : 0.0);
      aHu.bki.ug = var3;
   };
   @EventLink
   public final dk<Event_ep> KL = var1x -> {
      float var2x = this.KJ.xq().floatValue();
      double var3 = aHu.bki.ug;
      double var5 = Math.sqrt((double)(var2x * var2x) + var3 * var3);
      if (var5 > 10.0) {
         double var7 = 10.0 / var5;
         var2x = (float)((double)var2x * var7);
         var3 *= var7;
      }

      var1x.setSpeed((double)var2x);
      aHu.bki.ug = var3;
   };
   @EventLink
   public final dk<Event_ea> KM = var0 -> var0.setSneak(false);

   public Flight_VanillaMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      ait.stop();
   }
}
