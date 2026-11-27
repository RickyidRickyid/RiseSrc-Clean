package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.init.Blocks;

public final class de extends am {
   @EventLink(
      cH = 1
   )
   public final dk<Event_ep> iG = var0 -> {
      if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_17)) {
         if (!aHu.bki.a(net.minecraft.potion.a.djM)) {
            return;
         }

         if (aiv.q(0.0, -1.0, 0.0) == Blocks.cRT || aiv.q(0.0, -1.0, 0.0) == Blocks.cQa) {
            return;
         }

         float[][] var10000 = new float[][]{{0.11999998F, 0.15599997F}, {0.13999997F, 0.18199998F}};
         Math.min(aHu.bki.b(net.minecraft.potion.a.djM).ajR(), 1);
         aHu.bki.isSprinting();
      }
   };
}
