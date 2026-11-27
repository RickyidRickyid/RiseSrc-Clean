package net.minecraft.network;

import com.viaversion.viaversion.connection.UserConnectionImpl;
import com.viaversion.viaversion.protocol.ProtocolPipelineImpl;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import de.florianmichael.viamcp.MCPVLBPipeline;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.timeout.ReadTimeoutHandler;
import net.minecraft.util.bv;
import net.minecraft.util.bw;
import net.minecraft.util.bx;
import net.minecraft.util.by;

class x extends ChannelInitializer<Channel> {
   x(int var1, r var2) {
      this.ddp = var1;
      this.ddq = var2;
   }

   protected void initChannel(Channel var1) {
      try {
         var1.config().setOption(ChannelOption.TCP_NODELAY, true);
         if (this.ddp != -1) {
            var1.config().setOption(ChannelOption.CONNECT_TIMEOUT_MILLIS, this.ddp);
         }
      } catch (ChannelException var3) {
      }

      if (ViaLoadingBase.getInstance().getTargetVersion().getVersion() != 47) {
         var1.pipeline()
            .addLast("timeout", new ReadTimeoutHandler(30))
            .addLast("splitter", new bw())
            .addLast("decoder", new bv(EnumConnectionState.dch))
            .addLast("prepender", new by())
            .addLast("encoder", new bx(EnumConnectionState.dcg))
            .addLast("packet_handler", this.ddq);
      } else {
         var1.pipeline()
            .addLast("timeout", new ReadTimeoutHandler(30))
            .addLast("splitter", new bw())
            .addLast("decoder", new bv(EnumConnectionState.dch))
            .addLast("prepender", new by())
            .addLast("encoder", new bx(EnumConnectionState.dcg))
            .addLast("packet_handler", this.ddq);
      }

      if (var1 instanceof SocketChannel && ViaLoadingBase.getInstance().getTargetVersion().getVersion() != 47) {
         r.user = new UserConnectionImpl(var1, true);
         new ProtocolPipelineImpl(r.user);
         var1.pipeline().addLast(new ChannelHandler[]{new MCPVLBPipeline(r.user)});
      }
   }
}
