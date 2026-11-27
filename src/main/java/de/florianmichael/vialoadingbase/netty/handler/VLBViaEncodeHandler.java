package de.florianmichael.vialoadingbase.netty.handler;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.type.types.VarIntType;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelEncoderException;
import com.viaversion.viaversion.util.PipelineUtil;
import hackclient.rise.Event_fk;
import hackclient.rise.a;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.util.List;

@Sharable
public class VLBViaEncodeHandler extends MessageToMessageEncoder<ByteBuf> {
   private final UserConnection user;
   private int lastTick = -1;
   private boolean actionPerformedThisTick = false;

   public VLBViaEncodeHandler(UserConnection var1) {
      this.user = var1;
   }

   protected void encode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) {
      if (!this.user.checkOutgoingPacket()) {
         throw CancelEncoderException.generate(null);
      } else if (!this.user.shouldTransformPacket()) {
         var3.add(var2.retain());
      } else {
         int var4 = new VarIntType().readPrimitive(var2);
         var2 = var2.readerIndex(0);
         Event_fk var5 = new Event_fk(var2, var4);
         a.a.e().d(var5);
         if (!var5.isCancelled()) {
            ByteBuf var6 = var1.alloc().buffer().writeBytes(var2);

            try {
               if (var4 == 10) {
               }

               this.user.transformOutgoing(var6, CancelEncoderException::generate);
               var3.add(var6.retain());
            } finally {
               var6.release();
            }
         }
      }
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      try {
      if (!PipelineUtil.containsCause(var2, CancelCodecException.class)) {
         super.exceptionCaught(var1, var2);
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
