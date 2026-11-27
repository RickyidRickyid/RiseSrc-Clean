package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.network.play.client.s;

public final class df extends am {
   @EventLink(
      cH = 0
   )
   public final dk<Event_fj> iH = var0 -> {
      if (!var0.isCancelled() && ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_17) && var0.ds() instanceof s) {
      }
   };
}
