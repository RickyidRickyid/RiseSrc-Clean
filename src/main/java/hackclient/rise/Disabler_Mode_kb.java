package hackclient.rise;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.s;

public class Disabler_Mode_kb extends aks<DisablerModule> {
   private int xz = -1;
   private final NumberValue yf = new NumberValue("Reach Ticks", this, 1, 1, 5, 1);
   private final Queue<Packet<?>> yg = new ConcurrentLinkedQueue<>();
   private boolean yh = false;
   @EventLink
   public final dk<Event_ek> yi = var1x -> {
      if (aHu.bki.aO && aHu.bkA.dCK == net.minecraft.util.cf.dCO) {
         net.minecraft.util.b var2x = aHu.bkA.dh();
         Block var3 = aiv.u(var2x);
         float var4 = var3.a(aHu.bki, aHu.bkd, var2x);
         aHu.bjS.bGV = (float)((double)aHu.bjS.bGV - (double)var4 * 0.8);
      }

      if (aHu.bki.aUE % 400 != 0 && aHu.bki.abP > 2) {
         bm.a(30000, true, true, false, false, false, false, aHu.bki.aUE % 2 != 0);
      } else {
         ChatUtil.c("dispatched");
         bm.dispatch();
      }

      if ((!this.e(SpeedModule.class).isEnabled() && !this.e(FlightModule.class).isEnabled() && !aHu.bki.cxK && aHu.bki.aUE % 100 == 0 || aHu.bki.abP <= 5)
         && aHu.bki.cxK) {
      }
   };
   @EventLink
   public final dk<ej> yj = var0 -> {
      var0.setSprinting(false);
      if (aHu.bki.aUE % 2 == 0) {
         ahu.m(new net.minecraft.network.play.client.m());
      }
   };
   @EventLink
   public final dk<Event_fj> yk = var1x -> {
      if (var1x.ds() instanceof s var3) {
         this.yh = !this.yh;
      }

      if (var1x.ds() instanceof net.minecraft.network.play.client.c var6
         && var6.j(aHu.bkd) instanceof EntityLivingBase var7
         && aHu.bki.aUE % this.yf.xq().intValue() == 0) {
      }
   };
   @EventLink
   public final dk<Event_fi> yl = var1x -> {
      Packet var2x = var1x.ds();
      if (var2x instanceof net.minecraft.network.play.server.bc var3) {
         this.yh = !this.yh;
      }

      if (var2x instanceof net.minecraft.network.play.server.i var4) {
         var4.getX();
         var4.getY();
         var4.getZ();
         var4.getYaw();
         var4.getPitch();
      }
   };

   public Disabler_Mode_kb(String var1, DisablerModule var2) {
      super(var1, var2);
   }
}
