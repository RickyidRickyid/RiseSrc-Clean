package hackclient.rise;

import net.minecraft.block.BlockAir;
import net.minecraft.util.AxisAlignedBB;

public final class Velocity_KarhuMode extends aks<VelocityModule> {
   @EventLink
   public final dk<Event_et> uD = var1x -> {
      if (!this.xk().qS.xq() || aHu.bki.cxK) {
         if (var1x.dg() instanceof BlockAir && aHu.bki.cxN > 0 && aHu.bki.ae <= 9) {
            double var2x = (double)var1x.dh().xf();
            double var4 = (double)var1x.dh().xg();
            double var6 = (double)var1x.dh().xj();
            if (var4 == Math.floor(aHu.bki.gX) + 1.0) {
               var1x.a(AxisAlignedBB.h(0.0, 0.0, 0.0, 1.0, 0.0, 1.0).ag(var2x, var4, var6));
            }
         }
      }
   };

   public Velocity_KarhuMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }
}
