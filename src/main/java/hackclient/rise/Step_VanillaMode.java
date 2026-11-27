package hackclient.rise;

public class Step_VanillaMode extends aks<StepModule> {
   private final NumberValue UN = new NumberValue("Height", this, 1, 1, 10, 0.1);
   private final BooleanValue UO = new BooleanValue("Reverse", this, false);
   private final NumberValue UP = new NumberValue("Timer", this, 0.5, 0.1, 1, 0.1);
   @EventLink
   public final dk<ej> UQ = var1x -> {
      aHu.bki.cvJ = this.UN.xq().floatValue();
      if (this.UO.xq() && aiv.af((double)(this.UN.xq().floatValue() + aHu.bki.getEyeHeight())) && !aiv.wd()) {
         if (aHu.bki.gX < aHu.bki.aI && !aHu.bki.aO && aHu.bki.tT <= 1) {
            aHu.bki.ug = -this.UN.xq().doubleValue();
         }

         if (aHu.bki.tT == 1 && aHu.bki.gX < aHu.bki.cvf) {
            aHu.bka.dDF = this.UP.xq().floatValue();
         }
      }
   };
   @EventLink
   public final dk<Event_fd> UR = var1x -> {
      if (var1x.db() > 0.6) {
         aHu.bka.dDF = this.UP.xq().floatValue();
      }
   };

   public Step_VanillaMode(String var1, StepModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      aHu.bki.cvJ = 0.6F;
   }
}
