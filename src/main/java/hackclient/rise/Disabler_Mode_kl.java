package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.network.play.client.s;

public class Disabler_Mode_kl extends aks<DisablerModule> {
   private boolean yT;
   @EventLink
   public final dk<Event_fj> yU = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.server.h) {
         this.yT = true;
      } else if (var2x instanceof net.minecraft.network.play.client.c) {
         this.yT = false;
      } else if (var2x instanceof net.minecraft.network.play.client.e && aHu.bki.aUE <= 10) {
         this.yT = true;
      } else if (var2x instanceof s && this.yT && aHu.bki.aUE < 350) {
         ((s)var1x.ds()).setUid((short)(aHu.bki.aUE % 2 == 0 ? -32768 : 32767));
      }
   };

   public Disabler_Mode_kl(String var1, DisablerModule var2) {
      super(var1, var2);
   }
}
