package hackclient.rise;

import com.viaversion.viabackwards.protocol.v1_19to1_18_2.Protocol1_19To1_18_2;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.packet.ServerboundPackets1_19;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ai;

public class NoSlow_WatchdogPredictionMode extends aks<NoSlowModule> {
   boolean bi;
   int Pj;
   public NumberValue pT = new NumberValue("Max Ping Spoof", this, 8, 0, 30, 1);
   public NumberValue PU = new NumberValue("When to finish eating", this, 30, 20, 36, 1);
   public final BooleanValue PV = new BooleanValue("Non-Blink Speed Bypass", this, true);
   @EventLink
   public final dk<ej> PW = var1x -> {
      if (aHu.bki.acA() != null) {
         Item var2x = aHu.bki.acA().bP();
         if (aHu.bki.isUsingItem()) {
            if ((!(var2x instanceof net.minecraft.item.cp) || !this.xk().DS.xq())
               && (
                  var2x instanceof net.minecraft.item.bg && this.xk().DQ.xq() && aHu.bki.isEating()
                     || var2x instanceof ai && this.xk().DT.xq()
                     || aHu.bki.VW().bP() instanceof net.minecraft.item.by
                        && !net.minecraft.item.by.gb(aHu.bki.VW().yP())
                        && this.xk().DR.xq()
                        && aHu.bki.isEating()
               )) {
               this.Pj++;
               if (this.Pj > this.pT.xq().intValue()) {
                  bm.a(30000, true, false, false, false, true);
               }
            }

            this.bi = true;
         } else if (this.bi) {
            this.Pj = 0;
            this.bi = false;
            bm.dispatch();
         }

         if (this.Pj > this.PU.xq().intValue()) {
            aHu.aLB.ckS.az(false);
         }
      }
   };
   @EventLink
   public final dk<Event_eo> PX = var1x -> {
      if (aHu.bki.isUsingItem() && aHu.bki.cyp > 0.0F && this.PV.xq() && this.Pj <= this.pT.xq().intValue()) {
         aHu.bki.setSprinting(true);
      }
   };
   @EventLink(
      cH = 1
   )
   public final dk<Event_ek> PY = var1x -> {
      if ((!KillAuraModule.mD || !this.e(KillAuraModule.class).isEnabled())
         && (!aHu.bki.aO || aHu.bki.cuV > 2)
         && !aHu.aLB.ckN.RQ()
         && !aHu.aLB.ckL.RQ()
         && aHu.bki.abP > 5
         && aHu.bki.isUsingItem()
         && (aHu.bki.VW() == null || !(aHu.bki.VW().bP() instanceof net.minecraft.item.cp))
         && (aHu.bki.VW() == null || !(aHu.bki.VW().bP() instanceof ai))) {
         bs.a(new Vector2f(aHu.bki.pn + 45.0F, aHu.bki.po), 10.0, cb.gH);
      }
   };
   @EventLink
   public final dk<Event_en> PZ = var1x -> {
      if (this.xk().DQ.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.bg && this.Pj > this.pT.xq().intValue()) {
         var1x.cF();
      }

      if (this.xk().DR.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.by && this.Pj > this.pT.xq().intValue()) {
         var1x.cF();
      }

      if (this.xk().DS.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.cp) {
         ahu.m(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.deu, net.minecraft.util.b.dxd, net.minecraft.util.ao.dzG));
         bc.dispatch();
         if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_19)) {
            UserConnection var2x = (UserConnection)Via.getManager().getConnectionManager().getConnections().iterator().next();
            PacketWrapper var3 = PacketWrapper.create(ServerboundPackets1_19.USE_ITEM, var2x);
            var3.write(Types.VAR_INT, 0);
            var3.write(Types.VAR_INT, aHu.bjS.Ia());
            var3.sendToServer(Protocol1_19To1_18_2.class);
         } else {
            bu var10002 = this.d(bu.class);
            ahu.m(new net.minecraft.network.play.client.k(bu.bO()));
         }

         var1x.cF();
      }

      if (this.xk().DT.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof ai && this.Pj > this.pT.xq().intValue()) {
         var1x.cF();
      }
   };

   public NoSlow_WatchdogPredictionMode(String var1, NoSlowModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
   }
}
