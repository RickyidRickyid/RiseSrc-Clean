package hackclient.rise;

public class Speed_KoksCraftMode extends aks<SpeedModule> {
   int dE;
   @EventLink
   public final dk<ej> Ss = var1x -> {
      if (aHu.bki.aO) {
         if (aHu.bki.cxN == 0) {
            ait.strafe(ait.getAllowedHorizontalDistance() * 0.99);
         }

         aHu.bki.jump();
         this.dE++;
      }

      if (aHu.bki.tT == 1 && aHu.bki.cxN == 0) {
         aHu.bki.ug = ait.predictedMotion(aHu.bki.ug, this.dE % 2 == 0 ? 2 : 4);
      }
   };

   public Speed_KoksCraftMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.dE = 0;
   }
}
