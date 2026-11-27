package hackclient.rise;

public final class Criticals_WatchdogMode extends aks<CriticalsModule> {
   private final NumberValue rV = new NumberValue("Delay", this, 500, 0, 1000, 50);
   private final double[] rW = new double[]{1.0E-6, ait.predictedMotion(0.03125, 1)};
   private final rip.vantage.commons.util.time.a rX = new rip.vantage.commons.util.time.a();
   public static boolean gD;
   public static boolean py;
   private int hV;
   private int rY;
   private int rZ;
   @EventLink
   public final dk<Event_ep> sa = var0 -> {
   };
   @EventLink
   public final dk<ej> sb = var1x -> {
      if (aHu.bki.aO && py) {
         aHu.bki.cvk = true;
         aHu.bki.cvJ = 0.1F;
         this.hV++;
         this.rY = 0;
         if (this.hV > 2) {
            this.rY++;
         }

         switch (this.hV) {
            case 1:
               var1x.setPosY(var1x.getPosY() + 0.001);
               break;
            case 2:
               py = false;
         }

         var1x.setOnGround(false);
         if (this.hV > 4) {
            aHu.bki.cvJ = 0.6F;
         }

         if (aHu.bki.aO && this.hV < 6) {
            aHu.bki.cvk = true;
         }

         if (this.hV > 6) {
            aHu.bki.cvk = false;
         }
      } else {
         this.rY++;
         if (aHu.bki.cwr > 4 || this.rY > 4) {
            aHu.bki.cvJ = 0.6F;
         }

         if (this.rY < 5 && aHu.bki.aO && this.hV < 6) {
            aHu.bki.cvk = true;
         } else {
            aHu.bki.cvk = false;
         }

         py = false;
         this.hV = 0;
      }
   };
   @EventLink
   public final dk<Event_er> sc = var1x -> {
      if (aHu.bki.aO && !aHu.bki.isOnLadder() && this.rX.T(this.rV.xq().longValue())) {
         aHu.bki.F(var1x.dd());
         this.rX.aX();
         py = true;
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ee> sd = var1x -> {
      if (this.hV <= 4 && this.rY <= 4 && aHu.bki.cuV > 2) {
         var1x.cF();
      }
   };

   public Criticals_WatchdogMode(String var1, CriticalsModule var2) {
      super(var1, var2);
   }
}
