package hackclient.rise;

import com.viaversion.viarewind.protocol.v1_9to1_8.Protocol1_9To1_8;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.entity.EntityLivingBase;

public class Speed_GrimMode extends aks<SpeedModule> {
   private final NumberValue RY = new NumberValue("Bounding Box Size", this, 0.4, 0, 1, 0.1);
   private final NumberValue RZ = new NumberValue("in Player Speed", this, 0.08, 0, 0.08, 0.01);
   private final NumberValue Sa = new NumberValue("Move Flying Increase", this, 1.0E-4, 0, 0.001, 1.0E-5);
   public final BooleanValue Sb = new BooleanValue("Fast Fall", this, true);
   private int Gs = 0;
   private int Sc = 0;
   @EventLink(
      cH = 1
   )
   public final dk<Event_ek> Sd = var1x -> {
      if (!aHu.bki.aO) {
         this.Gs++;
      } else {
         this.Gs = 0;
      }

      if (!aHu.bki.cvu && !aHu.bki.aO && (!aHu.aLB.ckK.RQ() || !aHu.aLB.ckN.RQ()) && (!aHu.aLB.ckK.RQ() || !aHu.aLB.ckL.RQ()) && !this.Sb.xq()) {
         bs.a(new Vector2f((float)((double)(aHu.bki.pn + 45.0F) + Math.random()), aHu.bki.po), 10.0, cb.gH);
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<ej> Se = var1x -> {
      if (this.Sb.xq()) {
         if (this.Sc == 0) {
            this.Sc = var1x.isOnGround() ? 1 : 0;
         } else {
            this.Sc = 0;
         }

         var1x.setOnGround(this.Sc != 0);
         if (aHu.bki.aO) {
            aHu.bki.jump();
         }
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_eh> Sf = var1x -> {
      if (this.Sb.xq()) {
         if (!aHu.bki.aO && this.Sc >= 0) {
            if (this.Gs < 1 || this.Gs > 5) {
               return;
            }

            this.hr();
            aHu.bki.setSneaking(false);
            if (this.Gs == 2) {
               aHu.bki.jump();
            }
         }
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ep> Sg = var1x -> {
      aHu.bkd
         .dGi
         .stream()
         .filter(var0 -> var0 instanceof EntityLivingBase)
         .map(var0 -> (EntityLivingBase)var0)
         .filter(
            var1xx -> var1xx != aHu.bki && aHu.bki.Ve().af(this.RY.xq().doubleValue(), this.RY.xq().doubleValue(), this.RY.xq().doubleValue()).q(var1xx.Ve())
         )
         .forEach(var1xx -> ait.moveFlying(this.RZ.xq().doubleValue()));
      ait.moveFlying(this.Sa.xq().doubleValue());
      if ((!Velocity_GrimMode.dj && (Velocity_GrimMode.tU == 0 || Velocity_GrimMode.tU >= 6) || !aHu.bki.aO)
         && aHu.bki.cxN == 0
         && aHu.bki.aO
         && aHu.aLB.ckO.RQ()) {
         aHu.bki.jump();
      }
   };

   public Speed_GrimMode(String var1, SpeedModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      aHu.aLB.ckP.az(false);
      aHu.aLB.ckO.az(false);
      this.Gs = 0;
      this.Sc = 0;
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
