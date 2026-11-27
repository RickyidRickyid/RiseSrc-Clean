package net.minecraft.client.network;

import com.google.common.util.concurrent.FutureCallback;
import net.minecraft.network.play.client.ad;
import net.minecraft.network.play.client.ae;

class m implements FutureCallback<Object> {
   m(l var1) {
      this.bIC = var1;
   }

   public void onSuccess(Object var1) {
      this.bIC.bIB.bIA.bIj.B(new ad(this.bIC.bIB.bIy, ae.dfm));
   }

   public void onFailure(Throwable var1) {
      this.bIC.bIB.bIA.bIj.B(new ad(this.bIC.bIB.bIy, ae.dfo));
   }
}
