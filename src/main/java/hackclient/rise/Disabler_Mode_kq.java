package hackclient.rise;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.s;

public class Disabler_Mode_kq extends aks<DisablerModule> {
   private final Queue<s> Aa = new ConcurrentLinkedQueue<>();
   private final BooleanValue Ab = new BooleanValue("Resend on Disable", this, true);
   @EventLink
   public final dk<Event_fj> Ac = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof s && aHu.bki.aUE % 6 != 0) {
         bc.cR = true;
         if (!var1x.isCancelled()) {
            this.Aa.add((s)var2x);
         }

         var1x.cF();
      } else {
         bc.cR = false;
      }

      if (var2x instanceof s && aHu.bki.aUE % 6 == 0) {
         bc.cR = true;
         bm.a(2000, true, true, false, false);
      }
   };
   @EventLink
   public final dk<fh> Ad = var1x -> this.Aa.clear();

   public Disabler_Mode_kq(String var1, DisablerModule var2) {
      super(var1, var2);
   }

   @Override
   public void unregister() {
      this.bf();
      super.unregister();
   }

   private void bf() {
      if (!this.Aa.isEmpty()) {
         if (this.Ab.xq() && aHu.bki != null && aHu.BG() != null) {
            s var1;
            while ((var1 = this.Aa.poll()) != null) {
               ahu.n(var1);
            }

            bc.cR = false;
         } else {
            bc.cR = false;
            this.Aa.clear();
         }
      }
   }
}
