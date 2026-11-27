package hackclient.rise;

public class Flight_VulcanDamageMode extends aks<FlightModule> {
   private int hQ;
   private int hV;
   private boolean KS;
   public final BooleanValue KT = new BooleanValue("Self Damage (May Flag More) if not fly will wait for fall damage", this, true);
   @EventLink
   public final dk<ej> KU = var1x -> {
      if (this.KT.xq()) {
         ait.stop();
      }

      if (aHu.bki.ae == 1) {
         ahu.m(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX - 2.0, aHu.bki.gY, aHu.bki.pn, aHu.bki.po, false));
         this.KS = true;
      }

      if (this.KS) {
         this.hQ++;
         if (this.hQ < 10) {
            ait.stop();
         }

         aHu.bki.ug = 1.0E-10 + (aHu.aLB.ckO.RQ() ? 0.0 : 0.0) - (aHu.aLB.ckP.RQ() ? 0.0 : 0.0);
         if (aHu.bki.getDistance(aHu.bki.bnE, aHu.bki.bnF, aHu.bki.bnG) <= 9.0) {
            var1x.cF();
         } else {
            this.hV++;
            if (this.hV >= 3) {
               ait.stop();
               this.xk().toggle();
            }
         }
      }
   };
   @EventLink
   public final dk<Event_ep> KV = var1x -> {
      if (this.hQ >= 10) {
         if (this.KS) {
            var1x.setSpeed(1.0);
         }
      }
   };

   public Flight_VulcanDamageMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.hQ = 0;
      this.hV = 0;
      this.KS = false;
      if (this.KT.xq()) {
         ain.a(aio.aRL, 3.42F, 1, false, false);
      } else {
         ChatUtil.b("take fall damage or turn on self damage");
      }
   }

   @Override
   public void onDisable() {
      ait.stop();
   }
}
