package hackclient.rise;

import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStairs;

public final class TerrainSpeed_WatchdogMode extends aks<TerrainSpeedModule> {
   private int Vi;
   private int Vj;
   @EventLink
   public final dk<Event_ep> VE = var1x -> {
      if (aiv.p(aHu.bki.gW, aHu.bki.gX - 0.5, aHu.bki.gY) instanceof BlockSlab
         && aHu.bki.gX == Math.floor(aHu.bki.gX) + 0.5
         && !this.e(ScaffoldModule.class).isEnabled()
         && !this.e(SpeedModule.class).isEnabled()
         && this.e(KillAuraModule.class).jF == null
         && !aHu.aLB.ckM.RQ()) {
         if (aHu.bki.a(net.minecraft.potion.a.djM)) {
            double[] var10000 = new double[]{0.276, 0.309, 0.349, 0.3967};
         }

         this.Vj = 0;
      } else {
         this.Vj++;
         if (this.Vj == 1) {
            var1x.setFriction(var1x.getFriction() * 0.9F);
         }
      }

      if (aiv.p(aHu.bki.gW, aHu.bki.gX - 0.5, aHu.bki.gY) instanceof BlockStairs
         && !this.e(ScaffoldModule.class).isEnabled()
         && !this.e(SpeedModule.class).isEnabled()
         && this.e(KillAuraModule.class).jF == null
         && aHu.aLB.ckK.RQ()) {
         if (aHu.bki.gX == Math.floor(aHu.bki.gX) + 0.5 || this.Vi == 0) {
            var1x.setFriction((float)((double)var1x.getFriction() * 3.98));
            this.Vi = 0;
         }
      } else {
         this.Vi++;
         if (this.Vi == 1) {
            ait.stop();
         }
      }
   };
   @EventLink
   public final dk<Event_fa> VF = var1x -> {
      if (this.Vi < 2) {
         var1x.setPosY(-0.0784);
         aHu.aLB.ckO.az(false);
      }
   };

   public TerrainSpeed_WatchdogMode(String var1, TerrainSpeedModule var2) {
      super(var1, var2);
   }
}
