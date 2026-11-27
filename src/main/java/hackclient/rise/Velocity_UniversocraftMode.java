package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public final class Velocity_UniversocraftMode extends aks<VelocityModule> {
   @EventLink
   public final dk<Event_fi> vd = var1x -> {
      if ((!this.xk().qS.xq() || aHu.bki.cxK) && !var1x.isCancelled()) {
         Packet var2x = var1x.ds();
         if (var2x instanceof t var3 && var3.getEntityID() == aHu.bki.getEntityId()) {
            var1x.cF();
            aHu.bki.ug = aHu.bki.ug + (0.1 - Math.random() / 100.0);
         }

         if (var2x instanceof net.minecraft.network.play.server.ar) {
            var1x.cF();
            aHu.bki.ug = aHu.bki.ug + (0.1 - Math.random() / 100.0);
         }
      }
   };

   public Velocity_UniversocraftMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }
}
