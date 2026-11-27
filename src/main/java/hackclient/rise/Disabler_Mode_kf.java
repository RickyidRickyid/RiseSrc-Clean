package hackclient.rise;

public class Disabler_Mode_kf extends aks<DisablerModule> {
   private final BooleanValue yu = new BooleanValue("Reset On World Change", this, false);
   private final BooleanValue yv = new BooleanValue("Force low timer when Balance is below 0", this, false);
   private final BooleanValue yw = new BooleanValue("Display", this, false);
   private final BooleanValue yx = new BooleanValue("Pulse", this, false);
   private final BooleanValue yy = new BooleanValue("Hypixel", this, false);
   private final BooleanValue yz = new BooleanValue("Only Still", this, false);
   private double yA = 0.0;
   private final rip.vantage.commons.util.time.a yB = new rip.vantage.commons.util.time.a();
   private final rip.vantage.commons.util.time.a yC = new rip.vantage.commons.util.time.a();
   @EventLink
   public final dk<Event_fj> yD = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.client.e var3) {
         if (!var3.agH()
            && !var3.isMoving()
            && !bb.aW()
            && (!this.yz.xq() || aHu.bki.gW == aHu.bki.cvC && aHu.bki.gX == aHu.bki.cvD && aHu.bki.gY == aHu.bki.cvE)) {
            var1x.cF();
         }

         if (!var1x.isCancelled() || bc.cR) {
            this.yA -= 50.0;
         }

         this.yA = this.yA + (double)this.yB.aLy();
         this.yB.aX();
      }
   };
   @EventLink(
      cH = 0
   )
   public final dk<Event_ek> yE = var1x -> {
      if (this.yy.xq()) {
         bm.a(14000, true, false, false, false);
      }
   };
   @EventLink
   public final dk<ej> yF = var1x -> {
      if (aHu.bki.aUE % 20 == 0 && this.yw.xq()) {
         ChatUtil.b("Balance: " + this.yA);
      }

      if (this.yx.xq() && aHu.bka.dDF > 1.0F) {
         bc.cR = true;
         if (this.yC.T(450L)) {
            this.yC.aX();
            bc.dispatch();
         }
      }
   };
   @EventLink
   public final dk<fh> yG = var1x -> {
      if (this.yu.xq()) {
         this.aX();
         this.yA = 0.0;
      }
   };
   @EventLink
   public final dk<ft> yH = var1x -> {
      if (this.yv.xq() && this.yA < 200.0) {
         aHu.bka.dDF = this.yA < 0.0 ? 0.5F : 1.0F;
      }
   };

   public Disabler_Mode_kf(String var1, DisablerModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.aX();
   }

   @Override
   public void onDisable() {
      bc.cR = false;
   }

   private void aX() {
      this.yA = 0.0;
      this.yB.aX();
   }
}
