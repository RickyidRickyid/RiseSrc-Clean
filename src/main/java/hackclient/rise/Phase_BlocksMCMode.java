package hackclient.rise;

import net.minecraft.block.BlockLiquid;

public class Phase_BlocksMCMode extends aks<PhaseModule> {
   private int Qm = 1;
   @EventLink
   public final dk<Event_ff> Qn = var1x -> {
      if (aHu.bki != null && aHu.bkd != null) {
         switch (this.Qm) {
            case 1:
               if (aHu.aLB.ckO.RQ() && !aHu.bkd.aG(aHu.bki.yY())) {
                  aHu.bki.ug = 0.42;
                  this.Qm++;
               }

               aHu.bki.aO = true;
               break;
            case 2:
               aHu.bki.ug = 0.33;
               this.Qm++;
               break;
            case 3:
               aHu.bki.ug = 0.25;
               this.Qm++;
         }

         if (this.Qm > 3 || this.Qm == 0) {
            this.Qm = 1;
         }

         aHu.bki.cvK = true;
      }
   };
   @EventLink
   public final dk<Event_ep> Qo = var0 -> {
      if (aHu.bki != null) {
         if (aHu.bki.isSneaking()) {
            var0.setSpeed(0.179);
         }
      }
   };
   @EventLink
   public final dk<Event_et> Qp = var0 -> {
      if (aHu.bki != null) {
         if (!(var0.dg() instanceof BlockLiquid)) {
            if ((double)var0.dh().xg() >= aHu.bki.gX) {
               var0.a(null);
            }
         }
      }
   };
   @EventLink
   public final dk<Event_el> Qq = var0 -> var0.cF();

   public Phase_BlocksMCMode(String var1, PhaseModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.Qm = 1;
      if (aHu.bki != null) {
         aHu.bki.ug = 0.0;
      }
   }

   @Override
   public void onDisable() {
      if (aHu.bki != null) {
         aHu.bki.cvK = false;
      }

      this.Qm = 1;
   }
}
