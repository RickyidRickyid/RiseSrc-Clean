package hackclient.rise;

@gm(
   aliases = {"module.player.autotool.name"},
   description = "module.player.autotool.description",
   category = Category.PLAYER
)
public class AutoToolModule extends gj {
   private int adT;
   private net.minecraft.util.b jJ;
   @EventLink(
      cH = 4
   )
   public final dk<Event_ev> adU = var1 -> {
      if (!this.e(ScaffoldModule.class).isEnabled()) {
         if (var1.dk() == aHu.bki) {
            if (!(aHu.bki.aa(var1.dh()) > 49.0)) {
               if (this.jQ()) {
                  if (var1.dh().equals(aHu.bkA.dh())) {
                     this.adT = 15;
                     this.jJ = var1.dh();
                     this.jR();
                  }
               }
            }
         }
      }
   };
   @EventLink
   public final dk<Event_eu> adV = var1 -> {
      this.adT = 0;
      this.jJ = null;
   };
   @EventLink
   public final dk<Event_ek> adW = var1 -> this.jR();

   private boolean jQ() {
      return aHu.bjS != null && (aHu.bjS.bGY || aHu.aLB.ckU.RQ()) && aHu.bkA != null && aHu.bkA.dCK == net.minecraft.util.cf.dCO;
   }

   public void jR() {
      if (!this.e(ScaffoldModule.class).isEnabled()) {
         if (!this.jQ()) {
            this.adT = 0;
         } else if (aHu.bkA != null && this.adT > 0 && this.jJ != null) {
            if (aHu.bkA.dCK == net.minecraft.util.cf.dCO && this.jJ.equals(aHu.bkA.dh())) {
               this.adT--;
               int var1 = aiy.v(this.jJ);
               if (var1 != -1) {
                  bu var10000 = this.d(bu.class);
                  bu.setSlot(var1);
               }
            } else {
               this.adT = 0;
            }
         }
      }
   }
}
