package hackclient.rise;

public final class vx implements aeh {
   private ScaffoldModule amX;
   private static final double amY = 0.001;
   private boolean amZ;
   @EventLink(
      cH = 3
   )
   public final dk<ej> ana = var1x -> {
      if (!this.lm()) {
         this.unregister();
      } else {
         if (!var1x.isOnGround() && !aHu.bki.aO) {
            if (!this.amX.isEnabled()) {
               this.unregister();
            }
         } else {
            if (!this.e(DisablerModule.class).wv.xq() || !this.e(DisablerModule.class).isEnabled()) {
               if (aHu.bki.aUE % 3 == 0 && aHu.bki.cuV > 2 && !aHu.aLB.ckO.RQ()) {
                  if (this.e(ScaffoldModule.class).isEnabled() && !aHu.aLB.ckS.RQ() && !aHu.aLB.ckP.RQ()) {
                     var1x.setPosY(var1x.getPosY() + 0.001);
                  }
               } else if (this.e(ScaffoldModule.class).isEnabled()) {
               }
            }

            this.amZ = true;
         }

         if (this.e(ScaffoldModule.class).isEnabled() && aHu.aLB.ckP.RS() && aHu.bki.aUE % 3 == 1) {
            aHu.aLB.ckP.az(false);
         }

         if (this.e(ScaffoldModule.class).isEnabled() && aHu.aLB.ckP.RS()) {
            ait.stop();
            aHu.bka.dDF = 0.5F;
            ahu.m(new net.minecraft.network.play.client.e(aHu.bki.aO));
         }
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ee> anb = var1x -> {
      if (aHu.bki.aUE % 3 == 1 && aHu.bki.cuV > 2 && this.e(ScaffoldModule.class).isEnabled()) {
         var1x.cF();
      }
   };

   public vx(ScaffoldModule var1) {
      this.amX = var1;
   }

   private void unregister() {
      a.a.e().c(this);
      this.amZ = false;
   }

   private boolean lm() {
      return this.amX.isEnabled() || this.amZ;
   }

   public void onEnable() {
      a.a.e().b(this);
   }
}
