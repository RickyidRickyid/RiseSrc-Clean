package hackclient.rise;

import net.minecraft.item.ai;

public class NoSlow_PredictionMode extends aks<NoSlowModule> {
   private final NumberValue Qa = new NumberValue("Amount", this, 2, 2, 5, 1);
   @EventLink
   public final dk<Event_en> Qb = var1x -> {
      if (aHu.bki.cuV % this.Qa.xq().intValue() != 0 && aHu.bki.aO) {
         if (this.xk().DQ.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.bg) {
            var1x.cF();
         }

         if (this.xk().DR.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.by) {
            var1x.cF();
         }

         if (this.xk().DS.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.cp) {
            var1x.cF();
         }

         if (this.xk().DT.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof ai) {
            var1x.cF();
         }
      }
   };

   public NoSlow_PredictionMode(String var1, NoSlowModule var2) {
      super(var1, var2);
   }
}
