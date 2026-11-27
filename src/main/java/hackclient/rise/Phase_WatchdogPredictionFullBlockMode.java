package hackclient.rise;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class Phase_WatchdogPredictionFullBlockMode extends aks<PhaseModule> {
   private boolean yq;
   @EventLink
   private dk<Event_fe> FM = var1x -> this.yq = this.yq;
   @EventLink
   private dk<Event_ei> FN = var1x -> {
      ait.stop();
      if (aHu.bki.abP == 1) {
      }

      if (aHu.bki.aO) {
      }

      if (aHu.bki.tT == 5) {
         this.yq = true;
      }

      if (!aHu.bki.aO && aHu.bki.abP != 1) {
         aHu.bki.aTt = 0.1F;
      }

      if (aHu.bki.ug < 0.0 && aHu.bki.tT > 11) {
      }

      if (this.yq) {
      }

      aHu.bki.ug = 0.0;
   };
   @EventLink
   private dk<Event_fi> FO = var1x -> {
      if (var1x.ds() instanceof t var2x && var2x.getEntityID() == aHu.bki.getEntityId()) {
      }

      if (var1x.ds() instanceof net.minecraft.network.play.server.a var4) {
         ;
      }

      Packet var5 = var1x.ds();
      if (var5 instanceof net.minecraft.network.play.server.i && this.yq) {
         net.minecraft.network.play.server.i var7 = (net.minecraft.network.play.server.i)var5;
         var7.getX();
         var7.getY();
         var7.getZ();
         var7.getYaw();
         var7.getPitch();
      }
   };
   @EventLink
   private dk<ej> ys = var0 -> {
      if (aHu.bki.aUE % 2 == 0) {
         double var1x = ait.direction();
         double var10000 = (double)(-net.minecraft.util.bt.bx((float)var1x) * 100.0F);
         var10000 = (double)(net.minecraft.util.bt.bB((float)var1x) * 100.0F);
         var0.setPosY(var0.getPosY() + 100.0);
         UserConnection var7 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
         net.minecraft.client.d.BL().bkd.Ia();
         PacketWrapper var10 = PacketWrapper.create(ServerboundPackets1_9.ACCEPT_TELEPORTATION, var7);
         var10.write(Types.VAR_INT, 12);
      }

      UserConnection var11 = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
      net.minecraft.client.d.BL().bkd.Ia();
      PacketWrapper var4 = PacketWrapper.create(ServerboundPackets1_9.ACCEPT_TELEPORTATION, var11);
      var4.write(Types.VAR_INT, 10);
   };
   @EventLink
   private dk<Event_fj> FP = var0 -> {
      Packet var2x = var0.ds();
      if (var2x instanceof net.minecraft.network.play.client.f) {
         ;
      }
   };
   @EventLink
   private final dk<Event_fe> Rx = var0 -> {
   };

   public Phase_WatchdogPredictionFullBlockMode(String var1, PhaseModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      ChatUtil.c("collide with a block and wait until the server clips you down");
      if (aHu.bki.aO) {
      }

      this.yq = false;
   }

   @Override
   public void onDisable() {
      this.yq = false;
      aHu.bki.cLJ.cNa = false;
   }
}
