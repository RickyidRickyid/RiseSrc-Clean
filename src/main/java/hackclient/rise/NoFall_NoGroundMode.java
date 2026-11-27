package hackclient.rise;

public class NoFall_NoGroundMode extends aks<NoFallModule> {
   @EventLink
   public final dk<ej> alW = var0 -> {
      var0.setOnGround(false);
      var0.setPosY(var0.getPosY() + Math.random() / 1.0E20F);
   };

   public NoFall_NoGroundMode(String var1, NoFallModule var2) {
      super(var1, var2);
   }
}
