package hackclient.rise;

public class Scaffold_WatchdogMode_2 extends aks<ScaffoldModule> {
   private int hV;
   @EventLink(
      cH = 0
   )
   public final dk<Event_ep> amV = var1x -> {
      this.hV++;
      aHu.aLB.ckQ.az(true);
      aHu.bki.setSprinting(true);
      double var2x = aHu.bki.a(net.minecraft.potion.a.djM) ? 0.118 : 0.083;
      if (aHu.bki.aO) {
         ait.strafe(var2x - (aHu.bki.abP <= 40 ? 0.1 : 0.0) - Math.random() * 1.0E-4);
      }

      if (ait.speed() >= var2x && !aHu.aLB.ckO.RQ()) {
         ait.moveFlying((ait.speed() - var2x) * -1.0);
      }
   };
   @EventLink
   public final dk<Event_fj> amW = var0 -> {
   };

   public Scaffold_WatchdogMode_2(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      aHu.bki.cLJ.cNa = false;
      aHu.bka.dDF = 1.0F;
   }
}
