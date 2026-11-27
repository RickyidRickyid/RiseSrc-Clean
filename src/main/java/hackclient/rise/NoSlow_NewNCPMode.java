package hackclient.rise;

import net.minecraft.item.ai;

public class NoSlow_NewNCPMode extends aks<NoSlowModule> {
   private int zl;
   @EventLink
   public final dk<ej> PR = var1x -> {
      this.zl++;
      this.hW();
      this.hX();
      this.hY();
   };
   @EventLink
   public final dk<Event_en> PS = var1x -> {
      if (a.a.g().c(KillAuraModule.class).jF == null) {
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
   @EventLink
   public final dk<Event_fe> PT = var1x -> this.zl = 0;

   public NoSlow_NewNCPMode(String var1, NoSlowModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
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

   private void ia() {
      if (this.zl > 10 && !bb.a(false, true, true, false, false) && a.a.g().c(KillAuraModule.class).jF == null) {
         ahu.m(new net.minecraft.network.play.client.k(new net.minecraft.util.b(-1, -1, -1), 5, null, 0.0F, 0.0F, 0.0F));
      }
   }
}
