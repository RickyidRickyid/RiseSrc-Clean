package hackclient.rise;

public class Scaffold_NCPMode extends aks<ScaffoldModule> {
   @EventLink
   public final dk<ej> anj = var0 -> {
      if (aHu.aLB.ckO.RQ() && aiv.ay(2)) {
         ahu.n(new net.minecraft.network.play.client.k(null));
         if (aHu.bki.gX % 1.0 <= 0.00153598) {
            aHu.bki.setPosition(aHu.bki.gW, Math.floor(aHu.bki.gX), aHu.bki.gY);
            aHu.bki.ug = 0.42F;
         } else if (aHu.bki.gX % 1.0 < 0.1 && aHu.bki.tT != 0) {
            aHu.bki.ug = 0.0;
            aHu.bki.setPosition(aHu.bki.gW, Math.floor(aHu.bki.gX), aHu.bki.gY);
         }
      }
   };

   public Scaffold_NCPMode(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }
}
