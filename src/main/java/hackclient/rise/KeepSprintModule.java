package hackclient.rise;

@gm(
   aliases = {"module.ghost.keepsprint.name"},
   description = "module.ghost.keepsprint.description",
   category = Category.GHOST
)
public class KeepSprintModule extends gj {
   private final NumberValue BG = new NumberValue("Hit Slow Down During Velocity", this, 0.6, 0, 1, 0.05);
   private final NumberValue BH = new NumberValue("Hit Slow Down Normal", this, 0.6, 0, 1, 0.05);
   private final NumberValue BI = new NumberValue("Buffer Decrease", this, 1, 0.1, 10, 0.1, () -> !this.BM.xq());
   private final NumberValue BJ = new NumberValue("Max Buffer", this, 5, 1, 10, 1, () -> !this.BM.xq());
   private final BooleanValue BK = new BooleanValue("Velocity Hit Sprint", this, false);
   private final BooleanValue BL = new BooleanValue("Normal Hit Sprint", this, false);
   private final BooleanValue BM = new BooleanValue("Buffer Abuse", this, false);
   private final BooleanValue BN = new BooleanValue("Only In Air", this, false);
   private boolean BO;
   private double BP;
   @EventLink
   public final dk<Event_ed> BQ = var1 -> {
      if (!aHu.bki.aO || !this.BN.xq()) {
         if (this.BM.xq()) {
            if (this.BP < (double)this.BJ.xq().intValue() && !this.BO) {
               this.BP++;
            } else {
               if (this.BP > 0.0) {
                  this.BP = Math.max(0.0, this.BP - this.BI.xq().doubleValue());
                  this.BO = true;
                  return;
               }

               this.BO = false;
            }
         } else {
            this.BP = 0.0;
         }

         if (aHu.bki.cxN > 0) {
            var1.setSlowDown(this.BG.xq().doubleValue());
            var1.setSprint(this.BK.xq());
         } else {
            var1.setSlowDown(this.BH.xq().doubleValue());
            var1.setSprint(this.BL.xq());
         }
      }
   };
}
