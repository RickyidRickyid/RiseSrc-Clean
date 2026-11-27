package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderException;
import java.util.List;
import java.util.zip.Inflater;

public class m extends ByteToMessageDecoder {
   private final Inflater dcG;
   private int dcH;

   public m(int var1) {
      this.dcH = var1;
      this.dcG = new Inflater();
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) {
      if (var2.readableBytes() != 0) {
         ak var4 = new ak(var2);
         int var5 = var4.agi();
         if (var5 == 0) {
            var3.add(var4.readBytes(var4.readableBytes()));
         } else {
            if (var5 < this.dcH) {
               throw new DecoderException("Badly compressed packet - size of " + var5 + " is below server threshold of " + this.dcH);
            }

            if (var5 > 2097152) {
               throw new DecoderException("Badly compressed packet - size of " + var5 + " is larger than protocol maximum of 2097152");
            }

            byte[] var6 = new byte[var4.readableBytes()];
            var4.readBytes(var6);
            this.dcG.setInput(var6);
            byte[] var7 = new byte[var5];
            this.dcG.inflate(var7);
            var3.add(Unpooled.wrappedBuffer(var7));
            this.dcG.reset();
         }
      }
   }

   public void gp(int var1) {
      this.dcH = var1;
   }
}
