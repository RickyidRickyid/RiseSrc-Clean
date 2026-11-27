package hackclient.rise;

import net.minecraft.block.BlockLiquid;
import net.minecraft.util.AxisAlignedBB;

public class Jesus_VanillaMode extends aks<JesusModule> {
   @EventLink
   public final dk<Event_et> MQ = var0 -> {
      if (var0.dg() instanceof BlockLiquid && !aHu.aLB.ckP.RQ()) {
         int var1x = var0.dh().xf();
         int var2x = var0.dh().xg();
         int var3 = var0.dh().xj();
         var0.a(AxisAlignedBB.h((double)var1x, (double)var2x, (double)var3, (double)(var1x + 1), (double)(var2x + 1), (double)(var3 + 1)));
      }
   };

   public Jesus_VanillaMode(String var1, JesusModule var2) {
      super(var1, var2);
   }
}
