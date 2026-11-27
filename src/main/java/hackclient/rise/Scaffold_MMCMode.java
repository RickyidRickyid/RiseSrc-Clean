package hackclient.rise;

public class Scaffold_MMCMode extends aks<ScaffoldModule> {
   @EventLink
   public final dk<Event_fj> anh = var0 -> {
      if (aHu.aLB.ckO.RQ()
         && var0.ds() instanceof net.minecraft.network.play.client.k var2x
         && var2x.yY().equals(new net.minecraft.util.b(aHu.bki.gW, aHu.bki.gX - 1.4, aHu.bki.gY))) {
         aHu.aLB.ckQ.az(false);
         aHu.bki.setSprinting(false);
         aHu.bki.ug = 0.42F;
      }
   };

   public Scaffold_MMCMode(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }
}
