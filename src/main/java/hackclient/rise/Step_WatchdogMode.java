package hackclient.rise;

import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStairs;

public class Step_WatchdogMode extends aks<StepModule> {
   private boolean UA;
   @EventLink
   public final dk<Event_ek> UU = var0 -> {
   };
   @EventLink
   public final dk<ej> UV = var0 -> {
      if (aHu.bki.aO) {
      }
   };
   private double UJ;
   private int hV;
   private long UW;
   private boolean Mj = false;
   @EventLink
   public final dk<ej> UX = var1x -> {
      if (!this.e(ScaffoldModule.class).isEnabled()) {
         if (aHu.bki.aO && !aiv.wd() && !aHu.aLB.ckO.RQ()) {
            aHu.bki.cvJ = 1.0F;
         } else {
            aHu.bki.cvJ = 0.6F;
         }
      }
   };
   @EventLink
   public final dk<Event_fd> UY = var1x -> {
      ait.strafe(ait.vX());
      double var2x = var1x.db();
      this.UJ = var2x;
      if (this.e(SpeedModule.class).isEnabled() && var2x > 0.6F) {
         this.e(SpeedModule.class).setEnabled(false);
         this.Mj = true;
      }

      if (!this.e(ScaffoldModule.class).isEnabled()) {
         aHu.bki.cvJ = 1.0F;
         if (aHu.bki.aO
            && !aiv.wd()
            && !(aiv.p(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY) instanceof BlockSlab)
            && !(aiv.p(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY) instanceof BlockStairs)) {
            if (!(var2x <= 0.6F)) {
               double[] var4 = new double[0];
               if (var2x == 1.0) {
                  var4 = new double[]{0.42F, 0.75, 1.0};
               }

               this.UW = System.currentTimeMillis() + 300L;

               for (double var8 : var4) {
                  aHu.bka.dDF = 0.25F;
                  ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + var8, aHu.bki.gY, false));
                  this.hV = 0;
               }
            }
         }
      }
   };
   @EventLink
   public final dk<Event_ff> UZ = var1x -> {
      this.hV++;
      if (this.hV == 1) {
         aHu.bka.dDF = 1.0F;
      }

      if (this.Mj && System.currentTimeMillis() > this.UW) {
         this.e(SpeedModule.class).setEnabled(true);
         this.Mj = false;
         this.UW = 0L;
      }
   };

   public Step_WatchdogMode(String var1, StepModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      aHu.bki.cvJ = 0.6F;
      this.Mj = false;
      this.UW = 0L;
   }
}
