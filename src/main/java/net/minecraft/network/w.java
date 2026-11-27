package net.minecraft.network;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.GenericFutureListener;

class w implements Runnable {
   w(r var1, a var2, a var3, Packet var4, GenericFutureListener[] var5) {
      this.ddo = var1;
      this.ddk = var2;
      this.ddl = var3;
      this.ddm = var4;
      this.ddn = var5;
   }

   @Override
   public void run() {
      if (this.ddk != this.ddl) {
         this.ddo.a(this.ddk);
      }

      ChannelFuture var1 = this.ddo.dcZ.writeAndFlush(this.ddm);
      if (this.ddn != null) {
         var1.addListeners(this.ddn);
      }

      var1.addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
   }
}
