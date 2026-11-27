package hackclient.rise;

public class AutoClicker_NormalMode extends aks<AutoClickerModule> {
   private final BoundsNumberValue Cm = new BoundsNumberValue("CPS", this, 8, 14, 1, 20, 0.1);
   private final BooleanValue Cn = new BooleanValue("Right Click", this, false);
   private final BooleanValue Co = new BooleanValue("Left Click", this, true);
   private final BooleanValue Cp = new BooleanValue("Hit Select", this, false);
   private final BooleanValue Cq = new BooleanValue("Break Blocks", this, true);
   private final BooleanValue Cr = new BooleanValue("ButterFly", this, true);
   private final rip.vantage.commons.util.time.a Cs = new rip.vantage.commons.util.time.a();
   private int Ct;
   private int BX;
   private long nV;
   @EventLink
   public final dk<Event_ff> Cu = var1x -> {
      this.BX++;
      if (this.Cs.T(this.nV) && (!this.Cp.xq() || this.BX >= 10 || aHu.bki.cxN > 0 && this.Cs.T(this.nV)) && aHu.bkp == null) {
         long var2x = (long)((double)this.Cm.xx().longValue() * 1.5);
         if (aHu.aLB.ckU.RQ()) {
            this.Ct++;
         } else {
            this.Ct = 0;
         }

         if (this.nV >= 100L && this.Cr.xq()) {
            this.nV = (long)(Math.random() * 100.0);
         } else {
            this.nV = 1000L / var2x;
         }

         if (this.Cn.xq() && aHu.aLB.ckS.RQ() && !aHu.aLB.ckU.RQ()) {
            aiv.h(1, true);
            if (Math.random() > 0.9) {
               aiv.h(1, true);
            }
         }

         if (!this.Co.xq() || this.Ct <= 1 || aHu.aLB.ckS.RQ() || this.Cq.xq() && aHu.bkA != null && aHu.bkA.dCK == net.minecraft.util.cf.dCO) {
            if (!this.Cq.xq()) {
               aHu.bjS.bGV = 0.0F;
            }
         } else {
            aiv.h(0, true);
         }

         this.Cs.aX();
      }
   };
   @EventLink
   public final dk<Event_er> Cv = var1x -> this.BX = 0;

   public AutoClicker_NormalMode(String var1, AutoClickerModule var2) {
      super(var1, var2);
   }
}
