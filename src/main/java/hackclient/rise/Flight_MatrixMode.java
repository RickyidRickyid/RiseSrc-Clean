package hackclient.rise;

import com.viaversion.viarewind.protocol.v1_9to1_8.Protocol1_9To1_8;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import de.florianmichael.vialoadingbase.ViaLoadingBase;

public class Flight_MatrixMode extends aks<FlightModule> {
   private boolean Hu;
   private boolean Hv;
   private boolean Hw;
   @EventLink
   public final dk<Event_fi> Hx = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.server.i var2x) {
         var1x.setCancelled(true);
         double var13 = var2x.getX();
         double var5 = var2x.getY();
         double var7 = var2x.getZ();
         float var9 = aHu.bki.pn;
         float var10 = aHu.bki.po;
         if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_9)) {
            UserConnection var11 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
            PacketWrapper var12 = PacketWrapper.create(ServerboundPackets1_9.ACCEPT_TELEPORTATION, var11);
            var12.write(Types.VAR_INT, var2x.dfC);
            var12.sendToServer(Protocol1_9To1_8.class);
         }

         ahu.n(new net.minecraft.network.play.client.h(var13, var5, var7, var9, var10, false));
         aHu.bki.setPosition(var13, var5, var7);
         aHu.bki.jump();
         if (this.Hw) {
            this.xk().setEnabled(false);
         }

         this.Hw = true;
      }
   };
   @EventLink
   public final dk<Event_ea> Hy = var0 -> {
      if (aHu.bki.tT > 15 && aHu.bki.tT < 19) {
         var0.setForward(0.0F);
      }
   };
   @EventLink
   public final dk<Event_ep> Hz = var1x -> {
      if (aHu.bki.ae > 1) {
         aHu.bki.ug += 0.00348;
      }

      if (aHu.bki.aO) {
         aHu.bki.jump();
      }

      if ((double)aHu.bki.cvA > 0.1 && !this.Hw) {
         aHu.bki.ug = 0.42;
         ait.strafe(1.97);
      }

      if (this.Hw && aHu.bki.tT == 20) {
         aHu.bki.ug = 0.42;
         ait.strafe(9.3);
      }
   };

   public Flight_MatrixMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.Hw = false;
      this.Hu = false;
   }

   @Override
   public void onDisable() {
      this.Hw = false;
      this.Hu = false;
   }
}
