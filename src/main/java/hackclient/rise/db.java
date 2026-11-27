package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;

public final class db extends am {
   @EventLink
   public final dk<Event_et> iC = var0 -> {
      if (ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_8)) {
         var0.dg();
      }
   };
}
