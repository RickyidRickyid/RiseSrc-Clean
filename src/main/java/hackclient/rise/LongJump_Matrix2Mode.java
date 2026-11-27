package hackclient.rise;

import com.viaversion.viarewind.protocol.v1_9to1_8.Protocol1_9To1_8;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.entity.Entity;

public class LongJump_Matrix2Mode extends aks<LongJumpModule> {
   private final BooleanValue Nv = new BooleanValue("Silent", this, false);
   private boolean Hu;
   private double Nw;
   private double Nx;
   private double Ny;
   private boolean Nz;
   @EventLink
   public final dk<Event_fi> NA = var1x -> {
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
         this.xk().setEnabled(false);
      }
   };
   @EventLink
   public final dk<Event_ea> NB = var0 -> {
      if (!ait.isMoving()) {
         var0.setForward(1.0F);
      }
   };
   @EventLink
   public final dk<Event_fu> NC = var1x -> {
      if (this.Nv.xq()) {
         double var10000 = (double)aHu.bka.caw;
         double var4 = this.Nw;
         double var6 = this.Ny;
         double var8 = this.Nx;
         aHu.aLB.cjQ = false;
         Entity var10 = aHu.Co();
         var10.gW = var4;
         var10.gX = var6;
         var10.gY = var8;
         var10.aTq = var4;
         var10.aTr = var6;
         var10.aTs = var8;
      }
   };
   @EventLink
   public final dk<Event_ep> ND = var1x -> {
      if (aHu.bki.aO) {
         aHu.bki.jump();
      }

      this.Hu = true;
      if (aHu.bki.ae > 1) {
         aHu.bki.ug += 0.00348;
      }

      if (this.Hu && (double)aHu.bki.cvA > 0.1) {
         aHu.bki.ug = 0.42;
         ait.strafe(1.97);
      }
   };

   public LongJump_Matrix2Mode(String var1, LongJumpModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      this.Hu = false;
      if (this.Nz) {
         aHu.aLB.cjQ = true;
      }
   }

   @Override
   public void onEnable() {
      if (aHu.aLB.cjQ) {
         this.Nz = true;
      } else {
         this.Nz = false;
      }

      this.Nw = aHu.bki.gW;
      this.Nx = aHu.bki.gY;
      this.Ny = aHu.bki.gX;
   }
}
