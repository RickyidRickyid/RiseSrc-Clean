package hackclient.rise;

public class Disabler_Mode_jt extends aks<DisablerModule> {
   @EventLink
   public final dk<Event_fj> xG = var0 -> {
      if (var0.ds() instanceof net.minecraft.network.play.client.h) {
         net.minecraft.network.play.client.h var1x = (net.minecraft.network.play.client.h)var0.ds();
         var0.e(new net.minecraft.network.play.client.f(var1x.getX(), var1x.getY(), var1x.getZ(), var1x.isOnGround()));
      }
   };

   public Disabler_Mode_jt(String var1, DisablerModule var2) {
      super(var1, var2);
   }
}
