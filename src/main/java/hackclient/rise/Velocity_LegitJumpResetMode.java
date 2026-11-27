package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import net.minecraft.network.play.server.t;

public final class Velocity_LegitJumpResetMode extends aks<VelocityModule> {
   public final NumberValue uE = new NumberValue("Chance", this, 100, 0, 100, 1);
   public final BooleanValue uF = new BooleanValue("Legit Timing", this, false);
   private boolean gD;
   @EventLink
   public final dk<ej> uG = var1x -> this.gD = false;
   @EventLink
   public final dk<Event_ea> uH = var1x -> {
      if (!this.xk().qS.xq() || aHu.bki.cxK) {
         if (this.gD && Math.random() * 100.0 < this.uE.xq().doubleValue()) {
            var1x.setJump(true);
            if (ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_21_2)) {
            }
         }
      }
   };
   @EventLink
   public final dk<Event_fi> uI = var1x -> {
      if ((!this.xk().qS.xq() || aHu.bki.cxK) && !var1x.isCancelled()) {
         if (aHu.bki.aO) {
            if (var1x.ds() instanceof t var3
               && var3.getEntityID() == aHu.bki.getEntityId()
               && var3.dgi > 0
               && (!this.uF.xq() || aHu.bki.ae <= 14 || aHu.bki.cuV <= 1)) {
               this.gD = true;
            }
         }
      }
   };

   public Velocity_LegitJumpResetMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }
}
