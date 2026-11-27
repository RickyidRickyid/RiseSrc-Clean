package hackclient.rise;

import net.minecraft.item.ai;

public class NoSlow_MatrixMode extends aks<NoSlowModule> {
   @EventLink
   public final dk<Event_en> PB = var1x -> {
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
   };
   @EventLink
   public final dk<Event_ep> PC = var1x -> {
      if (this.xk().DQ.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.bg) {
         if (aHu.bki.cuV > 1) {
            ait.strafe(0.0265);
         } else if (!this.e(SpeedModule.class).isEnabled()) {
            aHu.bki.uf *= 0.992;
            aHu.bki.uh *= 0.992;
         } else {
            aHu.bki.uf *= 0.99;
            aHu.bki.uh *= 0.99;
         }
      }

      if (this.xk().DR.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.by) {
         if (aHu.bki.cuV > 1) {
            ait.strafe(0.0265);
         } else if (!this.e(SpeedModule.class).isEnabled()) {
            aHu.bki.uf *= 0.992;
            aHu.bki.uh *= 0.992;
         } else {
            aHu.bki.uf *= 0.99;
            aHu.bki.uh *= 0.99;
         }
      }

      if (this.xk().DS.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.cp) {
         if (aHu.bki.cuV > 1) {
            ait.strafe(0.0265);
         } else if (!this.e(SpeedModule.class).isEnabled()) {
            aHu.bki.uf *= 0.992;
            aHu.bki.uh *= 0.992;
         } else {
            aHu.bki.uf *= 0.99;
            aHu.bki.uh *= 0.99;
         }
      }

      if (this.xk().DT.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof ai) {
         if (aHu.bki.cuV > 1) {
            ait.strafe(0.0265);
         } else if (!this.e(SpeedModule.class).isEnabled()) {
            aHu.bki.uf *= 0.992;
            aHu.bki.uh *= 0.992;
         } else {
            aHu.bki.uf *= 0.99;
            aHu.bki.uh *= 0.99;
         }
      }
   };

   public NoSlow_MatrixMode(String var1, NoSlowModule var2) {
      super(var1, var2);
   }
}
