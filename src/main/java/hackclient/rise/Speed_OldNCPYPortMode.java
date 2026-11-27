package hackclient.rise;

public class Speed_OldNCPYPortMode extends aks<SpeedModule> {
   public final BooleanValue Te = new BooleanValue("Smooth Camera", this, false);
   private boolean NU;
   private double NV;
   private boolean HL;
   private double Tf;
   private int FZ;
   private double Tg;
   private final double Th = 0.2873;
   @EventLink
   public final dk<ej> Ti = var1x -> {
      double var2x = aHu.bki.gW - aHu.bki.cvC;
      double var4 = aHu.bki.gY - aHu.bki.cvE;
      this.Tg = Math.sqrt(var2x * var2x + var4 * var4);
      if (this.FZ == 3) {
         var1x.setPosY(var1x.getPosY() + 0.4);
      }
   };
   @EventLink
   public final dk<Event_ea> Tj = var0 -> var0.setJump(false);
   @EventLink
   public final dk<Event_ep> Tk = var1x -> {
      if (!ait.isMoving()) {
      }

      switch (this.FZ) {
         case 2:
            this.NV *= 2.14;
            this.FZ = 3;
            break;
         case 3:
            this.FZ = 2;
            double var2x = 0.66 * (this.Tg - 0.2873);
            this.NV = this.Tg - var2x;
            break;
         default:
            if (aHu.bkd.a(aHu.bki, aHu.bki.Ve().ag(0.0, aHu.bki.ug, 0.0)).size() > 0 || aHu.bki.cvr) {
               this.FZ = 1;
            }

            this.NV = this.Tg - this.Tg / 159.0;
      }

      if (aHu.bki.cvm) {
         this.NV = 0.2873;
      }

      if (aHu.bki.tT == 1 && aHu.bki.abP > 2) {
         this.NV = 0.3873;
      }

      if (!aHu.bki.aO) {
         this.FZ++;
      }

      var1x.setSpeed(this.NV);
      ait.preventDiagonalSpeed();
   };
   @EventLink
   public final dk<Event_ea> Tl = var0 -> var0.setJump(false);
   @EventLink
   public final dk<Event_ee> Tm = var0 -> var0.setJumpMotion(0.4F);

   public Speed_OldNCPYPortMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      this.NV = 0.0;
   }

   @Override
   public void onEnable() {
      this.FZ = 2;
      this.NV = 0.2873;
      this.Tg = 0.0;
   }
}
