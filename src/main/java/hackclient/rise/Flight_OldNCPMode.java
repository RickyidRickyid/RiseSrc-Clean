package hackclient.rise;

import org.apache.commons.lang3.RandomUtils;

public class Flight_OldNCPMode extends aks<FlightModule> {
   @EventLink
   public final dk<ej> HR = var0 -> {
      var0.setPosY(var0.getPosY() + 1.0E-5 + (aHu.bki.aUE % 2 == 0 ? RandomUtils.nextDouble(1.0E-10, 1.0E-5) : -RandomUtils.nextDouble(1.0E-10, 1.0E-5)));
      aHu.bki.ug = 0.0;
   };
   @EventLink
   public final dk<Event_ep> HS = var0 -> var0.setSpeed(ait.getAllowedHorizontalDistance(), Math.random() / 2000.0);

   public Flight_OldNCPMode(String var1, FlightModule var2) {
      super(var1, var2);
   }
}
