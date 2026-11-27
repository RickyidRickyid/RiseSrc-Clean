package de.florianmichael.vialoadingbase.netty.handler;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.api.type.types.VarIntType;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelDecoderException;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.util.PipelineUtil;
import hackclient.rise.ChatUtil;
import hackclient.rise.bi;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.util.List;

@Sharable
public class VLBViaDecodeHandler extends MessageToMessageDecoder<ByteBuf> {
   private final UserConnection user;
   public static int stateId;

   public VLBViaDecodeHandler(UserConnection var1) {
      this.user = var1;
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) {
      if (!this.user.checkIncomingPacket()) {
         throw CancelDecoderException.generate(null);
      } else if (!this.user.shouldTransformPacket()) {
         var3.add(var2.retain());
      } else {
         ByteBuf var4 = var1.alloc().buffer().writeBytes(var2);
         ByteBuf var5 = var4.copy();

         try {
            var5.markReaderIndex();
            int var6 = new VarIntType().readPrimitive(var5);
            this.user.transformIncoming(var4, CancelDecoderException::generate);
            var3.add(var4.retain());
            if (var6 == 20 || var6 == 22) {
               short var7 = var5.readUnsignedByte();
               stateId = new VarIntType().readPrimitive(var5);
            }
         } finally {
            var4.release();
         }
      }
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      if (!PipelineUtil.containsCause(var2, CancelCodecException.class)) {
         if (PipelineUtil.containsCause(var2, InformativeException.class)) {
            Throwable var3 = var2;

            while (var3.getCause() != null) {
               var3 = var3.getCause();
            }

            if (var3 instanceof NullPointerException) {
               String var4 = var3.getMessage();
               if (var4 != null
                  && (
                     var4.contains("dimensions")
                        || var4.contains("ConfigurationPacketStorage")
                        || var4.contains("EntityTracker")
                        || var4.contains("size()")
                        || var4.contains("setEnabledFeatures")
                        || var4.contains("setDimensions")
                  )) {
                  return;
               }
            }

            if (this.user.getProtocolInfo().getServerState() != State.HANDSHAKE || Via.getManager().debugHandler().enabled()) {
               var2.printStackTrace();
               ChatUtil.c("exception");
               if (bi.dx != null && bi.dx.contains("hypixel")) {
                  var1.close();
               }
            }
         }
      }
   }
}
