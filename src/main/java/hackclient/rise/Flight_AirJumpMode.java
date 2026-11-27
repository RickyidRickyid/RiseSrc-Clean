package hackclient.rise;

import net.minecraft.block.BlockAir;
import net.minecraft.util.AxisAlignedBB;

public class Flight_AirJumpMode extends aks<FlightModule> {
   private double y;
   @EventLink
   public final dk<ej> Fo = var1x -> {
      if (aHu.aLB.ckO.RQ() || aHu.aLB.ckP.RQ()) {
         this.y = aHu.bki.gX;
      }

      if (aHu.bki.aO) {
         aHu.bki.jump();
      }
   };
   @EventLink
   public final dk<Event_et> Fp = var1x -> {
      if (var1x.dg() instanceof BlockAir && !aHu.aLB.ckP.RQ() && (aHu.bki.gX < this.y + 1.0 || aHu.aLB.ckO.RQ())) {
         double var2x = (double)var1x.dh().xf();
         double var4 = (double)var1x.dh().xg();
         double var6 = (double)var1x.dh().xj();
         if (var4 < aHu.bki.gX) {
            var1x.a(AxisAlignedBB.h(-15.0, -1.0, -15.0, 15.0, 1.0, 15.0).ag(var2x, var4, var6));
         }
      }
   };
   @EventLink
   public final dk<Event_ea> Fq = var0 -> var0.setSneak(false);

   public Flight_AirJumpMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.y = Math.floor(aHu.bki.gX);
   }
}
