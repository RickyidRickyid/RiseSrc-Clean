package hackclient.rise;

import net.minecraft.block.BlockAir;
import net.minecraft.util.AxisAlignedBB;

public class Phase_NormalMode extends aks<PhaseModule> {
   private boolean QH;
   @EventLink
   public final dk<ej> QI = var1x -> {
      this.QH = false;
      double var2x = Math.toRadians((double)aHu.bki.pn);
      double var4 = Math.sin(var2x);
      double var6 = Math.cos(var2x);
      if (aHu.bki.cvm) {
         aHu.bki.setPosition(aHu.bki.gW - var4 * 0.005, aHu.bki.gX, aHu.bki.gY + var6 * 0.005);
         this.QH = true;
      } else if (aiv.we()) {
         ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW - var4 * 3.5, aHu.bki.gX, aHu.bki.gY + var6 * 3.5, false));
         aHu.bki.uf *= 0.3;
         aHu.bki.uh *= 0.3;
         this.QH = true;
      }
   };
   @EventLink
   public final dk<Event_et> QJ = var1x -> {
      if (var1x.dg() instanceof BlockAir && this.QH) {
         double var2x = (double)var1x.dh().xf();
         double var4 = (double)var1x.dh().xg();
         double var6 = (double)var1x.dh().xj();
         if (var4 < aHu.bki.gX) {
            var1x.a(AxisAlignedBB.h(-15.0, -1.0, -15.0, 15.0, 1.0, 15.0).ag(var2x, var4, var6));
         }
      }
   };

   public Phase_NormalMode(String var1, PhaseModule var2) {
      super(var1, var2);
   }
}
