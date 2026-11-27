package hackclient.rise;

public class Scaffold_NormalMode_2 extends aks<ScaffoldModule> {
   @EventLink
   public final dk<ej> ank = var0 -> {
      if (aHu.aLB.ckO.RQ() && aHu.bki.aO) {
         aHu.bki.ug = 0.42F;
      }
   };
   @EventLink
   public final dk<Event_fj> anl = var0 -> {
      if (aHu.bki.ug > -0.0784000015258789
         && var0.ds() instanceof net.minecraft.network.play.client.k var2x
         && var2x.yY().equals(new net.minecraft.util.b(aHu.bki.gW, Math.floor(aHu.bki.gX) - 2.0, aHu.bki.gY))) {
         aHu.bki.ug = -0.0784000015258789;
      }
   };

   public Scaffold_NormalMode_2(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }
}
