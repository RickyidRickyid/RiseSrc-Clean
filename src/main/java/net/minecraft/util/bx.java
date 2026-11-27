package net.minecraft.util;

import de.florianmichael.vialoadingbase.netty.handler.VLBViaEncodeHandler;
import hackclient.rise.aia;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.io.IOException;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.Packet;
import net.minecraft.network.a;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class bx extends MessageToByteEncoder<Packet> {
   private static final Logger dCz = LogManager.getLogger();
   private static final Marker dCA = MarkerManager.getMarker("PACKET_SENT", net.minecraft.network.r.dcR);
   private final EnumConnectionState dCB;

   public bx(EnumConnectionState var1) {
      this.dCB = var1;
   }

   protected void a(ChannelHandlerContext var1, Packet var2, ByteBuf var3) {
      a var5 = (a)var1.channel().attr(net.minecraft.network.r.dcS).get();
      if (var2 instanceof aia) {
         Integer var9 = ((aia)var2).vF();
         net.minecraft.network.ak var10 = new net.minecraft.network.ak(Unpooled.buffer());
         var10.gr(var9);
         var2.b(var10);
         var1.channel().pipeline().context(VLBViaEncodeHandler.class).writeAndFlush(var10);
      } else {
         Integer var4 = var5.a(this.dCB, var2);
         if (dCz.isDebugEnabled()) {
            dCz.debug(dCA, "OUT: [{}:{}] {}", var1.channel().attr(net.minecraft.network.r.dcS).get(), var4, var2.getClass().getName());
         }

         if (var4 == null) {
            throw new IOException("Can't serialize unregistered packet");
         } else {
            net.minecraft.network.ak var6 = new net.minecraft.network.ak(var3);
            var6.gr(var4);

            try {
               var2.b(var6);
            } catch (Throwable var8) {
               dCz.error(var8);
            }
         }
      }
   }
}
