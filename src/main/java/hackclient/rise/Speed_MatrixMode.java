package hackclient.rise;

public class Speed_MatrixMode extends aks<SpeedModule> {
   private final NumberValue Sz = new NumberValue("Timer Boost (on sneak)", this, 30, 1, 100, 0.1);
   private int Sh = 0;
   @EventLink
   public final dk<Event_ee> SA = var1x -> this.Sh++;
   @EventLink
   public final dk<Event_ep> SB = var1x -> {
      boolean var2x = aHu.bki.gX % 0.015625 == 0.0;
      boolean var3 = ait.speed() < 0.2;
      if (var2x || var3) {
         ait.strafe();
      }

      if (aHu.bki.isUsingItem()) {
      }

      if (ait.speed() < 0.195 && !aHu.bki.isUsingItem()) {
         ait.strafe(0.195);
      }

      if (aHu.bki.aO) {
         aHu.bki.uf *= 1.001;
         aHu.bki.uh *= 1.001;
         ait.strafe();
      }

      if (aHu.bki.ae > 1) {
         aHu.bki.ug -= 0.00348;
      }

      if (aHu.bki.tT == 1) {
         ait.partialStrafePercent(65.0);
      }

      if (aiv.ag(aHu.bki.ug)) {
         ait.partialStrafePercent(65.0);
      }

      if (aHu.bki.ae < 12) {
         ait.strafe();
      }

      ait.useDiagonalSpeed();
      if (aHu.aLB.ckP.RQ()) {
         this.Sh = 0;
         ait.strafe(0.07);
         aHu.bka.dDF = this.Sz.xq().floatValue();
      } else {
         this.Sh++;
         if (this.Sh == 1) {
            ahu.n(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, aHu.bki.pn, aHu.bki.po, false));
            ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, false));
            ahu.n(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, aHu.bki.pn, aHu.bki.po, false));
         }
      }
   };
   @EventLink
   public final dk<Event_ea> SC = var0 -> {
      var0.setSneak(false);
      var0.setJump(true);
   };
   @EventLink
   public final dk<ej> SD = var0 -> {
      if (aHu.bki.aO && !aHu.bki.isUsingItem()) {
         aHu.bki.jump();
      }
   };

   public Speed_MatrixMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }
}
