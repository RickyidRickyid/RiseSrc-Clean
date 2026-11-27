package hackclient.rise;

import net.minecraft.block.BlockAir;
import net.minecraft.init.Blocks;

public class Scaffold_Mode_vm extends aks<ScaffoldModule> {
   @EventLink
   public final dk<ej> amo = var0 -> {
      if (aHu.bki.aO) {
      }
   };
   @EventLink(
      cH = 1
   )
   public final dk<Event_ek> amp = var1x -> {
      boolean var2x = aHu.bki.aI == this.xk().OC;
      bu var10000 = this.d(bu.class);
      if (bu.bO() != null && aHu.bki.gX > this.xk().OC && aHu.bki.gX + ait.predictedMotion(aHu.bki.ug, 3) < this.xk().OC + 1.0) {
         var10000 = this.d(bu.class);
         bu.setSlot(aiy.wr());
         var10000 = this.d(bu.class);
         if (bu.bO().daq > 0) {
            aHu.BA();
         }
      }

      if (!var2x && aHu.bki.aO) {
         aHu.bki.jump();
         ait.strafe();
      }

      if (aHu.bki.tT == 4 && !aHu.aLB.ckO.RQ()) {
         aHu.bki.ug -= -0.09800000190735147;
      }

      if (aHu.bki.tT == 1 && !aHu.aLB.ckO.RQ()) {
         ait.strafe();
      }

      if (aiv.q(0.0, aHu.bki.ug, 0.0) != Blocks.cOs && aHu.bki.tT > 2) {
         ait.strafe();
      }

      aHu.bki.bob = ait.isMoving();
   };

   public Scaffold_Mode_vm(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      if (!(aiv.p(aHu.bki.gW, aHu.bki.aI - 2.0, aHu.bki.gX) instanceof BlockAir)) {
         this.xk().OC = aHu.bki.aI - 1.0;
      }
   }

   @Override
   public void onDisable() {
      if (!(aiv.p(aHu.bki.gW, aHu.bki.aI - 2.0, aHu.bki.gX) instanceof BlockAir)) {
         this.xk().OC = aHu.bki.aI - 1.0;
      }
   }
}
