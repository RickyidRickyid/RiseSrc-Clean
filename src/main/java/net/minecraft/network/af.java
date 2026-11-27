package net.minecraft.network;

import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.handler.timeout.ReadTimeoutHandler;
import net.minecraft.server.network.NetHandlerHandshakeTCP;
import net.minecraft.util.bv;
import net.minecraft.util.bw;
import net.minecraft.util.bx;
import net.minecraft.util.by;

class af extends ChannelInitializer<Channel> {
   af(ab var1) {
      this.ddD = var1;
   }

   protected void initChannel(Channel var1) {
      try {
         var1.config().setOption(ChannelOption.TCP_NODELAY, true);
      } catch (ChannelException var3) {
      }

      var1.pipeline()
         .addLast("timeout", new ReadTimeoutHandler(30))
         .addLast("legacy_query", new an(this.ddD))
         .addLast("splitter", new bw())
         .addLast("decoder", new bv(EnumConnectionState.dcg))
         .addLast("prepender", new by())
         .addLast("encoder", new bx(EnumConnectionState.dch));
      r var2 = new r(EnumConnectionState.dcg);
      this.ddD.ddC.add(var2);
      var1.pipeline().addLast("packet_handler", var2);
      var2.b(new NetHandlerHandshakeTCP(this.ddD.ddz, var2));
   }
}
