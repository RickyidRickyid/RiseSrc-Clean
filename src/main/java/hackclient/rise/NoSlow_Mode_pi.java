package hackclient.rise;

import net.minecraft.network.Packet;

public class NoSlow_Mode_pi extends aks<NoSlowModule> {
   private boolean enabled;
   @EventLink
   public final dk<Event_ek> Py = var1x -> {
      if (aHu.bki.isUsingItem()) {
         bu var10000 = this.d(bu.class);
         if (bu.bO().bP() instanceof net.minecraft.item.bg) {
            bm.blink();
            if (aHu.bki.cLP < -1) {
               aHu.aLB.ckS.az(false);
            }

            return;
         }
      }
   };
   @EventLink
   public final dk<Event_fj> Pz = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.client.i var3) {
         ChatUtil.b("digging " + var3.agI() + " " + var1x.isCancelled());
         this.enabled = false;
      } else if (!this.enabled && var2x instanceof net.minecraft.network.play.client.k) {
         bu var10000 = this.d(bu.class);
         if (bu.bO() != null) {
            var10000 = this.d(bu.class);
            if (bu.bO().bP() instanceof net.minecraft.item.bg) {
               this.enabled = true;
               bm.blink();
               bm.enabled = true;
               var1x.cF();
               ahu.n(var2x);
               ChatUtil.b("Started");
            }
         }
      }
   };
   @EventLink
   public final dk<Event_en> PA = var1x -> {
      bu var10000 = this.d(bu.class);
      if (bu.bO() != null) {
         var10000 = this.d(bu.class);
         if (bu.bO().bP() instanceof net.minecraft.item.bg) {
            var1x.cF();
         }
      }
   };

   public NoSlow_Mode_pi(String var1, NoSlowModule var2) {
      super(var1, var2);
   }
}
