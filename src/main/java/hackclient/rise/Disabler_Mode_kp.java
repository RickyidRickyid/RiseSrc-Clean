package hackclient.rise;

public class Disabler_Mode_kp extends aks<DisablerModule> {
   private final BooleanValue zq = new BooleanValue("Omni-Sprint", this, true);
   private final BooleanValue zr = new BooleanValue("Auto Clicker", this, true);
   private final BooleanValue zs = new BooleanValue("Reach (4.5 Block)", this, true);
   private final BooleanValue zt = new BooleanValue("Strafe and Jump", this, true);
   private final BooleanValue zu = new BooleanValue("Scaffold", this, true);
   public final BooleanValue zv = new BooleanValue("Miscellaneous (Auto-Block, BadPackets)", this, true);
   private final BooleanValue zw = new BooleanValue("Keep Sprint (To disable KeepSprint spoof 1.9)", this, true);
   @EventLink
   public final dk<Event_fj> zx = var0 -> {
   };
   @EventLink
   public final dk<ej> zy = var1x -> {
      if (aHu.BG().bIo) {
         if (this.zq.xq()) {
            ahu.m(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deI));
            ahu.m(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deJ));
         }

         if (this.zt.xq() && aHu.bki.aUE % 5 == 0) {
            ahu.m(
               new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.der, new net.minecraft.util.b(aHu.bki), net.minecraft.util.ao.dzH)
            );
         }

         if (this.zr.xq() && aHu.bki.aUE % 100 == 0 && !bb.a(false, true, true, false, false) && !be.aY()) {
            ahu.m(
               new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.dep, new net.minecraft.util.b(aHu.bki), net.minecraft.util.ao.dzH)
            );
         }

         if (this.zu.xq()) {
            if (this.gN() && aHu.bki.aUE % 9 == 0 && Math.random() <= 0.7) {
               ahu.m(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deG));
            }

            if (aHu.bki.aO && this.gO() && Math.random() <= 0.2) {
               ahu.m(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deG));
            }

            if (aHu.bki.aUE % 9 == 0 && aHu.bki.aO && !this.gO()) {
               ahu.m(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deG));
            }
         }

         if (this.zs.xq() && !this.e(FlightModule.class).isEnabled()) {
            bc.cR = true;
            if (aHu.bki.aUE % 2 == 0) {
               bc.dispatch();
            }
         } else {
            bc.dispatch();
         }
      }
   };

   public Disabler_Mode_kp(String var1, DisablerModule var2) {
      super(var1, var2);
   }

   private boolean gN() {
      return !aHu.bki.aO;
   }

   private boolean gO() {
      return aHu.aLB.ckO.RQ();
   }
}
