package de.florianmichael.vialoadingbase.provider;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.protocol.version.BaseVersionProvider;
import de.florianmichael.vialoadingbase.ViaLoadingBase;

public class VLBBaseVersionProvider extends BaseVersionProvider {
   public ProtocolVersion getClosestServerProtocol(UserConnection var1) {
      try {
      return var1.isClientSide() ? ViaLoadingBase.getInstance().getTargetVersion() : super.getClosestServerProtocol(var1);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
