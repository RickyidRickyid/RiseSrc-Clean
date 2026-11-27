package net.minecraft.client.network;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import java.net.InetAddress;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class r {
   static final Splitter bIU = Splitter.on('\u0000').limit(6);
   static final Logger bIV = LogManager.getLogger();
   private final List<net.minecraft.network.r> bIW = Collections.synchronizedList(Lists.newArrayList());

   public void a(net.minecraft.client.multiplayer.f var1, int var2) {
      net.minecraft.client.multiplayer.e var3 = net.minecraft.client.multiplayer.e.dd(var1.bHf);
      net.minecraft.network.r var4 = net.minecraft.network.r.a(InetAddress.getByName(var3.Io()), var3.getPort(), false, var2);
      this.bIW.add(var4);
      var1.bHh = "Pinging...";
      var1.bHi = -1L;
      var1.bHm = null;
      var4.b(new s(this, var4, var1));

      try {
         var4.B(new net.minecraft.network.handshake.client.a(47, var3.Io(), var3.getPort(), net.minecraft.network.a.dbX));
         var4.B(new net.minecraft.network.status.client.a());
      } catch (Throwable var6) {
         bIV.error(var6);
      }
   }

   void g(net.minecraft.client.multiplayer.f var1) {
      net.minecraft.client.multiplayer.e var2 = net.minecraft.client.multiplayer.e.dd(var1.bHf);
      ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)net.minecraft.network.r.dcT.xq())).handler(new t(this, var2, var1)))
            .channel(NioSocketChannel.class))
         .connect(var2.Io(), var2.getPort());
   }

   public void Jb() {
      synchronized (this.bIW) {
         Iterator var2 = this.bIW.iterator();

         while (var2.hasNext()) {
            net.minecraft.network.r var3 = (net.minecraft.network.r)var2.next();
            if (var3.afQ()) {
               var3.afM();
            } else {
               var2.remove();
               var3.afV();
            }
         }
      }
   }

   public void Jc() {
      synchronized (this.bIW) {
         Iterator var2 = this.bIW.iterator();

         while (var2.hasNext()) {
            net.minecraft.network.r var3 = (net.minecraft.network.r)var2.next();
            if (var3.afQ()) {
               var2.remove();
               var3.i(new net.minecraft.util.s("Cancelled"));
            }
         }
      }
   }
}
