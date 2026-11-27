package hackclient.rise;

public class Scaffold_Mode_vz extends aks<ScaffoldModule> {
   private int and = 5;
   @EventLink
   public final dk<ej> ane = var0 -> {
      if (aHu.aLB.ckO.RQ() && aiv.ay(2) && !ait.isMoving()) {
         if (aHu.bki.gX % 1.0 <= 0.00153598) {
            aHu.bki.setPosition(aHu.bki.gW, Math.floor(aHu.bki.gX), aHu.bki.gY);
            aHu.bki.ug = 0.42F;
         } else if (aHu.bki.gX % 1.0 < 0.1 && aHu.bki.tT != 0) {
            aHu.bki.ug = 0.0;
            aHu.bki.setPosition(aHu.bki.gW, Math.floor(aHu.bki.gX), aHu.bki.gY);
         }
      }

      if (ait.isMoving() && aHu.aLB.ckO.RQ() && aHu.bki.aO) {
         aHu.bki.jump();
      }
   };
   @EventLink
   public final dk<Event_fj> anf = var0 -> {
      if (ait.isMoving()
         && aHu.bki.ug > -0.09800000190734864
         && var0.ds() instanceof net.minecraft.network.play.client.k var2x
         && var2x.yY().equals(new net.minecraft.util.b(aHu.bki.gW, aHu.bki.gX - 1.4, aHu.bki.gY))) {
         aHu.bki.ug = -0.09800000190734864;
      }
   };

   public Scaffold_Mode_vz(String var1, ScaffoldModule var2) {
      super(var1, var2);
   }
}
