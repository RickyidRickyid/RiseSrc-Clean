package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.network.play.client.s;

public class Disabler_Mode_jv extends aks<DisablerModule> {
   @EventLink
   public final dk<ej> xM = var1x -> {
      if (this.xk().wK.xq()) {
         var1x.setSprinting(false);
      }
   };
   @EventLink
   public final dk<Event_fj> xN = var1x -> {
      if (this.xk().wK.xq()) {
         Packet var2x = var1x.ds();
         if (var2x instanceof net.minecraft.network.play.client.e) {
            if (aHu.bki.aUE % 3 == 0) {
               var1x.cF();
            }

            net.minecraft.network.play.client.e var3 = (net.minecraft.network.play.client.e)var1x.ds();
            double var4 = aHu.bki.gW;
            double var6 = aHu.bki.gX;
            double var8 = aHu.bki.gY;
            if (var3.isMoving()) {
               var4 = var3.agE();
               var6 = var3.agF();
               var8 = var3.agG();
            }

            if (aHu.bki.aUE % 20 == 0) {
               ahu.n(new net.minecraft.network.play.client.f(var4, var6, var8, var3.isOnGround()));
            }

            var1x.e(new net.minecraft.network.play.client.h(var4, var6, var8, aHu.bki.pn, aHu.bki.po, var3.isOnGround()));
         }

         if (var2x instanceof s || var2x instanceof net.minecraft.network.play.client.a) {
            var1x.cF();
         }
      }
   };

   public Disabler_Mode_jv(String var1, DisablerModule var2) {
      super(var1, var2);
   }
}
