package hackclient.rise;

public class Disabler_Mode_jx extends aks<DisablerModule> {
   private boolean xW = false;
   private boolean xX = false;
   private boolean xY = false;
   @EventLink
   public final dk<Event_fj> xZ = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.client.n) {
         net.minecraft.network.play.client.n var2x = (net.minecraft.network.play.client.n)var1x.ds();
         if (var2x.agN() == net.minecraft.network.play.client.o.deI) {
            if (this.xY && this.xX) {
               var1x.cF();
               return;
            }

            this.xX = true;
            this.xY = true;
         } else if (var2x.agN() == net.minecraft.network.play.client.o.deJ) {
            if (this.xY && !this.xX) {
               var1x.cF();
               return;
            }

            this.xX = false;
            this.xY = true;
         }
      } else if (!this.xW) {
         if (var1x.ds() instanceof net.minecraft.network.play.client.r || var1x.ds() instanceof net.minecraft.network.play.client.q) {
            if (!this.xY || !this.xX) {
               return;
            }

            var1x.cF();
            if (this.xX) {
               ahu.n(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deJ));
               this.xX = false;
               this.xY = true;
            }

            this.xW = true;
            ahu.m(var1x.ds());
            this.xW = false;
            if (aHu.bki.isSprinting() && !this.xX) {
               ahu.n(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deI));
               this.xX = true;
               this.xY = true;
            }
         }
      }
   };

   public Disabler_Mode_jx(String var1, DisablerModule var2) {
      super(var1, var2);
   }
}
