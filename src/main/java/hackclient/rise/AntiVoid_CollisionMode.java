package hackclient.rise;

public class AntiVoid_CollisionMode extends aks<AntiVoidModule> {
   private final NumberValue akE = new NumberValue("Distance", this, 5, 0, 10, 1);
   @EventLink
   public final dk<ej> akF = var1x -> {
      if (bd.cY > (float)this.akE.xq().intValue() && !aiv.wb() && aHu.bki.gX + aHu.bki.ug < Math.floor(aHu.bki.gX)) {
         aHu.bki.ug = Math.floor(aHu.bki.gX) - aHu.bki.gX;
         if (aHu.bki.ug == 0.0) {
            aHu.bki.aO = true;
            var1x.setOnGround(true);
         }
      }
   };

   public AntiVoid_CollisionMode(String var1, AntiVoidModule var2) {
      super(var1, var2);
   }
}
