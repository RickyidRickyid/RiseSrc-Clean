package hackclient.rise;

import net.minecraft.init.Blocks;
import net.minecraft.item.ai;
import net.minecraft.network.Packet;

public class NoSlow_WatchdogMode extends aks<NoSlowModule> {
   private int tT;
   private boolean dk;
   private boolean vj;
   private Packet<?> Qf;
   private KillAuraModule Qg = null;
   public final BooleanValue Qh = new BooleanValue("Slow down on Slabs", this, true);
   @EventLink
   public final dk<ej> Qi = var1x -> {
      if (aiv.q(0.0, aHu.bki.ug, 0.0) != Blocks.cOs && !aHu.bki.isUsingItem() && this.Qh.xq()) {
         this.vj = false;
      }

      double var2x = var1x.getPosY();
      if (Math.abs(var2x - (double)Math.round(var2x)) > 0.03 && aHu.bki.aO) {
         this.vj = true;
      }

      if (aHu.bki.isUsingItem() && !(aHu.bki.VW().bP() instanceof net.minecraft.item.cp)) {
         if (aHu.bki.aO) {
            this.tT = 0;
         } else {
            this.tT++;
         }

         if (this.tT >= 2) {
            this.dk = false;
            this.Qf = null;
         } else if (aHu.bki.aO && !this.vj) {
            var1x.setPosY(var1x.getPosY() + 0.001);
         }
      }

      if (this.vj && !aHu.bki.aO && aHu.bki.isUsingItem() && !(aHu.bki.VW().bP() instanceof net.minecraft.item.cp)) {
         aHu.bki.uf *= 0.1;
         aHu.bki.uh *= 0.1;
      }
   };
   @EventLink
   public final dk<Event_eb> Qj = var1x -> {
      if (aHu.bki.VW() != null) {
         if (aHu.bki.isUsingItem()
            || aHu.bki.VW().bP() instanceof net.minecraft.item.by && !net.minecraft.item.by.gb(aHu.bki.VW().yP())
            || aHu.bki.VW().bP() instanceof net.minecraft.item.bg
            || aHu.bki.VW().bP() instanceof ai) {
            if (aHu.bki.tT < 2 && aHu.bki.tT != 0 && !this.vj) {
               ChatUtil.b("You must start eating while in the air even with potions");
               var1x.cF();
            } else if (aHu.bki.aO) {
               aHu.bki.jump();
               var1x.cF();
            }
         }
      }
   };
   @EventLink
   private final dk<Event_fj> Qk = var1x -> {
      if (this.Qg == null) {
         this.Qg = this.e(KillAuraModule.class);
      }
   };
   @EventLink
   public final dk<Event_en> Ql = var1x -> {
      if (!this.vj || aHu.bki.aO) {
         if (this.xk().DQ.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.bg) {
            var1x.cF();
         }

         if (this.xk().DR.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.by && !net.minecraft.item.by.gb(aHu.bki.VW().yP())) {
            var1x.cF();
         }

         if (this.xk().DT.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof ai) {
            var1x.cF();
         }
      }

      if (this.xk().DS.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.cp) {
         bu var10002 = this.d(bu.class);
         ahu.m(new net.minecraft.network.play.client.l(bu.bQ() % 7 + (int)(Math.random() * 2.0) + 1));
         var10002 = this.d(bu.class);
         ahu.m(new net.minecraft.network.play.client.l(bu.bQ()));
         var1x.cF();
      }
   };

   public NoSlow_WatchdogMode(String var1, NoSlowModule var2) {
      super(var1, var2);
   }
}
