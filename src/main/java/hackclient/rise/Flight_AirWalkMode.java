package hackclient.rise;

import net.minecraft.block.BlockAir;
import net.minecraft.util.AxisAlignedBB;

public final class Flight_AirWalkMode extends aks<FlightModule> {
   @EventLink
   public final dk<Event_et> Fr = var0 -> {
      if (var0.dg() instanceof BlockAir && !aHu.bki.isSneaking() && aHu.bki.abP > 2) {
         double var1x = (double)var0.dh().xf();
         double var3 = (double)var0.dh().xg();
         double var5 = (double)var0.dh().xj();
         if (var3 < aHu.bki.gX) {
            var0.a(AxisAlignedBB.h(-15.0, -1.0, -15.0, 15.0, 1.0, 15.0).ag(var1x, var3, var5));
         }
      }
   };

   public Flight_AirWalkMode(String var1, FlightModule var2) {
      super(var1, var2);
   }
}
