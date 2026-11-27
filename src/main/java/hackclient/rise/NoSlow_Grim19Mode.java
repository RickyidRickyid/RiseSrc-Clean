package hackclient.rise;

import com.viaversion.viabackwards.protocol.v1_19to1_18_2.Protocol1_19To1_18_2;
import com.viaversion.viarewind.protocol.v1_9to1_8.Protocol1_9To1_8;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.packet.ServerboundPackets1_19;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.item.ai;

public class NoSlow_Grim19Mode extends aks<NoSlowModule> {
   int Pj;
   @EventLink
   public final dk<ej> Pk = var1x -> {
      if (aHu.bki.isUsingItem() && ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_9)) {
         UserConnection var2x = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
         if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19)) {
            PacketWrapper var3 = PacketWrapper.create(ServerboundPackets1_19.USE_ITEM, var2x);
            var3.write(Types.VAR_INT, 1);
            var3.write(Types.VAR_INT, aHu.bjS.Ia());
            var3.sendToServer(Protocol1_19To1_18_2.class);
         } else {
            PacketWrapper var4 = PacketWrapper.create(ServerboundPackets1_9.USE_ITEM, var2x);
            var4.write(Types.VAR_INT, 1);
            var4.sendToServer(Protocol1_9To1_8.class);
         }

         this.Pj++;
      } else if (aHu.bki.isUsingItem() && aHu.bki.aUE % 5 == 0) {
         ChatUtil.b("use 1.9+ for this bypass");
      } else {
         this.Pj = 0;
      }
   };
   @EventLink
   public final dk<Event_en> Pl = var1x -> {
      if (this.xk().DQ.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.bg) {
         var1x.cF();
      }

      if (this.xk().DR.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.by) {
         var1x.cF();
      }

      if (this.xk().DS.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.cp) {
         var1x.cF();
      }

      if (this.xk().DT.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof ai) {
         var1x.cF();
      }
   };

   public NoSlow_Grim19Mode(String var1, NoSlowModule var2) {
      super(var1, var2);
   }
}
