package net.minecraft.network;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import javax.crypto.Cipher;

public class q {
   private final Cipher dcM;
   private byte[] dcN = new byte[0];
   private byte[] dcO = new byte[0];

   protected q(Cipher var1) {
      this.dcM = var1;
   }

   private byte[] c(ByteBuf var1) {
      int var2 = var1.readableBytes();
      if (this.dcN.length < var2) {
         this.dcN = new byte[var2];
      }

      var1.readBytes(this.dcN, 0, var2);
      return this.dcN;
   }

   protected ByteBuf b(ChannelHandlerContext var1, ByteBuf var2) {
      int var3 = var2.readableBytes();
      byte[] var4 = this.c(var2);
      ByteBuf var5 = var1.alloc().heapBuffer(this.dcM.getOutputSize(var3));
      var5.writerIndex(this.dcM.update(var4, 0, var3, var5.array(), var5.arrayOffset()));
      return var5;
   }

   protected void a(ByteBuf var1, ByteBuf var2) {
      int var3 = var1.readableBytes();
      byte[] var4 = this.c(var1);
      int var5 = this.dcM.getOutputSize(var3);
      if (this.dcO.length < var5) {
         this.dcO = new byte[var5];
      }

      var2.writeBytes(this.dcO, 0, this.dcM.update(var4, 0, var3, this.dcO));
   }
}
