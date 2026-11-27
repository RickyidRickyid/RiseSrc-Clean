package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.network.play.client.s;

public class Disabler_Mode_kk extends aks<DisablerModule> {
   @EventLink
   public final dk<Event_fj> yS = var0 -> {
      Packet var2x = var0.ds();
      if (var2x instanceof s) {
         var0.cF();
      }
   };

   public Disabler_Mode_kk(String var1, DisablerModule var2) {
      super(var1, var2);
   }
}
