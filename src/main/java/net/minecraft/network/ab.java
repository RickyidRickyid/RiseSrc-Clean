package net.minecraft.network;

import com.google.common.collect.Lists;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollEventLoopGroup;
import io.netty.channel.epoll.EpollServerSocketChannel;
import io.netty.channel.local.LocalAddress;
import io.netty.channel.local.LocalEventLoopGroup;
import io.netty.channel.local.LocalServerChannel;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.network.play.server.bt;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.bo;
import net.minecraft.util.cl;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ab {
   private static final Logger ddv = LogManager.getLogger();
   public static final bo<NioEventLoopGroup> ddw = new ac();
   public static final bo<EpollEventLoopGroup> ddx = new ad();
   public static final bo<LocalEventLoopGroup> ddy = new ae();
   final MinecraftServer ddz;
   public volatile boolean ddA;
   private final List<ChannelFuture> ddB = Collections.synchronizedList(Lists.newArrayList());
   final List<r> ddC = Collections.synchronizedList(Lists.newArrayList());

   public ab(MinecraftServer var1) {
      this.ddz = var1;
      this.ddA = true;
   }

   public void a(InetAddress var1, int var2) {
      synchronized (this.ddB) {
         Class<EpollServerSocketChannel> var4;
         bo var5;
         if (Epoll.isAvailable() && this.ddz.amj()) {
            var4 = EpollServerSocketChannel.class;
            var5 = ddx;
            ddv.info("Using epoll channel type");
         } else {
            var4 = NioServerSocketChannel.class;
            var5 = ddw;
            ddv.info("Using default channel type");
         }

         this.ddB
            .add(
               ((ServerBootstrap)((ServerBootstrap)new ServerBootstrap().channel(var4))
                     .childHandler(new af(this))
                     .group((EventLoopGroup)var5.xq())
                     .localAddress(var1, var2))
                  .bind()
                  .syncUninterruptibly()
            );
      }
   }

   public SocketAddress agb() {
      ChannelFuture var1;
      synchronized (this.ddB) {
         var1 = ((ServerBootstrap)((ServerBootstrap)new ServerBootstrap().channel(LocalServerChannel.class))
               .childHandler(new ag(this))
               .group((EventLoopGroup)ddw.xq())
               .localAddress(LocalAddress.ANY))
            .bind()
            .syncUninterruptibly();
         this.ddB.add(var1);
      }

      return var1.channel().localAddress();
   }

   public void agc() {
      this.ddA = false;

      for (ChannelFuture var2 : this.ddB) {
         try {
            var2.channel().close().sync();
         } catch (InterruptedException var4) {
            ddv.error("Interrupted whilst closing channel");
         }
      }
   }

   public void agd() {
      synchronized (this.ddC) {
         Iterator var2 = this.ddC.iterator();

         while (var2.hasNext()) {
            r var3 = (r)var2.next();
            if (!var3.afR()) {
               if (!var3.afQ()) {
                  var2.remove();
                  var3.afV();
               } else {
                  try {
                     var3.afM();
                  } catch (Exception var8) {
                     if (var3.afO()) {
                        net.minecraft.crash.a var10 = net.minecraft.crash.a.a(var8, "Ticking memory connection");
                        net.minecraft.crash.i var6 = var10.eb("Ticking connection");
                        var6.a("Connection", new ah(this, var3));
                        throw new cl(var10);
                     }

                     ddv.warn("Failed to handle packet for " + var3.afN(), (Throwable)var8);
                     net.minecraft.util.s var5 = new net.minecraft.util.s("Internal server error");
                     var3.a(new bt(var5), new ai(this, var3, var5));
                     var3.afU();
                  }
               }
            }
         }
      }
   }

   public MinecraftServer age() {
      return this.ddz;
   }
}
