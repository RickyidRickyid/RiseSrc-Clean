package hackclient.rise;

public class Flight_Vulcan2Mode extends aks<FlightModule> {
   private static final double HF = 10.0;
   @EventLink
   public final dk<ej> HG = var0 -> {
      bm.a(25000, true, false, false, false);
      if (ait.speed() < 0.2) {
         ait.strafe(0.2);
      }

      ait.useDiagonalSpeed();
      if (aHu.bki.aUE % 3 == 0) {
         aHu.bki.ug = -0.15;
      } else {
         aHu.bki.ug = -0.09701;
      }
   };
   @EventLink
   public final dk<Event_ep> HH = var0 -> {
   };
   @EventLink
   public final dk<Event_ea> HI = var0 -> var0.setSneak(false);

   public Flight_Vulcan2Mode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      ait.stop();
   }
}
