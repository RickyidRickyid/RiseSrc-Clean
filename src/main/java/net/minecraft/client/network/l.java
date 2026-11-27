package net.minecraft.client.network;

import com.google.common.util.concurrent.Futures;
import net.minecraft.client.gui.cv;
import net.minecraft.network.play.client.ad;
import net.minecraft.network.play.client.ae;

class l implements cv {
   l(k var1) {
      this.bIB = var1;
   }

   @Override
   public void confirmClicked(boolean var1, int var2) {
      this.bIB.bIA.bIm = net.minecraft.client.d.BL();
      if (var1) {
         if (this.bIB.bIA.bIm.BQ() != null) {
            this.bIB.bIA.bIm.BQ().a(net.minecraft.client.multiplayer.g.bHq);
         }

         this.bIB.bIA.bIj.B(new ad(this.bIB.bIy, ae.dfp));
         Futures.addCallback(this.bIB.bIA.bIm.Ce().L(this.bIB.bIz, this.bIB.bIy), new m(this));
      } else {
         if (this.bIB.bIA.bIm.BQ() != null) {
            this.bIB.bIA.bIm.BQ().a(net.minecraft.client.multiplayer.g.bHr);
         }

         this.bIB.bIA.bIj.B(new ad(this.bIB.bIy, ae.dfn));
      }

      net.minecraft.client.multiplayer.h.f(this.bIB.bIA.bIm.BQ());
      this.bIB.bIA.bIm.a(null);
   }
}
