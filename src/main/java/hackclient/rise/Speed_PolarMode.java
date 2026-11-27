package hackclient.rise;

public class Speed_PolarMode extends aks<SpeedModule> {
   private int Sh = 0;
   @EventLink(
      cH = 4
   )
   public final dk<Event_ek> Si = var0 -> {
      aHu.bka.dDF = 1.009F;
      if (!aHu.bki.aO && aHu.aLB.ckK.RQ() && !bs.bd()) {
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ep> Sj = var1x -> {
      if (aHu.bki.tT == 1) {
      }

      if (aHu.bki.tT == 5 && this.Sh % 2 != 0) {
         aHu.bki.ug -= 0.03;
      }

      if (aHu.bki.aO) {
         aHu.bki.jump();
      }

      if (this.Sh % 2 != 0) {
         ChatUtil.c(aHu.bki.tT);
      }

      ait.moveFlying(0.002);
   };
   @EventLink
   public final dk<Event_ee> Sk = var1x -> this.Sh++;

   public Speed_PolarMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }
}
