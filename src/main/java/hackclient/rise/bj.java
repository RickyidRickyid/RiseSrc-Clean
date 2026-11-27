package hackclient.rise;

import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.network.Packet;

public class bj extends am {
   public static final ConcurrentLinkedQueue<Packet<?>> dA = new ConcurrentLinkedQueue<>();
   public static boolean cR;
   @EventLink(
      cH = 1
   )
   public final dk<Event_fj> dB = var0 -> {
      if (aHu.bki == null) {
         cR = false;
         dA.clear();
      } else if (aHu.bki.cvw || aHu.isSingleplayer() || bc.cR) {
         dA.forEach(ahu::n);
         dA.clear();
         cR = false;
      } else if (!var0.isCancelled()) {
         Packet var1 = var0.ds();
         if (cR) {
            if (var1 instanceof net.minecraft.network.play.client.e) {
               dA.add(var1);
               var0.cF();
            }
         } else if (var1 instanceof net.minecraft.network.play.client.e) {
            dA.forEach(ahu::n);
            dA.clear();
         }
      }
   };
   @EventLink
   public final dk<fh> dC = var0 -> {
      cR = false;
      dA.clear();
   };

   public static void bc() {
      dA.forEach(ahu::n);
      dA.clear();
      cR = false;
   }
}
