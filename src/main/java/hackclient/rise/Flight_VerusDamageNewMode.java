package hackclient.rise;

import net.minecraft.block.BlockAir;
import net.minecraft.util.AxisAlignedBB;

public class Flight_VerusDamageNewMode extends aks<FlightModule> {
   private int KC;
   private int hV;
   private boolean En;
   private final NumberValue KD = new NumberValue("Speed", this, 1, 0.1, 9.5, 0.1);
   private double y;
   @EventLink
   public final dk<Event_fe> KE = var0 -> {
   };
   @EventLink
   public final dk<ej> KF = var1x -> {
      if (!this.En && aHu.bki.aO) {
         aHu.bki.jump();
      }

      if (this.En) {
         this.y = Math.floor(aHu.bki.gX);
         aHu.bki.ug = 0.0 + (aHu.aLB.ckO.RQ() ? 1.0 : 0.0) - (aHu.aLB.ckP.RQ() ? 1.0 : 0.0);
         if (aHu.bki.getDistance(aHu.bki.bnE, aHu.bki.bnF, aHu.bki.bnG) <= 8.5) {
            var1x.cF();
         } else {
            this.hV++;
            if (this.hV >= 20) {
               this.En = false;
               ChatUtil.b("s");
               ait.stop();
            }
         }
      }
   };
   @EventLink
   public final dk<Event_ep> KG = var1x -> {
      if (this.En) {
         float var2x = this.KD.xq().floatValue();
         var1x.setSpeed((double)var2x);
      }
   };
   @EventLink
   public final dk<Event_et> KH = var1x -> {
      if (var1x.dg() instanceof BlockAir && !aHu.aLB.ckP.RQ() && (aHu.bki.gX < this.y + 1.0 || aHu.aLB.ckO.RQ())) {
         double var2x = (double)var1x.dh().xf();
         double var4 = (double)var1x.dh().xg();
         double var6 = (double)var1x.dh().xj();
         if (var4 < aHu.bki.gX) {
            var1x.a(AxisAlignedBB.h(-15.0, -1.0, -15.0, 15.0, 1.0, 15.0).ag(var2x, var4, var6));
         }
      }
   };

   public Flight_VerusDamageNewMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      ain.a(aio.aRL, 3.42F, 1, false, false);
      this.hV = 0;
      this.KC = 2;
      this.En = true;
   }

   @Override
   public void onDisable() {
      ait.stop();
   }
}
