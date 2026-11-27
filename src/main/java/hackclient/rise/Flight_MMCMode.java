package hackclient.rise;

public class Flight_MMCMode extends aks<FlightModule> {
   private boolean Gx;
   private int hV;
   @EventLink
   public final dk<ej> GB = var1x -> {
      this.hV++;
      if (aHu.bki.aO) {
         ait.stop();
         if (this.hV == 1 && aiv.q(0.0, -2.5, 0.0).isFullBlock()) {
            aHu.bka.dDF = 0.1F;
            bc.cR = true;
            ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, true));
            ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, ait.roundToGround(aHu.bki.gX - (2.5 - Math.random() / 100.0)), aHu.bki.gY, false));
            ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, false));
            this.Gx = true;
            aHu.bki.jump();
            ait.strafe(7.0 - Math.random() / 10.0);
         }
      }
   };
   @EventLink
   public final dk<Event_ep> GC = var0 -> ait.strafe();
   @EventLink
   public final dk<Event_fe> GD = var1x -> {
      if (this.Gx) {
         var1x.cF();
         this.Gx = false;
      }
   };

   public Flight_MMCMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.Gx = false;
      this.hV = 0;
   }

   @Override
   public void onDisable() {
      bc.cR = false;
      ait.stop();
   }
}
