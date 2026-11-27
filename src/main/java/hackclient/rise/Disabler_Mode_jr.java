package hackclient.rise;

import net.minecraft.network.play.client.w;

public class Disabler_Mode_jr extends aks<DisablerModule> {
   @EventLink
   public final dk<Event_ep> xs = var1x -> {
      if (this.xk().wK.xq()) {
         if (aHu.bki.aUE % 5 == 0) {
            net.minecraft.entity.player.i var2x = new net.minecraft.entity.player.i();
            var2x.cNa = true;
            ahu.m(new w(var2x));
         }
      }
   };

   public Disabler_Mode_jr(String var1, DisablerModule var2) {
      super(var1, var2);
   }
}
