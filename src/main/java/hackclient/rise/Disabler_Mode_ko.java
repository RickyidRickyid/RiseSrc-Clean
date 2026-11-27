package hackclient.rise;

import net.minecraft.network.Packet;

public class Disabler_Mode_ko extends aks<DisablerModule> {
   private final BooleanValue zi = new BooleanValue("Movement", this, false);
   private final BooleanValue zj = new BooleanValue("Sprint", this, false);
   private FlightModule zk = null;
   private SpeedModule uU = null;
   private int zl;
   @EventLink
   public final dk<ej> zm = var1x -> {
      if (this.zj.xq() && ait.isMoving() && aHu.bki.aUE > 50 && aHu.bki.aUE % 5 == 0) {
         if (aHu.bki.aUE % 10 == 0) {
            ahu.n(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deI));
         } else {
            ahu.n(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deJ));
         }
      }
   };
   @EventLink
   public final dk<Event_fi> zn = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.server.i) {
         this.zl = -20;
      }
   };
   @EventLink
   public final dk<Event_ei> zo = var1x -> {
      if (this.zi.xq()) {
         byte var2x = 9;
         this.zl++;
         if (aHu.bki.aUE > var2x * 20 && this.zl > 0) {
            bm.a(var2x * 1000, true, false, true, false);
         }

         if (aHu.bki.cvN > 20 * var2x || this.zl <= 0 || aHu.bki.aUE <= var2x * 2 * 20) {
            if (this.uU == null) {
               this.uU = this.e(SpeedModule.class);
            }

            if (this.uU.isEnabled()) {
               this.uU.toggle();
               ait.stop();
               cg.a("Auto Toggle", "Automatically disabled Speed to prevent flags", 1000);
            }
         }

         if (aHu.bki.cvN > 20 * (var2x / 2) || this.zl <= 0 || aHu.bki.aUE <= var2x * 2 * 20) {
            if (this.zk == null) {
               this.zk = this.e(FlightModule.class);
            }

            if (this.zk.isEnabled()) {
               this.zk.toggle();
               cg.a("Auto Toggle", "Automatically disabled Flight to prevent flags", 1000);
            }
         }
      }
   };
   @EventLink
   public final dk<Event_fj> zp = var1x -> {
      if (this.zj.xq()
         && var1x.ds() instanceof net.minecraft.network.play.client.n var3
         && (var3.agN() == net.minecraft.network.play.client.o.deI || var3.agN() == net.minecraft.network.play.client.o.deJ)) {
         var1x.cF();
      }
   };

   public Disabler_Mode_ko(String var1, DisablerModule var2) {
      super(var1, var2);
   }
}
