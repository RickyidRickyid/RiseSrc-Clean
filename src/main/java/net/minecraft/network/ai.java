package net.minecraft.network;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;

class ai implements GenericFutureListener<Future<? super Void>> {
   ai(ab var1, r var2, net.minecraft.util.s var3) {
      this.ddG = var2;
      this.ddH = var3;
   }

   public void operationComplete(Future<? super Void> var1) {
      this.ddG.i(this.ddH);
   }
}
