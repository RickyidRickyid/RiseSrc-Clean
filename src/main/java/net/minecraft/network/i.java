package net.minecraft.network;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;

class i implements GenericFutureListener<Future<? super Void>> {
   i(h var1, net.minecraft.util.s var2) {
      this.dcA = var1;
      this.dcz = var2;
   }

   public void operationComplete(Future<? super Void> var1) {
      this.dcA.dck.i(this.dcz);
   }
}
