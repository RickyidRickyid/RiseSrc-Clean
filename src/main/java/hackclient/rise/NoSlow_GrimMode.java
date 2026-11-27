package hackclient.rise;

import net.minecraft.item.ai;

public class NoSlow_GrimMode extends aks<NoSlowModule> {
   @EventLink
   public final dk<ej> Pu = var1x -> {
      this.hW();
      this.hX();
      this.hY();
      this.hZ();
   };
   @EventLink
   public final dk<Event_en> Pv = var1x -> {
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

   public NoSlow_GrimMode(String var1, NoSlowModule var2) {
      super(var1, var2);
   }

   private void hW() {
      if (this.xk().DQ.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.bg) {
         this.ia();
      }
   }

   private void hX() {
      if (this.xk().DR.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.by) {
         this.ia();
      }
   }

   private void hY() {
      if (this.xk().DS.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.cp) {
         this.ia();
      }
   }

   private void hZ() {
      if (this.xk().DT.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof ai) {
         this.ia();
      }
   }

   private void ia() {
      bu var10002 = this.d(bu.class);
      ahu.m(new net.minecraft.network.play.client.l(bu.bQ() % 8 + 1));
      var10002 = this.d(bu.class);
      ahu.m(new net.minecraft.network.play.client.l(bu.bQ()));
   }
}
