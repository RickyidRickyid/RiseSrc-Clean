package hackclient.rise;

public class LongJump_NCPMode extends aks<LongJumpModule> {
   private final NumberValue NP = new NumberValue("Bunny Friction", this, 159, 59, 259, 1);
   private final NumberValue NQ = new NumberValue("Ground Speed", this, 0.4, 0.1, 3, 0.1);
   private final NumberValue NR = new NumberValue("Jump Speed", this, 1.4, 0, 3, 0.1);
   private final NumberValue NS = new NumberValue("Glide", this, 0, 0, 3, 0.5);
   private final NumberValue NT = new NumberValue("Timer", this, 1, 0.1, 10, 0.1);
   private boolean NU;
   private double NV;
   @EventLink
   public final dk<Event_ep> NW = var1x -> {
      double var2x = ait.getAllowedHorizontalDistance();
      if (ait.isMoving()) {
         switch (aHu.bki.tT) {
            case 0:
               aHu.bki.ug = ait.jumpMotion() + 0.017;
               this.NV = this.NQ.xq().doubleValue();
               break;
            case 1:
               this.NV = this.NR.xq().doubleValue();
               break;
            default:
               this.NV = this.NV - this.NV / 159.9F;
         }

         aHu.bka.dDF = this.NT.xq().floatValue();
         this.NU = false;
      } else if (!this.NU) {
         this.NV = ait.getAllowedHorizontalDistance();
         aHu.bka.dDF = 1.0F;
         this.NU = true;
      }

      if (aHu.bki.cvA > 0.0F) {
         aHu.bki.ug = aHu.bki.ug + (double)(this.NS.xq().floatValue() / 100.0F);
      }

      if (aHu.bki.cvm) {
         this.NV = ait.getAllowedHorizontalDistance();
      }

      var1x.setSpeed(Math.max(this.NV, var2x), Math.random() / 2000.0);
   };
   @EventLink
   public final dk<Event_fe> NX = var1x -> this.NV = 0.0;

   public LongJump_NCPMode(String var1, LongJumpModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      ait.stop();
      this.NV = 0.0;
   }
}
