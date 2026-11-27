package hackclient.rise;

import net.minecraft.util.AxisAlignedBB;

public class Flight_LatestNCPMode extends aks<FlightModule> {
   private final BooleanModeValue Gv = new BooleanModeValue("NCP Mode", this).add(new SubMode("Normal")).add(new SubMode("Clip")).cr("Normal");
   private double xw;
   private boolean yp;
   private boolean Gw;
   private boolean Gx;
   private boolean yq;
   @EventLink
   public final dk<Event_fe> Gy = var1x -> {
      if (this.yq) {
         var1x.cF();
         this.yq = false;
         ChatUtil.b("Teleported");
      }
   };
   @EventLink
   public final dk<Event_ep> Gz = var1x -> {
      if (this.Gv.xq().getName().equals("Clip")) {
         AxisAlignedBB var2x = aHu.bki.Ve().ag(0.0, 1.0, 0.0);
         if (!aHu.bkd.a(aHu.bki, var2x).isEmpty() && !this.yp) {
            this.Gw = true;
            if (this.Gx) {
               return;
            }

            this.Gx = true;
            ahu.m(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, aHu.bki.pn, aHu.bki.po, false));
            ahu.m(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX - 0.1, aHu.bki.gY, aHu.bki.pn, aHu.bki.po, false));
            ahu.m(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, aHu.bki.pn, aHu.bki.po, false));
            this.yq = true;
         } else {
            switch (aHu.bki.tT) {
               case 0:
                  if (this.Gw && this.Gx) {
                     this.yp = true;
                     var1x.setSpeed(10.0);
                     aHu.bki.ug = 0.42F;
                     this.Gw = false;
                  }
                  break;
               case 1:
                  if (this.yp) {
                     var1x.setSpeed(9.6);
                  }
            }
         }

         ait.strafe();
         aHu.bka.dDF = 0.4F;
      }
   };
   @EventLink
   private final dk<ej> GA = var1x -> {
      if (this.Gv.xq().getName().equals("Normal")) {
         AxisAlignedBB var2x = aHu.bki.Ve().ag(0.0, 1.0, 0.0);
         if (this.yp) {
            aHu.bki.ug += 0.025;
            ait.strafe(this.xw *= 0.935F);
            if (aHu.bki.ug < -0.5 && !aiv.wb()) {
               this.toggle();
            }
         }

         if (aHu.bkd.a(aHu.bki, var2x).isEmpty() && !this.yp) {
            this.yp = true;
            aHu.bki.jump();
            ait.strafe(this.xw = 9.0);
         }
      }
   };

   public Flight_LatestNCPMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      ait.stop();
   }

   @Override
   public void onEnable() {
      ChatUtil.b("Start the fly under the block and walk forward");
      this.xw = 0.0;
      this.Gw = false;
      this.yp = false;
      this.Gx = false;
      this.yq = false;
   }
}
