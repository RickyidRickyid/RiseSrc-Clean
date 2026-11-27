package hackclient.rise;

public class NoFall_RoundMode extends aks<NoFallModule> {
   @EventLink
   public final dk<ej> alZ = var0 -> {
      double var1x = ait.roundToGround(var0.getPosY());
      float var3 = bd.cY;
      if (var3 > 3.0F && Math.abs(var1x - var0.getPosY()) < 0.005) {
         aHu.bki.setPosition(aHu.bki.gW, var1x, aHu.bki.gY);
         var0.setOnGround(true);
         var0.setPosY(var1x);
      }
   };

   public NoFall_RoundMode(String var1, NoFallModule var2) {
      super(var1, var2);
   }
}
