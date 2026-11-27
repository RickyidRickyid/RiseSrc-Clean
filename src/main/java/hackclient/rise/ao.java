package hackclient.rise;

import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class ao extends am {
   @EventLink(
      cH = 0
   )
   public final dk<Event_fj> bC = var0 -> {
      if (aHu != null && aHu.bkd != null && !var0.isCancelled()) {
         Packet var1 = var0.ds();
         if (var1 instanceof net.minecraft.network.play.client.k && !((net.minecraft.network.play.client.k)var1).yY().h(new Vector3d(-1.0, -1.0, -1.0))) {
            aHu.bki.cvO = 0;
         }
      }
   };
   @EventLink(
      cH = 0
   )
   public final dk<Event_er> bD = var0 -> aHu.bki.aY = 0;
   @EventLink(
      cH = 0
   )
   public final dk<Event_fi> bE = var0 -> {
      if (aHu != null && aHu.bkd != null && !var0.isCancelled()) {
         Packet var1 = var0.ds();
         if (var1 instanceof t var2) {
            Entity var3 = aHu.bkd.cn(var2.getEntityID());
            if (var3 == null) {
               return;
            }

            var3.cvP = (double)var2.dgh / 8000.0;
            var3.cvQ = (double)var2.dgi / 8000.0;
            var3.cvR = (double)var2.dgj / 8000.0;
            var3.ae = 0;
            if ((double)var2.dgi / 8000.0 > 0.1 && Math.hypot((double)var2.dgj / 8000.0, (double)var2.dgh / 8000.0) > 0.2) {
               var3.cvN = 0;
            }
         } else if (var1 instanceof net.minecraft.network.play.server.i) {
            aHu.bki.abP = 0;
         }
      }
   };
}
