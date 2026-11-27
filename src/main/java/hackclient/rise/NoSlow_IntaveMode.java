package hackclient.rise;

import net.minecraft.item.Item;
import net.minecraft.item.ai;

public class NoSlow_IntaveMode extends aks<NoSlowModule> {
   boolean bi;
   @EventLink
   public final dk<ej> Pw = var1x -> {
      if (aHu.bki.acA() != null) {
         Item var2x = aHu.bki.acA().bP();
         if (aHu.bki.isUsingItem()) {
            if (var2x instanceof net.minecraft.item.cp && this.xk().DS.xq()) {
               bc.cR = true;
               if (aHu.bki.aUE % 5 == 0) {
                  ahu.m(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.deu, net.minecraft.util.b.dxd, net.minecraft.util.ao.dzG));
                  bc.dispatch();
                  aHu.BG().u(new net.minecraft.network.play.client.k(aHu.bki.acA()));
               }
            } else if (var2x instanceof net.minecraft.item.bg && this.xk().DQ.xq() || var2x instanceof ai && this.xk().DT.xq()) {
               bc.cR = true;
            }

            this.bi = true;
         } else if (this.bi) {
            this.bi = false;
            bc.cR = false;
         }
      }
   };
   @EventLink
   public final dk<Event_en> Px = var1x -> {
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

   public NoSlow_IntaveMode(String var1, NoSlowModule var2) {
      super(var1, var2);
   }
}
