package hackclient.rise;

public class Step_NCPPacketlessMode extends aks<StepModule> {
   private boolean UA;
   @EventLink
   public final dk<ej> UB = var1x -> {
      if (aHu.bki.aO && aHu.bki.cvm && !aHu.bki.a(net.minecraft.potion.a.djT)) {
         aHu.bki.jump();
         ait.stop();
         this.UA = true;
      }

      if (aHu.bki.tT == 3 && this.UA) {
         aHu.bki.ug = ait.predictedMotion(aHu.bki.ug, 2);
         ait.strafe(ait.getAllowedHorizontalDistance() * 0.6 - Math.random() / 100.0 - 0.05);
         this.UA = false;
      }
   };

   public Step_NCPPacketlessMode(String var1, StepModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      aHu.bki.cvJ = 0.6F;
   }
}
