package hackclient.rise;

import net.minecraft.block.BlockAir;

public class Step_NCPMode extends aks<StepModule> {
   private final NumberValue UC = new NumberValue("Height", this, 1, 1, 2.5, 0.1);
   private final NumberValue UD = new NumberValue("Timer", this, 0.5, 0.1, 1, 0.1);
   private final BooleanValue UE = new BooleanValue("Reverse", this, false);
   @EventLink
   public final dk<ej> UF = var1x -> {
      if (aHu.bki.aO && !aiv.wd()) {
         aHu.bki.cvJ = this.UC.xq().floatValue();
      } else {
         aHu.bki.cvJ = 0.6F;
      }

      if (this.UE.xq() && !(aiv.q(0.0, (double)(-(this.UC.xq().intValue() + 1)), 0.0) instanceof BlockAir) && !aiv.wd()) {
         for (int var2x = 1; var2x < this.UC.xq().intValue() + 1; var2x++) {
            aHu.bki.ug -= (double)var2x;
         }
      }
   };
   @EventLink
   public final dk<Event_fd> UG = var1x -> {
      if (aHu.bki.aO && !aiv.wd()) {
         double var2x = var1x.db();
         if (!(var2x <= 0.6)) {
            double[] var4;
            if (var2x > 2.019) {
               var4 = new double[]{0.425, 0.821, 0.699, 0.599, 1.022, 1.372, 1.652, 1.869, 2.019, 1.919};
            } else if (var2x > 1.869) {
               var4 = new double[]{0.425, 0.821, 0.699, 0.599, 1.022, 1.372, 1.652, 1.869};
            } else if (var2x > 1.5) {
               var4 = new double[]{0.425, 0.821, 0.699, 0.599, 1.022, 1.372, 1.652};
            } else if (var2x > 1.015) {
               var4 = new double[]{0.42, 0.7532, 1.01, 1.093, 1.015};
            } else if (var2x > 0.875) {
               var4 = new double[]{0.42, 0.7532};
            } else {
               var4 = new double[]{0.39, 0.6938};
            }

            aHu.bka.dDF = this.UD.xq().floatValue();

            for (double var8 : var4) {
               ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + var8 + Math.random() / 2000.0, aHu.bki.gY, false));
            }
         }
      }
   };

   public Step_NCPMode(String var1, StepModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      aHu.bki.cvJ = 0.6F;
   }
}
