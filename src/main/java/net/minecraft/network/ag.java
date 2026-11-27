package net.minecraft.network;

import io.netty.channel.Channel;
import io.netty.channel.ChannelInitializer;

class ag extends ChannelInitializer<Channel> {
   ag(ab var1) {
      this.ddE = var1;
   }

   protected void initChannel(Channel var1) {
      r var2 = new r(EnumConnectionState.dcg);
      var2.b(new net.minecraft.client.network.e(this.ddE.ddz, var2));
      this.ddE.ddC.add(var2);
      var1.pipeline().addLast("packet_handler", var2);
   }
}
