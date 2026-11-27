package hackclient.rise;

public final class FullBright_EffectMode extends aks<FullBrightModule> {
   @EventLink
   public final dk<Event_ff> avv = var0 -> aHu.bki.b(new net.minecraft.potion.d(net.minecraft.potion.a.dkb.dkr, Integer.MAX_VALUE, 1));

   public FullBright_EffectMode(String var1, FullBrightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      if (aHu.bki.a(net.minecraft.potion.a.dkb)) {
         aHu.bki.eL(net.minecraft.potion.a.dkb.dkr);
      }
   }
}
