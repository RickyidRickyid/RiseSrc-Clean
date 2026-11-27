package net.minecraft.client.network;

import com.google.common.base.Charsets;
import com.google.common.collect.Iterables;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import net.minecraft.util.an;
import net.minecraft.util.bt;

class u extends SimpleChannelInboundHandler<ByteBuf> {
   u(t var1) {
      this.bJf = var1;
   }

   public void channelActive(ChannelHandlerContext var1) {
      super.channelActive(var1);
      ByteBuf var2 = Unpooled.buffer();

      try {
         var2.writeByte(254);
         var2.writeByte(1);
         var2.writeByte(250);
         char[] var3 = "MC|PingHost".toCharArray();
         var2.writeShort(var3.length);

         for (char var7 : var3) {
            var2.writeChar(var7);
         }

         var2.writeShort(7 + 2 * this.bJf.bJd.Io().length());
         var2.writeByte(127);
         var3 = this.bJf.bJd.Io().toCharArray();
         var2.writeShort(var3.length);

         for (char var15 : var3) {
            var2.writeChar(var15);
         }

         var2.writeInt(this.bJf.bJd.getPort());
         var1.channel().writeAndFlush(var2).addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
      } finally {
         var2.release();
      }
   }

   protected void a(ChannelHandlerContext var1, ByteBuf var2) {
      short var3 = var2.readUnsignedByte();
      if (var3 == 255) {
         String var4 = new String(var2.readBytes(var2.readShort() * 2).array(), Charsets.UTF_16BE);
         String[] var5 = (String[])Iterables.toArray(r.bIU.split(var4), String.class);
         if ("§1".equals(var5[0])) {
            int var6 = bt.w(var5[1], 0);
            String var7 = var5[2];
            String var8 = var5[3];
            int var9 = bt.w(var5[4], -1);
            int var10 = bt.w(var5[5], -1);
            this.bJf.bJe.bHj = -1;
            this.bJf.bJe.bHk = var7;
            this.bJf.bJe.bHh = var8;
            this.bJf.bJe.bHg = "" + an.dzi + var9 + an.dzj + "/" + an.dzi + var10;
         }
      }

      var1.close();
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      var1.close();
   }
}
