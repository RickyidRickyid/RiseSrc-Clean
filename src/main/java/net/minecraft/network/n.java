package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.util.zip.Deflater;

public class n extends MessageToByteEncoder<ByteBuf> {
   private final byte[] dcI = new byte[8192];
   private final Deflater dcJ;
   private int dcH;

   public n(int var1) {
      this.dcH = var1;
      this.dcJ = new Deflater();
   }

   protected void a(ChannelHandlerContext var1, ByteBuf var2, ByteBuf var3) {
      int var4 = var2.readableBytes();
      ak var5 = new ak(var3);
      if (var4 < this.dcH) {
         var5.gr(0);
         var5.writeBytes(var2);
      } else {
         byte[] var6 = new byte[var4];
         var2.readBytes(var6);
         var5.gr(var6.length);
         this.dcJ.setInput(var6, 0, var4);
         this.dcJ.finish();

         while (!this.dcJ.finished()) {
            int var7 = this.dcJ.deflate(this.dcI);
            var5.writeBytes(this.dcI, 0, var7);
         }

         this.dcJ.reset();
      }
   }

   public void gp(int var1) {
      this.dcH = var1;
   }
}
