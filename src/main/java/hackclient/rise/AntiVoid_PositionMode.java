package hackclient.rise;

public class AntiVoid_PositionMode extends aks<AntiVoidModule> {
   private final NumberValue akI = new NumberValue("Distance", this, 5, 0, 10, 1);
   @EventLink
   public final dk<ej> akJ = var1x -> {
      if (aHu.bki.cvA > this.akI.xq().floatValue() && !aiv.wb()) {
         var1x.setPosY(var1x.getPosY() + (double)aHu.bki.cvA);
      }
   };

   public AntiVoid_PositionMode(String var1, AntiVoidModule var2) {
      super(var1, var2);
   }
}
