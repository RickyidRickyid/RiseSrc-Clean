package hackclient.rise;

import net.minecraft.network.play.server.t;

public class Flight_Watchdog2Mode extends aks<FlightModule> {
   private boolean Fi;
   @EventLink
   public final dk<ej> Fj = var0 -> {
      if (aHu.bki.ae == 1) {
         aHu.bki.uh *= 1.004;
         aHu.bki.uf *= 1.004;
      }
   };
   @EventLink
   public final dk<Event_ep> Fk = var1x -> {
      if (aHu.bki.tT == 20) {
         this.Fi = true;
      }

      if (aHu.bki.ae > 1 && aHu.bki.ae < 5) {
         aHu.bki.ug += 0.0445;
      } else if (aHu.bki.ae > 1 && aHu.bki.tT > 11) {
         aHu.bki.ug += 0.028;
      }

      if (this.Fi && aHu.bki.aO) {
         this.e(FlightModule.class).setEnabled(false);
      }

      var1x.setFriction((float)((double)var1x.getFriction() + 0.005));
      ait.useDiagonalSpeed();
      ait.strafe();
      if (aHu.bki.ae < 6) {
      }
   };
   @EventLink
   public final dk<Event_ek> Fl = var0 -> {
   };
   @EventLink(
      cH = 0
   )
   public final dk<Event_fi> Fm = var0 -> {
      if (var0.ds() instanceof t var2x && var2x.getEntityID() == aHu.bki.getEntityId()) {
         aHu.bki.ug = (double)var2x.ahA() / 8000.0;
      }
   };
   @EventLink
   private final dk<Event_fa> Fn = var0 -> {
   };

   public Flight_Watchdog2Mode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      if (aHu.bki.ae < 4 && !aHu.bki.aO) {
         ait.stop();
      }

      this.Fi = false;
   }

   @Override
   public void onEnable() {
      if (aHu.bki.aO) {
      }
   }
}
