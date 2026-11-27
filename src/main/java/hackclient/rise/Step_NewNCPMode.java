package hackclient.rise;

public class Step_NewNCPMode extends aks<StepModule> {
   private final NumberValue UH = new NumberValue("Height", this, 1, 1, 1.5, 0.1);
   private final NumberValue UI = new NumberValue("Timer", this, 0.5, 0.1, 1, 0.1);
   private double UJ;
   @EventLink
   public final dk<ej> UK = var1x -> {
      if (aHu.bki.aO && !aiv.wd()) {
         aHu.bki.cvJ = this.UH.xq().floatValue();
      } else {
         aHu.bki.cvJ = 0.6F;
      }
   };
   @EventLink
   public final dk<Event_fd> UL = var1x -> {
      if (aHu.bki.aO && !aiv.wd()) {
         double var2x = var1x.db();
         this.UJ = var2x;
         if (!(var2x <= 0.6F)) {
            double[] var4;
            if (var2x > 1.015) {
               var4 = new double[]{0.42F, 0.7532F, 1.0, 0.98F};
            } else if (var2x > 0.875) {
               var4 = new double[]{0.42F, 0.7532F, 1.0};
            } else {
               var4 = new double[]{0.39F, 0.6938F};
            }

            aHu.bka.dDF = this.UI.xq().floatValue();

            for (double var8 : var4) {
               ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + var8, aHu.bki.gY, false));
            }
         }
      }
   };
   @EventLink
   private final dk<Event_fj> UM = var1x -> {
      double[] var2x;
      if (this.UJ > 1.015) {
         var2x = new double[]{0.42F, 0.7532F, 1.0, 0.98F};
      } else if (this.UJ > 0.875) {
         var2x = new double[]{0.42F, 0.7532F, 1.0};
      } else {
         var2x = new double[]{0.39F, 0.6938F};
      }

      if (var1x.ds() instanceof net.minecraft.network.play.client.f && aiv.wa()) {
         for (double var10000 : var2x) {
            ;
         }
      }
   };

   public Step_NewNCPMode(String var1, StepModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      aHu.bki.cvJ = 0.6F;
   }
}
