package hackclient.rise;

public final class FullBright_GammaMode extends aks<FullBrightModule> {
   private float avw;
   @EventLink
   public final dk<Event_ff> avx = var0 -> aHu.aLB.clu = 100.0F;

   public FullBright_GammaMode(String var1, FullBrightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.avw = aHu.aLB.clu;
   }

   @Override
   public void onDisable() {
      aHu.aLB.clu = this.avw;
   }
}
