package hackclient.rise;

import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.s;

public class Disabler_Mode_ju extends aks<DisablerModule> {
   private final ConcurrentLinkedQueue<Packet<?>> xH = new ConcurrentLinkedQueue<>();
   private long xI = 0L;
   private int xJ = 25000;
   @EventLink
   public final dk<ej> xK = var1x -> {
      double var2x = ait.roundToGround(var1x.getPosY());
      var1x.setOnGround(true);
      var1x.setPosY(var2x);
      if ((aHu.bki.aUE % 100 != 0 || !aHu.bki.aO) && aHu.bki.aUE % 2 == 0 && !aHu.bki.aO) {
      }

      if (this.xI == 0L) {
         this.xI = System.currentTimeMillis();
      }

      long var5 = System.currentTimeMillis();
      if (var5 - this.xI >= (long)this.xJ) {
         while (!this.xH.isEmpty()) {
            Packet var7 = this.xH.poll();
            if (var7 != null) {
               ahu.n(var7);
            }
         }

         this.xI = 0L;
      }

      if (aHu.bki.abP < 100) {
         if (aHu.bki.abP == 2) {
         }

         if (aHu.bki.abP == 80) {
         }

         if (aHu.bki.abP == 60) {
         }

         if (aHu.bki.abP == 40) {
         }

         if (aHu.bki.abP == 20) {
         }
      }
   };
   @EventLink
   public final dk<Event_fj> xL = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.client.a var3 && this.xI > 0L && aHu.bki.aUE < 10) {
      }

      if (var2x instanceof s var5) {
         int var4 = var5.getWindowId();
         if (this.xI > 0L && var4 > 0) {
            this.xH.add(var2x);
            var1x.cF();
            return;
         }

         if (aHu.bki.aUE % 100 == 0) {
         }
      }

      if (var2x instanceof net.minecraft.network.play.client.e var6) {
         if (!var6.isMoving() && !bb.aW() && aHu.bki.abP > 10) {
         }

         if (aHu.bki.getDistance(aHu.bki.bnE, aHu.bki.bnF, aHu.bki.bnG) <= 8.0 - ait.speed() - 0.15 && aHu.bki.aUE % 2 != 0 && aHu.bki.abP > 1) {
            var1x.cF();
         }
      }
   };

   public Disabler_Mode_ju(String var1, DisablerModule var2) {
      super(var1, var2);
   }
}
