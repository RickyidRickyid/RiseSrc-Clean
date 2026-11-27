package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.util.List;
import javax.crypto.Cipher;

public class o extends MessageToMessageDecoder<ByteBuf> {
   private final q dcK;

   public o(Cipher var1) {
      this.dcK = new q(var1);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) {
      var3.add(this.dcK.b(var1, var2));
   }
}
