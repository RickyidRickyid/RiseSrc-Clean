package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public final class Velocity_BufferAbuseMode extends aks<VelocityModule> {
   private final NumberValue sF = new NumberValue("Horizontal", this, 100, 0, 100, 1);
   private final NumberValue sG = new NumberValue("Vertical", this, 100, 0, 100, 1);
   private final NumberValue sH = new NumberValue("Buffer", this, 1, 1, 3, 1);
   private int sI;
   @EventLink
   public final dk<Event_fi> sJ = var1x -> {
      if ((!this.xk().qS.xq() || aHu.bki.cxK) && !var1x.isCancelled()) {
         Packet var2x = var1x.ds();
         double var3 = this.sF.xq().doubleValue();
         double var5 = this.sG.xq().doubleValue();
         if (var2x instanceof t var7 && var7.getEntityID() == aHu.bki.getEntityId()) {
            if (this.sI < this.sH.xq().intValue()) {
               var1x.cF();
               this.sI++;
               return;
            }

            var1x.e(var7);
            this.sI = 0;
         }

         if (var2x instanceof net.minecraft.network.play.server.ar var8) {
            if (this.sI < this.sH.xq().intValue()) {
               var1x.cF();
               this.sI++;
               return;
            }

            var8.gW *= var3 / 100.0;
            var8.gX *= var5 / 100.0;
            var8.gY *= var3 / 100.0;
            var1x.e(var8);
            this.sI = 0;
         }
      }
   };

   public Velocity_BufferAbuseMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }
}
