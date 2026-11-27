package hackclient.rise;

public class ca extends am {
   private boolean gC = false;
   private boolean gD = false;
   @EventLink
   public final dk<ej> gE = var1 -> {
      if (this.e(ScaffoldModule.class).aiM.xq().getName().equals("Watchdog Jump") || this.e(ScaffoldModule.class).aiM.xq().getName().equals("Watchdog Fast")) {
         if (this.gD && !aHu.aLB.ckO.RQ() && this.e(ScaffoldModule.class).isEnabled() && !this.e(SpeedModule.class).isEnabled() && ait.isMoving()) {
            if (aHu.bki.a(net.minecraft.potion.a.djM)) {
               ait.strafe(-0.1);
            } else {
               ait.strafe(-0.1);
            }

            aHu.bki.cvk = true;
            bs.d(false);
            bs.a(new Vector2f((float)((double)aHu.bki.pn - 99.99999999999999 + (Math.random() - 0.5) * 3.0), 86.0F), 10.0, cb.gG);
            if (!this.e(SpeedModule.class).isEnabled()) {
            }

            this.gD = false;
            this.gC = true;
         } else if (!aHu.aLB.ckO.RQ() && this.gC && !this.e(SpeedModule.class).isEnabled() && ait.isMoving()) {
            if (this.e(SpeedModule.class).isEnabled()) {
               if (aHu.bki.a(net.minecraft.potion.a.djM)) {
                  ait.strafe(-0.03);
               } else {
                  ait.strafe(-0.03);
               }
            }

            if (!this.e(SpeedModule.class).isEnabled() && !bb.a(false, false, false, true, false)) {
               this.e(ScaffoldModule.class).ajy = this.e(ScaffoldModule.class).ajy.x(0.0, -1.0, 0.0);
            }

            aHu.bki.cvk = true;
            this.gC = false;
         }

         if (!this.e(ScaffoldModule.class).isEnabled() || aHu.bki.abP < 2) {
            this.gD = false;
         }

         if (aHu.aLB.ckO.RQ() && this.e(ScaffoldModule.class).isEnabled()) {
            this.gD = true;
         }
      }
   };
   @EventLink
   public final dk<Event_ep> gF = var1 -> {
      if (this.gD && !aHu.aLB.ckO.RQ() && this.e(ScaffoldModule.class).isEnabled() && !this.e(SpeedModule.class).isEnabled() && ait.isMoving()) {
         aHu.BA();
      }
   };
}
