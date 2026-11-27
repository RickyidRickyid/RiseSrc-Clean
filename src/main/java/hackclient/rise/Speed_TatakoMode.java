package hackclient.rise;

import net.minecraft.util.Vec3;

public class Speed_TatakoMode extends aks<SpeedModule> {
   public Vec3 LA = new Vec3(0.0, 0.0, 0.0);
   int dE = 0;
   float jp = 0.0F;
   float jq = 0.0F;
   @EventLink(
      cH = 3
   )
   dk<Event_ea> yt = var1x -> {
      this.jp = var1x.getForward();
      this.jq = var1x.getStrafe();
   };
   @EventLink
   public final dk<Event_ep> SZ = var1x -> {
      if (ait.isMoving() && aHu.bki.aO) {
         aHu.bki.jump();
         this.dE++;
      }

      if (aHu.bki.aO) {
         ait.moveFlying(0.005);
         ait.partialStrafePercent(95.0);
      }

      if (aHu.bki.tT == 1) {
         ait.partialStrafePercent(60.0);
      }

      if (aHu.bki.tT == 2) {
         ait.partialStrafePercent(50.0);
      } else {
         ait.partialStrafePercent(1.0);
      }

      if (aHu.bki.tT == 1) {
         aHu.bki.ug = ait.predictedMotion(aHu.bki.ug + 0.12, 2);
      }

      double var2x = Math.hypot(aHu.bki.uf - (aHu.bki.cvC - aHu.bki.cvF), aHu.bki.uh - (aHu.bki.cvE - aHu.bki.cvH));
      if (var2x < 0.005) {
         ait.strafe();
      }

      ait.moveFlying(8.0E-4);
      ait.preventDiagonalSpeed();
   };
   @EventLink(
      cH = 1
   )
   dk<Event_ek> dq = var1x -> bs.a(new Vector2f((float)Math.toDegrees(ait.h(this.jp, this.jq)), aHu.bki.po), 10.0, cb.gG);

   public Speed_TatakoMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.dE = 0;
   }
}
