package hackclient.rise;

public final class Flight_SkyCaveMode extends aks<FlightModule> {
   private final NumberValue Ka = new NumberValue("Speed", this, 1.2, 0.8, 10, 0.05);
   private final NumberValue Kb = new NumberValue("Damage Speed", this, 5, 0.8, 10, 0.05);
   private double xw;
   private int FZ;
   @EventLink(
      cH = 4
   )
   private final dk<Event_fa> Kc = var1x -> {
      if (!ait.isMoving() || aHu.bki.cvm) {
         this.FZ = -1;
      }

      if (aHu.bki.ae == 1) {
         this.xw = this.Kb.xq().doubleValue();
      }

      switch (this.FZ) {
         case -1:
            aHu.bki.ug = 0.0;
            var1x.setPosY(-1.0E-5);
            break;
         case 0:
            this.xw = 0.3;
            break;
         case 1:
            if (aHu.bki.aO) {
               var1x.setPosY(aHu.bki.ug = 0.3999);
               this.xw *= 2.14;
            }
            break;
         case 2:
            this.xw = this.Ka.xq().doubleValue();
            break;
         default:
            this.xw = this.xw - this.xw / 109.0;
            aHu.bki.ug = 0.0;
            var1x.setPosY(-1.0E-5);
      }

      if (aHu.bki.aUE % 20 == 0) {
         var1x.setPosY(-0.035);
      }

      if (this.FZ != -1) {
         aHu.bki.cyb = 0.0F;
         ait.c(var1x, Math.max(this.xw, ait.getAllowedHorizontalDistance()));
         this.FZ++;
      }
   };

   public Flight_SkyCaveMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.xw = 0.0;
      this.FZ = aHu.bki.aO ? 0 : -1;
   }
}
