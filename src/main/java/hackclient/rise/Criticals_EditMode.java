package hackclient.rise;

public final class Criticals_EditMode extends aks<CriticalsModule> {
   private final NumberValue rG = new NumberValue("Delay", this, 500, 0, 1000, 50);
   private final double[] rH = new double[]{5.0E-4, 1.0E-4};
   private final rip.vantage.commons.util.time.a rI = new rip.vantage.commons.util.time.a();
   private boolean py;
   private int hV;
   @EventLink
   public final dk<ej> rJ = var1x -> {
      if (aHu.bki.aO && this.py) {
         this.hV++;
         switch (this.hV) {
            case 1:
               var1x.setPosY(var1x.getPosY() + this.rH[0]);
               break;
            case 2:
               var1x.setPosY(var1x.getPosY() + this.rH[1]);
               this.py = false;
         }

         var1x.setOnGround(false);
      } else {
         this.py = false;
         this.hV = 0;
      }
   };
   @EventLink
   public final dk<Event_er> rK = var1x -> {
      if (aHu.bki.aO && !aHu.bki.isOnLadder() && this.rI.T(this.rG.xq().longValue())) {
         aHu.bki.F(var1x.dd());
         this.rI.aX();
         this.py = true;
      }
   };

   public Criticals_EditMode(String var1, CriticalsModule var2) {
      super(var1, var2);
   }
}
