package hackclient.rise;

public class NoFall_PacketMode extends aks<NoFallModule> {
   @EventLink
   public final dk<ej> alX = var0 -> {
      float var1x = bd.cY;
      if ((double)bd.cY > 3.1 + aHu.bki.ug) {
         ahu.m(new net.minecraft.network.play.client.e(true));
         var1x = 0.0F;
      }

      bd.cY = var1x;
   };

   public NoFall_PacketMode(String var1, NoFallModule var2) {
      super(var1, var2);
   }
}
