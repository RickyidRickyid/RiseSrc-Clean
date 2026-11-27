package net.minecraft.client.network;

import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;

class t extends ChannelInitializer<Channel> {
   t(r var1, net.minecraft.client.multiplayer.e var2, net.minecraft.client.multiplayer.f var3) {
      this.bJd = var2;
      this.bJe = var3;
   }

   protected void initChannel(Channel var1) {
      try {
         var1.config().setOption(ChannelOption.TCP_NODELAY, true);
      } catch (ChannelException var3) {
      }

      var1.pipeline().addLast(new ChannelHandler[]{new u(this)});
   }
}
