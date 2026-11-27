package net.minecraft.client.network;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import javax.crypto.SecretKey;

class g implements GenericFutureListener<Future<? super Void>> {
   g(f var1, SecretKey var2) {
      this.bIh = var1;
      this.bIg = var2;
   }

   public void operationComplete(Future<? super Void> var1) {
      this.bIh.bIe.a(this.bIg);
   }
}
