package net.minecraft.client.network;

import com.google.common.util.concurrent.FutureCallback;
import net.minecraft.network.play.client.ad;
import net.minecraft.network.play.client.ae;

class j implements FutureCallback<Object> {
   j(h var1, String var2) {
      this.bIx = var1;
      this.bIw = var2;
   }

   public void onSuccess(Object var1) {
      this.bIx.bIj.B(new ad(this.bIw, ae.dfm));
   }

   public void onFailure(Throwable var1) {
      this.bIx.bIj.B(new ad(this.bIw, ae.dfo));
   }
}
