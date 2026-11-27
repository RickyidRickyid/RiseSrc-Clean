package hackclient.rise;

public class Scaffold_AirJumpMode extends aks<ScaffoldModule> {
   @EventLink
   public final dk<ej> anc = var0 -> {
      if (aHu.aLB.ckO.RQ() && aHu.bki.aUE % 2 == 0 && aiv.ay(2)) {
         aHu.bki.ug = 0.42F;
         var0.setOnGround(true);
      }
   };

   public Scaffold_AirJumpMode(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }
}
