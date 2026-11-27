package hackclient.rise;

import com.viaversion.viarewind.protocol.v1_9to1_8.Protocol1_9To1_8;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.util.LinkedList;
import java.util.Queue;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.s;
import net.minecraft.network.play.server.t;

public class Flight_Grim2Mode extends aks<FlightModule> {
   private boolean Gk = false;
   private boolean Gl = false;
   private int Gm = 0;
   public static final Queue<Packet<?>> Gn = new LinkedList<>();
   @EventLink
   public final dk<fh> Go = var1x -> {
      this.xk().toggle();
      this.Gm = 0;
      this.Gk = false;
      this.Gl = false;
      Gn.clear();
   };
   @EventLink
   public final dk<ej> Gp = var1x -> {
      if (this.Gk) {
         this.Gm++;
         if (this.Gm >= 8) {
            for (int var2x = 0; var2x < 1; var2x++) {
               this.hr();
            }
         }

         this.Gm = 0;
         this.Gk = false;
      }
   };
   @EventLink
   public final dk<Event_fj> Gq = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof s && this.Gl) {
         var1x.setCancelled(true);
         if (Gn.isEmpty()) {
            this.Gk = true;
         }

         Gn.add(var2x);
      }

      if (var2x instanceof net.minecraft.network.play.client.c && this.Gl && !Gn.isEmpty()) {
         while (!Gn.isEmpty()) {
            ahu.n(Gn.poll());
         }
      }
   };
   @EventLink
   public final dk<Event_fi> Gr = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.server.i && this.Gl && !Gn.isEmpty()) {
         while (!Gn.isEmpty()) {
            ahu.n(Gn.poll());
         }
      }

      if (var2x instanceof t var3 && var3.getEntityID() == aHu.bki.getEntityId()) {
         if (this.Gl || !Gn.isEmpty()) {
            return;
         }

         this.Gm = 0;
         this.Gl = true;
         var1x.setCancelled(true);
      }
   };

   public Flight_Grim2Mode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.Gm = 0;
      this.Gk = false;
      this.Gl = false;
      Gn.clear();
      super.onEnable();
   }

   @Override
   public void onDisable() {
      this.Gm = 0;
      this.Gk = false;
      this.Gl = false;

      while (!Gn.isEmpty()) {
         ahu.n(Gn.poll());
      }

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
