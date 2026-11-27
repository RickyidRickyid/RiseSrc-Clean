package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.block.BlockLiquid;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;
import net.minecraft.util.AxisAlignedBB;

public class Jesus_WatchdogMode extends aks<JesusModule> {
   private Boolean Ne = false;
   @EventLink
   public final dk<Event_et> Nf = var1x -> {
      if (var1x.dg() instanceof BlockLiquid && !aHu.bki.cvU) {
         this.Ne = true;
         int var2x = var1x.dh().xf();
         int var3 = var1x.dh().xg();
         int var4 = var1x.dh().xj();
         var1x.a(AxisAlignedBB.h((double)var2x, (double)var3, (double)var4, (double)(var2x + 1), (double)(var3 + 1), (double)(var4 + 1)));
      } else {
         this.Ne = false;
      }
   };
   @EventLink
   public final dk<ej> Ng = var0 -> {
      if (aiv.wf() && !aHu.bki.cvU) {
         aHu.bki.aO = true;
         var0.setPosY(var0.getPosY() - (aHu.bki.aUE % 2 == 0 ? 0.0625 : 0.0325));
         var0.setOnGround(false);
      }
   };
   @EventLink
   public final dk<Event_ep> Nh = var0 -> {
      if (aiv.wf() && aHu.bki.ae > 10 && !aHu.bki.cvU) {
         if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_13)) {
            var0.setSpeed(0.204);
         } else {
            var0.setSpeed(0.152);
         }
      } else if (aiv.wf() && aHu.bki.ae > 1) {
         ait.strafe();
      }

      if (aHu.bki.cvU && ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_13)) {
         ait.strafe(0.18);
      }
   };
   @EventLink(
      cH = 0
   )
   public final dk<Event_fi> Ni = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof t && this.Ne || var2x instanceof t && (aiv.wf() || aHu.bki.cvU)) {
         t var3 = (t)var2x;
         if (var3.getEntityID() == aHu.bki.getEntityId()) {
            var3.dgi = 0;
            var1x.cF();
            return;
         }
      }
   };

   public Jesus_WatchdogMode(String var1, JesusModule var2) {
      super(var1, var2);
   }
}
