package hackclient.rise;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.network.Packet;

public final class cw extends am {
   @EventLink(
      cH = 0
   )
   public final dk<Event_fj> ij = var0 -> {
      if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_13)) {
         UserConnection var10000 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
         Packet var2 = var0.ds();
         if (var2 instanceof net.minecraft.network.play.client.i var3
            && (var3.agI() == net.minecraft.network.play.client.j.det || var3.agI() == net.minecraft.network.play.client.j.des)) {
            ahu.m(new net.minecraft.network.play.client.m());
         }

         if (var2 instanceof net.minecraft.network.play.client.r var4 && var4.getMode() == 4) {
            ahu.m(new net.minecraft.network.play.client.m());
         }

         if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_17)
            && ViaLoadingBase.getInstance().getTargetVersion().olderThan(ProtocolVersion.v1_21)
            && var2 instanceof net.minecraft.network.play.client.k var5
            && var5.getPlacedBlockDirection() == 255) {
            bs.bH();
         }
      }
   };
}
