package net.minecraft.util;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

public class by extends MessageToByteEncoder<ByteBuf> {
   protected void a(ChannelHandlerContext var1, ByteBuf var2, ByteBuf var3) {
      int var4 = var2.readableBytes();
      int var5 = net.minecraft.network.ak.gq(var4);
      if (var5 > 3) {
         throw new IllegalArgumentException("unable to fit " + var4 + " into 3");
      } else {
         net.minecraft.network.ak var6 = new net.minecraft.network.ak(var3);
         var6.ensureWritable(var5 + var4);
         var6.gr(var4);
         var6.writeBytes(var2, var2.readerIndex(), var4);
      }
   }
}
