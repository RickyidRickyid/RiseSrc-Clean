package net.minecraft.server.network;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;

class NetHandlerLoginServer$1 implements ChannelFutureListener {
   NetHandlerLoginServer$1(NetHandlerLoginServer var1) {
      this.dqN = var1;
   }

   public void a(ChannelFuture var1) {
      this.dqN.dqG.gp(this.dqN.dqF.amI());
   }
}
