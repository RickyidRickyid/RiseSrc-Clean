package hackclient.rise;

import com.viaversion.viarewind.protocol.v1_9to1_8.Protocol1_9To1_8;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.block.Block;

public class NoFall_Mode_uz extends aks<NoFallModule> {
   private boolean alD = false;
   @EventLink
   public final dk<Event_eh> alE = var1x -> {
      this.alD = aHu.aLB.ckO.RQ();
      if ((double)aHu.bki.cvA > 2.5) {
         aHu.aLB.ckO.az(true);
         int var2x = (int)Math.floor(aHu.bki.gW);
         int var3 = (int)Math.floor(aHu.bki.gX);
         int var4 = (int)Math.floor(aHu.bki.gY);
         net.minecraft.util.b var5 = new net.minecraft.util.b(var2x, var3 - 1, var4);
         Block var6 = aHu.bkd.L(var5).dg();
         if (!var6.xO().Aq()) {
            this.hr();
            aHu.bki.jump();
            aHu.aLB.ckO.az(this.alD);
         }
      }
   };

   public NoFall_Mode_uz(String var1, NoFallModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      aHu.aLB.ckO.az(false);
   }

   private void hr() {
      try {
         if (!ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_9)) {
            return;
         }

         UserConnection var1 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
         PacketWrapper var2 = PacketWrapper.create(ServerboundPackets1_9.PLAYER_COMMAND, var1);
         var2.write(Types.VAR_INT, aHu.bki.getEntityId());
         var2.write(Types.VAR_INT, 8);
         var2.write(Types.VAR_INT, 0);
         var2.sendToServer(Protocol1_9To1_8.class);
      } catch (Exception var3) {
      }
   }
}
