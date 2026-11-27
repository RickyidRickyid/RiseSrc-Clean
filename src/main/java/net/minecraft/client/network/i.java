package net.minecraft.client.network;

import com.google.common.util.concurrent.FutureCallback;
import net.minecraft.network.play.client.ad;
import net.minecraft.network.play.client.ae;

class i implements FutureCallback<Object> {
   i(h var1, String var2) {
      this.bIv = var1;
      this.bIu = var2;
   }

   public void onSuccess(Object var1) {
      this.bIv.bIj.B(new ad(this.bIu, ae.dfm));
   }

   public void onFailure(Throwable var1) {
      this.bIv.bIj.B(new ad(this.bIu, ae.dfo));
   }
}
