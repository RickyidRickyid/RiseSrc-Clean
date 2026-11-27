package hackclient.rise;

import net.minecraft.init.Items;

public class Flight_MMCFireballMode extends aks<FlightModule> {
   private int hQ;
   private int hV;
   @EventLink
   public final dk<Event_ek> LD = var1x -> {
      int var2x = aiy.e(Items.cVf);
      if (this.hQ > 10) {
         bm.a(30000, true, true, false, false, false);
      }

      if (aHu.bki.cuV == 1) {
         ait.stop();
      }

      if (var2x != -1) {
         this.hQ++;
         if (this.hQ == 4) {
            ahu.m(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX - 8.0, aHu.bki.gY, aHu.bki.pn, aHu.bki.po, false));
         }

         bu var10000 = this.d(bu.class);
         bu.setSlot(var2x);
         if (this.hQ == 2) {
            aHu.BA();
         }

         if (this.hQ < 100) {
            bs.a(new Vector2f(aHu.bki.pn, 90.0F), 10.0, cb.gG);
         }
      }
   };
   @EventLink
   public final dk<ej> LE = var1x -> {
      aHu.bki.ug = (double)(0.0F + (aHu.aLB.ckO.RQ() ? 0.42F : 0.0F) - (aHu.aLB.ckP.RQ() ? 0.42F : 0.0F));
      if (aHu.bki.getDistance(aHu.bki.bnE, aHu.bki.bnF, aHu.bki.bnG) <= 8.58F) {
         if (this.hQ > 4) {
            var1x.cF();
         }
      } else {
         this.hV++;
         if (this.hV >= 8) {
            ait.stop();
            this.xk().toggle();
         }
      }
   };
   @EventLink
   public final dk<Event_ep> LF = var1x -> {
      if (this.hQ > 4) {
         var1x.setSpeed(2.0);
      }
   };

   public Flight_MMCFireballMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.hQ = 0;
      this.hV = 0;
   }

   @Override
   public void onDisable() {
      ait.stop();
   }
}
