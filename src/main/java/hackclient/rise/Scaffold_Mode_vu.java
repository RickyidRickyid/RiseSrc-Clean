package hackclient.rise;

public class Scaffold_Mode_vu extends aks<ScaffoldModule> {
   private boolean En;
   @EventLink(
      cH = 3
   )
   private final dk<Event_ek> amN = var1x -> {
      if (aHu.bki.aO && !aHu.aLB.ckO.RQ()) {
         aHu.bka.dDF = 1.0029F;
         ait.preventDiagonalSpeed();
         aHu.bki.uh *= 0.998;
         aHu.bki.uf *= 0.998;
      }

      if (aHu.aLB.ckO.RS() && aHu.bki.aO) {
         ait.stop();
         this.En = false;
      }
   };
   @EventLink(
      cH = 3
   )
   private final dk<ej> amO = var1x -> {
      if (aHu.bki.aO) {
         var1x.setPosY(var1x.getPosY() + 1.0E-13);
      }

      if (aHu.bki.aO && !this.En && !aHu.aLB.ckO.RQ()) {
         ait.stop();
         var1x.setPosY(var1x.getPosY() + 1.0E-13);
         this.En = true;
      }
   };
   @EventLink
   public final dk<Event_ee> amP = var0 -> var0.setJumpMotion(0.42F);
   @EventLink(
      cH = 4
   )
   public final dk<Event_dx> amQ = var0 -> {
      if (var0.cQ() == null && !var0.isCancelled()) {
         if (var0.cO() == 57) {
            var0.cF();
         }
      }
   };

   public Scaffold_Mode_vu(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.En = true;
      if (!aHu.aLB.ckO.RQ()) {
         ait.stop();
      }

      if (aHu.bki.cuV > 10 && !aHu.aLB.ckO.RQ()) {
         aHu.bki.ug = 0.42;
      }
   }

   @Override
   public void onDisable() {
      ait.stop();
   }
}
