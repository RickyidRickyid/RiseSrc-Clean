package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public final class Velocity_WatchdogDamageBoostFlyDisablerMode extends aks<VelocityModule> {
   private final NumberValue uP = new NumberValue("Horizontal", this, 0, 0, 100, 1);
   private final NumberValue uQ = new NumberValue("Vertical", this, 0, 0, 100, 1);
   @EventLink
   public final dk<Event_fi> uR = var1x -> {
      if ((!this.xk().qS.xq() || aHu.bki.cxK) && !var1x.isCancelled() && !this.e(FlightModule.class).isEnabled() && !this.e(LongJumpModule.class).isEnabled()) {
         Packet var2x = var1x.ds();
         double var3 = this.uP.xq().doubleValue();
         double var5 = this.uQ.xq().doubleValue();
         if (var2x instanceof t var7 && var7.getEntityID() == aHu.bki.getEntityId()) {
            if (!this.e(SpeedModule.class).isEnabled()
               || aHu.bki.tT <= 0
               || !(ait.speed() < Math.hypot((double)var7.ahz() / 8000.0, (double)var7.ahB() / 8000.0))) {
               if (!aHu.bki.aO || this.e(SpeedModule.class).isEnabled()) {
                  ChatUtil.b("no boost");
                  var1x.cF();
               } else if (!this.e(SpeedModule.class).isEnabled()) {
                  aHu.bki.ug = (double)var7.ahA() / 8000.0;
                  var1x.cF();
               }
            }

            var1x.e(var7);
         }

         if (var2x instanceof net.minecraft.network.play.server.ar var8) {
            if (var3 == 0.0 && var5 == 0.0) {
               var1x.cF();
               return;
            }

            var8.gW *= var3 / 100.0;
            var8.gX *= var5 / 100.0;
            var8.gY *= var3 / 100.0;
            var1x.e(var8);
         }
      }
   };

   public Velocity_WatchdogDamageBoostFlyDisablerMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }
}
