package de.florianmichael.vialoadingbase.netty;

import com.viaversion.viaversion.api.connection.UserConnection;
import de.florianmichael.vialoadingbase.netty.event.CompressionReorderEvent;
import de.florianmichael.vialoadingbase.netty.handler.VLBViaDecodeHandler;
import de.florianmichael.vialoadingbase.netty.handler.VLBViaEncodeHandler;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;

public abstract class VLBPipeline extends ChannelInboundHandlerAdapter {
   public static final String VIA_DECODER_HANDLER_NAME = "via-decoder";
   public static final String VIA_ENCODER_HANDLER_NAME = "via-encoder";
   private final UserConnection user;

   public VLBPipeline(UserConnection var1) {
      this.user = var1;
   }

   public void handlerAdded(ChannelHandlerContext var1) {
      try {
      super.handlerAdded(var1);
      var1.pipeline().addBefore(this.getDecoderHandlerName(), "via-decoder", this.createVLBViaDecodeHandler());
      var1.pipeline().addBefore(this.getEncoderHandlerName(), "via-encoder", this.createVLBViaEncodeHandler());
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public void userEventTriggered(ChannelHandlerContext var1, Object var2) {
      try {
      super.userEventTriggered(var1, var2);
      if (var2 instanceof CompressionReorderEvent) {
         int var3 = var1.pipeline().names().indexOf(this.getDecompressionHandlerName());
         if (var3 == -1) {
            return;
         }

         if (var3 > var1.pipeline().names().indexOf("via-decoder")) {
            ChannelHandler var4 = var1.pipeline().get("via-decoder");
            ChannelHandler var5 = var1.pipeline().get("via-encoder");
            var1.pipeline().remove(var4);
            var1.pipeline().remove(var5);
            var1.pipeline().addAfter(this.getDecompressionHandlerName(), "via-decoder", var4);
            var1.pipeline().addAfter(this.getCompressionHandlerName(), "via-encoder", var5);
         }
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public VLBViaDecodeHandler createVLBViaDecodeHandler() {
      return new VLBViaDecodeHandler(this.user);
   }

   public VLBViaEncodeHandler createVLBViaEncodeHandler() {
      return new VLBViaEncodeHandler(this.user);
   }

   public abstract String getDecoderHandlerName();

   public abstract String getEncoderHandlerName();

   public abstract String getDecompressionHandlerName();

   public abstract String getCompressionHandlerName();

   public UserConnection getUser() {
      return this.user;
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
