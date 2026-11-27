package net.minecraft.network;

import hackclient.rise.Event_fj;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.GenericFutureListener;

class v implements Runnable {
   v(r var1, a var2, a var3, Event_fj var4, GenericFutureListener[] var5) {
      this.ddj = var1;
      this.ddf = var2;
      this.ddg = var3;
      this.ddh = var4;
      this.ddi = var5;
   }

   @Override
   public void run() {
      if (this.ddf != this.ddg) {
         this.ddj.a(this.ddf);
      }

      ChannelFuture var1 = this.ddj.dcZ.writeAndFlush(this.ddh.ds());
      if (this.ddi != null) {
         var1.addListeners(this.ddi);
      }

      var1.addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
   }
}
