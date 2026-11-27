package hackclient.rise;

import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.network.Packet;

public class InventoryMove_BufferAbuseMode extends aks<InventoryMoveModule> {
   private final NumberValue LK = new NumberValue("Clicks", this, 3, 2, 10, 1);
   private final NumberValue LL = new NumberValue("Amount", this, 5, 1, 10, 1);
   private final ConcurrentLinkedQueue<Packet<?>> LM = new ConcurrentLinkedQueue<>();
   private boolean LN;
   private boolean GW;
   private int LO;
   @EventLink
   public final dk<ej> LP = var1x -> {
      if (this.hP()) {
         if (!this.GW) {
            if (!this.LN) {
               this.LN = true;
            } else {
               for (int var2x = 0; var2x < this.LL.xq().intValue(); var2x++) {
                  ahu.n(new net.minecraft.network.play.client.r());
               }

               this.LM.forEach(ahu::n);
               this.LM.clear();
               this.GW = true;
            }
         }
      } else {
         this.LN = false;
         this.GW = false;
      }
   };
   @EventLink
   public final dk<Event_ep> LQ = var1x -> {
      if (this.hP() && !this.GW) {
         var1x.cF();
      }
   };
   @EventLink
   public final dk<Event_ee> LR = var1x -> {
      if (this.hP() && !this.GW) {
         var1x.cF();
      }
   };
   @EventLink
   public final dk<Event_fj> LS = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.client.r) {
         if (this.hP() && !this.GW) {
            var1x.cF();
            this.LM.add(var2x);
            return;
         }

         this.LO++;
      }
   };
   @EventLink
   public final dk<fh> LT = var1x -> this.LM.clear();
   private final net.minecraft.client.settings.d[] LU = new net.minecraft.client.settings.d[]{aHu.aLB.ckK, aHu.aLB.ckM, aHu.aLB.ckN, aHu.aLB.ckL, aHu.aLB.ckO};
   @EventLink
   public final dk<Event_ek> LV = var1x -> {
      if (!(aHu.bkp instanceof net.minecraft.client.gui.f) && aHu.bkp != this.v()) {
         for (net.minecraft.client.settings.d var5 : this.LU) {
            var5.az(net.minecraft.client.settings.a.a(var5));
         }
      }
   };

   public InventoryMove_BufferAbuseMode(String var1, InventoryMoveModule var2) {
      super(var1, var2);
   }

   private boolean hP() {
      return this.LO > 0 && this.LO % this.LK.xq().intValue() == 0;
   }
}
