package hackclient.rise;

import net.minecraft.util.Vec3;

public class Flight_ZoneCraftMode extends aks<FlightModule> {
   public Vec3 LA = new Vec3(0.0, 0.0, 0.0);
   @EventLink
   public final dk<ej> LB = var1x -> {
      var1x.setPosX(this.LA.dDW);
      var1x.setPosY(this.LA.dDX);
      var1x.setPosZ(this.LA.dDY);
      var1x.setOnGround(true);
   };
   @EventLink
   public final dk<Event_ep> LC = var0 -> {
      var0.setSpeed(3.0);
      aHu.bki.ug = 0.0;
   };

   public Flight_ZoneCraftMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      if (!aHu.bki.aO) {
         this.toggle();
      }

      cg.e("Flight", "This feature is only enabled for developers atm");
      this.LA = new Vec3(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);
   }

   @Override
   public void onDisable() {
      ait.stop();
   }
}
