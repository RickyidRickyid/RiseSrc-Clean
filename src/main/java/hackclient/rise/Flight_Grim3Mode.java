package hackclient.rise;

import com.viaversion.viarewind.protocol.v1_9to1_8.Protocol1_9To1_8;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import de.florianmichael.vialoadingbase.ViaLoadingBase;

public class Flight_Grim3Mode extends aks<FlightModule> {
   private int Gs;
   @EventLink
   public final dk<Event_ek> Gt = var1x -> {
      if (!aHu.bki.aO) {
         this.Gs++;
      } else {
         this.Gs = 0;
      }
   };
   @EventLink
   public final dk<Event_eh> Gu = var1x -> {
      if (!aHu.bki.aO) {
         this.hr();
      }
   };

   public Flight_Grim3Mode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.Gs = 0;
      super.onEnable();
   }

   @Override
   public void onDisable() {
      this.Gs = 0;
      super.onDisable();
   }

   private void hr() {
      if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_9)) {
         UserConnection var1 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
         PacketWrapper var2 = PacketWrapper.create(ServerboundPackets1_9.PLAYER_COMMAND, var1);
         var2.write(Types.VAR_INT, aHu.bki.getEntityId());
         var2.write(Types.VAR_INT, 8);
         var2.write(Types.VAR_INT, 0);
         var2.sendToServer(Protocol1_9To1_8.class);
      }
   }
}
