package hackclient.rise;

import net.minecraft.network.play.server.t;

public class Flight_Mode_ng extends aks<FlightModule> {
   private final NumberValue Hn = new NumberValue("Duration", this, 3000.0, 1000.0, 10000.0, 100.0);
   private final NumberValue Ho = new NumberValue("Timer", this, 1.0, 0.1, 2.0, 0.1);
   private long Hp;
   private boolean dj;
   private int Hq;
   @EventLink
   public final dk<Event_fi> Hr = var1x -> {
      if (var1x.ds() instanceof t var3 && var3.getEntityID() == aHu.bki.getEntityId()) {
         this.Hp = System.currentTimeMillis();
         this.dj = true;
      }
   };
   @EventLink
   public final dk<Event_ek> Hs = var1x -> {
      if (this.dj) {
         long var2x = System.currentTimeMillis() - this.Hp;
         if (var2x >= this.Hn.xq().longValue()) {
            if (this.Hq == 1) {
               this.xk().toggle();
            }
         } else {
            aHu.bka.dDF = this.Ho.xq().floatValue();
            this.Hq = 1;
            if (aHu.bki.aO && aHu.bki.cvr) {
               aHu.bki.ug = 0.42;
            } else {
               ait.strafe(0.002);
               aHu.bka.dDF = 4.0F;
               aHu.bki.ug = Math.max(-1.0E-8, aHu.bki.ug);
            }

            if (aHu.bki.cvm) {
               aHu.bka.dDF = 1.0F;
               this.xk().toggle();
            }
         }
      }
   };
   @EventLink
   public final dk<ej> Ht = var1x -> {
      if (this.dj) {
         long var2x = System.currentTimeMillis() - this.Hp;
         if (var2x < this.Hn.xq().longValue()) {
            var1x.setOnGround(false);
         }
      }
   };

   public Flight_Mode_ng(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.Hp = 0L;
      this.dj = false;
      this.Hq = 0;
   }

   @Override
   public void onDisable() {
      aHu.bka.dDF = 1.0F;
      ait.stop();
      this.dj = false;
      this.Hq = 0;
   }
}
