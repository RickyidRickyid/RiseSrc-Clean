package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class Flight_MineLandMode extends aks<FlightModule> {
   private double HA;
   private double HB;
   private double HC;
   private boolean zb;
   @EventLink
   public final dk<ej> HD = var1x -> {
      if (!this.zb) {
         double var2x = ait.direction();
         if (aHu.bki.aUE % 3 == 0) {
            ahu.m(new net.minecraft.network.play.client.e(aHu.bki.aO));
            aHu.bki.setPosition(this.HA, this.HB, this.HC);
         }

         var1x.setPosY(var1x.getPosY() - 1.1 + (double)(aHu.bki.aUE % 3 == 0 ? 0.42F : 0.0F));
         var1x.setPosX(var1x.getPosX() + (double)net.minecraft.util.bt.bx((float)var2x) * 6.0);
         var1x.setPosZ(var1x.getPosZ() - (double)net.minecraft.util.bt.bB((float)var2x) * 6.0);
      } else {
         aHu.bka.dDF = 0.3F;
      }
   };
   @EventLink
   public final dk<Event_fi> HE = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.server.i && !this.zb) {
         var1x.cF();
      } else if (var2x instanceof t var3 && var3.getEntityID() == aHu.bki.getEntityId() && (double)var3.dgi / 8000.0 > 0.5) {
         this.zb = true;
      }
   };

   public Flight_MineLandMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.HA = aHu.bki.gW;
      this.HB = aHu.bki.gX;
      this.HC = aHu.bki.gY;
      this.zb = false;
   }
}
