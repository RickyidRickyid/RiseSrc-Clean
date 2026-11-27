package hackclient.rise;

import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.s;

public class Disabler_Mode_jy extends aks<DisablerModule> {
   private final ConcurrentLinkedQueue<Packet<?>> ya = new ConcurrentLinkedQueue<>();
   private boolean yb = false;
   @EventLink
   public final dk<Event_fi> yc = var1x -> {
      Packet var2x = var1x.ds();
      if (aHu.bki.aUE < 20) {
         this.ya.clear();
      } else {
         if (var2x instanceof net.minecraft.network.play.server.i) {
            if (aHu.bki.cLJ.cNa && !this.yb) {
               this.yb = true;
            } else if (this.yb) {
               this.ya.add(var2x);
               var1x.cF();
               ChatUtil.b("Grim Spectate: flagged, re-enable to release.");
            }
         }

         if (this.yb && var2x instanceof net.minecraft.network.play.server.bc) {
            this.ya.add(var2x);
            var1x.cF();
            ahu.n(new s(0, (short)0, true));
         }
      }
   };

   public Disabler_Mode_jy(String var1, DisablerModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      if (aHu != null && aHu.bki != null) {
         for (Packet var2 : this.ya) {
            ahu.q(var2);
         }
      }

      this.ya.clear();
      this.yb = false;
   }
}
