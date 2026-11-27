package hackclient.rise;

@gm(
   aliases = {"module.ghost.clickassist.name"},
   description = "module.ghost.clickassist.description",
   category = Category.GHOST
)
public class ClickAssistModule extends gj {
   public final NumberValue AP = new NumberValue("Extra Left Clicks", this, 1, 0, 3, 1);
   public final NumberValue AQ = new NumberValue("Extra Right Clicks", this, 1, 0, 3, 1);
   public int AR;
   public int AS;
   private boolean AT;
   private boolean AU;
   @EventLink
   public final dk<ej> AV = var1 -> {
      if (aHu.aLB.ckU.RQ()) {
         if (!this.AT) {
            this.AR = this.AP.xq().intValue();
         }

         this.AT = true;
      } else {
         this.AT = false;
      }

      if (aHu.aLB.ckS.RQ()) {
         if (!this.AU) {
            this.AS = this.AQ.xq().intValue();
         }

         this.AU = true;
      } else {
         this.AU = false;
      }

      if (this.AR > 0 && Math.random() > 0.2) {
         this.AR--;
         if (!aHu.bki.isUsingItem() && !bb.aW()) {
            aHu.Bz();
         }
      } else if (this.AS > 0 && Math.random() > 0.2) {
         this.AS--;
         if (!aHu.bki.isUsingItem() && !bb.aW()) {
            aHu.BA();
         }
      }
   };
}
