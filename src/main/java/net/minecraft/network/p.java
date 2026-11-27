package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import javax.crypto.Cipher;

public class p extends MessageToByteEncoder<ByteBuf> {
   private final q dcL;

   public p(Cipher var1) {
      this.dcL = new q(var1);
   }

   protected void a(ChannelHandlerContext var1, ByteBuf var2, ByteBuf var3) {
      this.dcL.a(var2, var3);
   }
}
