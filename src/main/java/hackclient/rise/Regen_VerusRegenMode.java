package hackclient.rise;

public final class Regen_VerusRegenMode extends aks<RegenModule> {
   private final NumberValue sr = new NumberValue("Minimum Health", this, 15, 1, 20, 1);
   @EventLink
   public final dk<ej> ss = var1x -> {
      if (aHu.bki.getHealth() < this.sr.xq().floatValue()) {
         for (int var2x = 0; var2x < 30; var2x++) {
            if (aHu.bki.aO) {
               ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, true));
            }
         }
      }
   };

   public Regen_VerusRegenMode(String var1, RegenModule var2) {
      super(var1, var2);
   }
}
