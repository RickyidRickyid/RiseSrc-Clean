package hackclient.rise;

public class NoFall_FlagMode extends aks<NoFallModule> {
   @EventLink
   public final dk<ej> alB = var0 -> {
      float var1x = bd.cY;
      if (var1x > 3.0F) {
         var1x = -999.0F;
         var0.setPosY(var0.getPosY() + Math.random());
      }

      bd.cY = var1x;
   };
   @EventLink
   public final dk<Event_fe> alC = var0 -> {
      bd.cY = 0.0F;
      var0.a(new net.minecraft.network.play.client.h(var0.getPosX(), var0.getPosY(), var0.getPosZ(), var0.getYaw(), var0.getPitch(), true));
   };

   public NoFall_FlagMode(String var1, NoFallModule var2) {
      super(var1, var2);
   }
}
