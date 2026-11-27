package hackclient.rise;

public class WTap_LegitMode extends aks<WTapModule_2> {
   private boolean Cw;
   private boolean Cx;
   @EventLink
   public final dk<Event_er> Cy = var1x -> {
      this.Cx = Math.random() * 100.0 < this.xk().Cg.xq().doubleValue() && var1x.dd().cxN >= 6;
      if (this.Cx && !this.Cw) {
         if (aHu.bki.isSprinting() || aHu.aLB.ckQ.RQ()) {
            aHu.aLB.ckQ.az(true);
            this.Cw = true;
         }
      }
   };
   @EventLink
   public final dk<ej> Cz = var1x -> {
      if (this.Cx) {
         if (this.Cw && Math.random() * 100.0 < this.xk().Cg.xq().doubleValue()) {
            aHu.aLB.ckQ.az(false);
            this.Cw = false;
         }
      }
   };

   public WTap_LegitMode(String var1, WTapModule_2 var2) {
      super(var1, var2);
   }
}
