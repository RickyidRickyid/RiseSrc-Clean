package hackclient.rise;

public class WallClimb_VulcanMode extends aks<mp> {
   @EventLink
   public final dk<ej> VK = var0 -> {
      if (aHu.bki.cvm) {
         if (aHu.bki.aUE % 2 == 0) {
            var0.setOnGround(true);
            aHu.bki.ug = ait.jumpMotion();
         }

         double var1x = ait.direction();
         var0.setPosX(var0.getPosX() - (double)(-net.minecraft.util.bt.bx((float)var1x) * 0.1F));
         var0.setPosZ(var0.getPosZ() - (double)(net.minecraft.util.bt.bB((float)var1x) * 0.1F));
      }
   };

   public WallClimb_VulcanMode(String var1, mp var2) {
      super(var1, var2);
   }
}
