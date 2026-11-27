package hackclient.rise;

public final class Phase_NCPMode extends aks<PhaseModule> {
   private boolean QA;
   private boolean QB;
   private int FZ;
   private int QC;
   @EventLink
   private final dk<Event_fa> QD = var1x -> {
      boolean var2x = aiv.we();
      if (this.FZ >= 0 && var2x) {
         this.QB = true;
      }

      if (this.FZ >= 0 && this.QB && !var2x) {
         this.QA = false;
         this.FZ = -1;
      } else {
         if (aHu.bki.cvm && this.FZ != 0) {
            this.kw_if();
         }

         if (this.FZ >= 0) {
            if (this.FZ == 0) {
               this.b(var1x, 0.0);
               if (ait.isMoving()) {
                  double var3 = ait.direction();
                  aHu.bki.setPosition(aHu.bki.gW - Math.sin(var3) * 6.000000238415E-4, aHu.bki.gX, aHu.bki.gY + Math.cos(var3) * 6.000000238415E-4);
               }
            } else {
               if (!var2x) {
                  this.QA = false;
                  this.b(var1x, 0.0);
                  return;
               }

               this.b(var1x, this.QA ? 0.617 : 0.03);
            }

            this.FZ++;
         }
      }
   };
   @EventLink
   private final dk<ej> QE = var1x -> {
      float var2x = var1x.getYaw();
      float var3 = var1x.getPitch();
      boolean var4 = false;
      if (aHu.aLB.ckP.RQ() && !ait.isMoving()) {
         double var5 = aHu.bki.gX;
         if (aiv.af(0.001F) && !aiv.we()) {
            aHu.bki.setPosition(aHu.bki.gW, var5 - 1.0, aHu.bki.gY);
            var1x.setPosY(var5 - 1.0);
            var1x.k(true);
            var2x += 10.0F;
            var4 = true;
            aHu.bki.ug = 0.0;
         } else if (var5 == (double)((int)var5)) {
            aHu.bki.setPosition(aHu.bki.gW, var5 - 0.3, aHu.bki.gY);
         }
      }

      if (this.FZ > 0 && this.QA && aiv.we()) {
         this.QC++;
         var2x += (float)Math.sin((double)this.QC) * 5.0F;
         var3 += (float)Math.cos((double)this.QC) * 5.0F;
         var4 = true;
      }

      if (var4) {
         bs.d(false);
         bs.a(new Vector2f(var2x, var3), 10.0, cb.gG);
      }

      if (this.FZ >= 0) {
         var1x.k(true);
      }
   };
   @EventLink
   private final dk<Event_fe> QF = var1x -> {
      var1x.setYaw(aHu.bki.pn);
      var1x.setPitch(aHu.bki.po);
      this.QA = true;
   };
   @EventLink
   private final dk<Event_el> QG = Event_dh::cF;

   public Phase_NCPMode(String var1, PhaseModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.QA = false;
      this.QB = false;
      this.QC = 0;
      this.FZ = -1;
      if (aHu.bki != null && aHu.bki.cvm) {
         this.kw_if();
      }
   }

   private void kw_if() {
      if (this.FZ < 0) {
         this.QB = false;
      }

      this.FZ = 0;
      if (aHu.bki.aO) {
         ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + 0.0626, aHu.bki.gY, false));
      }
   }

   private void b(Event_fa var1, double var2) {
      ait.c(var1, var2);
      aHu.bki.uf = var1.getPosX();
      aHu.bki.uh = var1.getPosZ();
   }
}
