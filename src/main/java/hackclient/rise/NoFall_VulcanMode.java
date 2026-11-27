package hackclient.rise;

public class NoFall_VulcanMode extends aks<NoFallModule> {
   @EventLink
   public final dk<ej> alY = var0 -> {
      if (bd.cY > 3.0F) {
         var0.setOnGround(true);
         aHu.bki.aO = true;
         aHu.bki.ug = -0.09800000190735147;
         bd.cY = 0.0F;
      }
   };

   public NoFall_VulcanMode(String var1, NoFallModule var2) {
      super(var1, var2);
   }
}
