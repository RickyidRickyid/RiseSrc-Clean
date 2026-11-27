package hackclient.rise;

import net.minecraft.item.ai;

public class NoSlow_NCPMode extends aks<NoSlowModule> {
   @EventLink
   public final dk<ej> PO = var1x -> {
      if (this.xk().DS.xq() && aHu.bki.acw()) {
         ahu.m(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.deu, net.minecraft.util.b.dxd, net.minecraft.util.ao.dzG));
      }
   };
   @EventLink
   public final dk<Event_eh> PP = var1x -> {
      if (this.xk().DS.xq() && aHu.bki.acw()) {
         bu var10002 = this.d(bu.class);
         ahu.m(new net.minecraft.network.play.client.k(bu.bO()));
      }
   };
   @EventLink
   public final dk<Event_en> PQ = var1x -> {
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

   public NoSlow_NCPMode(String var1, NoSlowModule var2) {
      super(var1, var2);
   }
}
