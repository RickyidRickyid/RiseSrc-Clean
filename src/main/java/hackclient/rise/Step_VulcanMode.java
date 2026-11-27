package hackclient.rise;

public class Step_VulcanMode extends aks<StepModule> {
   @EventLink
   public final dk<ej> US = var0 -> {
      if (aHu.bki.cyE > 11) {
         aHu.bki.cvJ = 1.0F;
      } else {
         aHu.bki.cvJ = 0.6F;
      }
   };
   @EventLink
   public final dk<Event_fd> UT = var0 -> {
      if (var0.db() > 0.6) {
         aHu.bka.dDF = 0.5F;
         ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + 0.5, aHu.bki.gY, true));
      }
   };

   public Step_VulcanMode(String var1, StepModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      aHu.bki.cvJ = 0.6F;
   }
}
