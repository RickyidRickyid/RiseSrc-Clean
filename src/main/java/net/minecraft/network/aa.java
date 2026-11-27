package net.minecraft.network;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;

class aa {
   final Packet ddt;
   final GenericFutureListener<? extends Future<? super Void>>[] ddu;

   public aa(Packet var1, GenericFutureListener<? extends Future<? super Void>>... var2) {
      this.ddt = var1;
      this.ddu = var2;
   }
}
