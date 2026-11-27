package hackclient.rise;

import net.minecraft.block.BlockAir;
import net.minecraft.item.af;

@gm(
   aliases = {"module.ghost.legitscaffold.name", "Eagle"},
   description = "module.ghost.eagle.description",
   category = Category.GHOST
)
public class LegitScaffoldModule extends gj {
   private final BoundsNumberValue AW = new BoundsNumberValue("Length", this, 1, 1, 1, 4, 1);
   private final NumberValue AX = new NumberValue("Sneak speed multiplier", this, 0.3, 0.2, 1, 0.05);
   private final BooleanValue AY = new BooleanValue("Only on ground", this, false);
   private final BooleanValue AZ = new BooleanValue("Only when holding blocks", this, false);
   private final BooleanValue Ba = new BooleanValue("Only when moving backwards", this, false);
   private final BooleanValue Bb = new BooleanValue("Only on Sneak", this, true);
   private boolean Bc;
   private int Bd;
   private int Be;
   @EventLink
   public final dk<ej> Bf = var1 -> {
      if (aHu.bki.VW() != null && !(aHu.bki.VW().bP() instanceof af) && this.AZ.xq()) {
         if (this.Bc) {
            this.Bc = false;
         }
      } else {
         if ((aHu.bki.aO || !this.AY.xq()) && aiv.q(0.0, -1.0, 0.0) instanceof BlockAir && (!aHu.aLB.ckK.RQ() || !this.Ba.xq())) {
            if (!this.Bc) {
               this.Bc = true;
            }
         } else if (this.Bc) {
            this.Bc = false;
         }

         if (this.Bc) {
            this.Be = this.AW.xx().intValue();
            aHu.aLB.ckQ.az(false);
         }

         if (this.Bc) {
            this.Bd++;
         } else {
            this.Bd = 0;
         }
      }
   };
   @EventLink
   public final dk<Event_ea> Bg = var1 -> {
      bu var10000 = this.d(bu.class);
      if (bu.bO() != null) {
         var10000 = this.d(bu.class);
         if (bu.bO().bP() instanceof af) {
            var1.setSneak(this.Be > 0 && (aHu.aLB.ckP.RQ() || !this.Bb.xq()) || aHu.aLB.ckP.RQ() && !this.Bb.xq());
         }
      }

      this.Be--;
      if (this.Be > 0 && this.Bd <= 2) {
         var1.setSneakSlowDownMultiplier(this.AX.xq().doubleValue());
      }
   };

   @Override
   public void onDisable() {
      if (this.Bc) {
         this.Bc = false;
      }
   }
}
