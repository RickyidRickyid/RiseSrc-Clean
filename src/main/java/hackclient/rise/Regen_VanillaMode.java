package hackclient.rise;

public final class Regen_VanillaMode extends aks<RegenModule> {
   private final NumberValue so = new NumberValue("Minimum Health", this, 15, 1, 20, 1);
   private final NumberValue sp = new NumberValue("Speed", this, 20, 1, 100, 1);
   @EventLink
   public final dk<ej> sq = var1x -> {
      if (aHu.bki.getHealth() < this.so.xq().floatValue()) {
         for (int var2x = 0; var2x < this.sp.xq().intValue(); var2x++) {
            ahu.m(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, aHu.bki.pn, aHu.bki.po, aHu.bki.aO));
         }
      }
   };

   public Regen_VanillaMode(String var1, RegenModule var2) {
      super(var1, var2);
   }
}
