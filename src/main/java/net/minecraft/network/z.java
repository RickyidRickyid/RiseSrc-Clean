package net.minecraft.network;

import io.netty.channel.Channel;
import io.netty.channel.ChannelInitializer;

class z extends ChannelInitializer<Channel> {
   z(r var1) {
      this.dds = var1;
   }

   protected void initChannel(Channel var1) {
      var1.pipeline().addLast("packet_handler", this.dds);
   }
}
