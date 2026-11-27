package hackclient.rise;

import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

@gm(
   aliases = {"module.other.timer.name"},
   description = "module.other.timer.description",
   category = Category.MOVEMENT
)
public final class TimerModule extends gj {
   private boolean HL;
   public static ConcurrentLinkedQueue<ahv> abO = new ConcurrentLinkedQueue<>();
   private int abP;
   private long UW;
   private final BoundsNumberValue abQ = new BoundsNumberValue("Timer", this, 1, 2, 0.1, 20, 0.05);
   public final BooleanValue abR = new BooleanValue("Watchdog", this, false);
   public final BooleanValue abS = new BooleanValue("Compensate Low Timer", this, false);
   public final NumberValue abT = new NumberValue("Compensate Speed", this, 1.5, 1.0, 5.0, 0.05, () -> !this.abS.xq());
   public final NumberValue abU = new NumberValue("Balance Multiplier", this, 1, 0.1, 10.0, 0.05, () -> !this.abS.xq());
   private double yA = 0.0;
   private boolean abV;
   @EventLink(
      cH = 2
   )
   public final dk<ej> abW = var1 -> {
      if (!this.abR.xq()) {
         if (!this.abV) {
            aHu.bka.dDF = (float)ahr.l((double)this.abQ.xq().floatValue(), (double)this.abQ.xC().floatValue());
         }

         if (this.abS.xq() && this.abV) {
            aHu.bka.dDF = this.abT.xq().floatValue();
         }
      } else if (this.abR.xq()) {
         var1.setOnGround(true);
         if (this.HL && System.currentTimeMillis() > this.UW) {
            aHu.bki.uf *= 0.0;
            aHu.bki.uh *= 0.0;
            this.UW = 0L;
            this.e(TimerModule.class).toggle();
         }
      }
   };
   @EventLink(
      cH = 3
   )
   public final dk<Event_ek> abX = var1 -> {
      if (this.abR.xq()) {
         bm.a(9999999, false, false, false, false, true);
         aHu.bki.cvk = true;
      }
   };
   @EventLink
   public final dk<Event_ff> abY = var1 -> {
      if (this.abR.xq() && !this.HL) {
         if (aHu.bki.aO) {
            this.abP++;
            double var2 = aHu.bki.gW;
            double var4 = aHu.bki.gX;
            double var6 = aHu.bki.gY;
            ahu.m(new net.minecraft.network.play.client.f(var2, var4, var6, true));
            ahu.m(new net.minecraft.network.play.client.f(var2, var4 - 1.0E-16, var6, true));
            ahu.m(new net.minecraft.network.play.client.f(var2, var4 + 0.07, var6, true));
            ahu.m(new net.minecraft.network.play.client.f(var2, var4, var6, true));
            aHu.bka.dDF = this.abQ.xq().floatValue();
         } else if (this.abR.xq()) {
         }
      }
   };
   @EventLink
   public final dk<Event_ea> abZ = var1 -> {
      if (this.abR.xq() && aHu.bki.aO && this.abP == 0) {
         ait.stop();
      }
   };
   @EventLink
   public final dk<Event_ep> aca = var1 -> {
      if (this.abR.xq() && this.HL) {
         ait.stop();
         aHu.bka.dDF = 1.0F;
         if (aHu.bki.aO) {
            abO.forEach(var0 -> ahu.o(var0.ds()));
            abO.clear();
            bm.dispatch();
         }
      }
   };
   @EventLink(
      cH = 0
   )
   public final dk<Event_fj> acb = var1 -> {
      if (aHu.bki.abP == 1) {
      }

      if (this.abS.xq()) {
         Packet var2 = var1.ds();
         if (var2 instanceof net.minecraft.network.play.client.e && (!var1.isCancelled() || bc.cR)) {
            if (this.abV) {
               if (this.yA > 0.0) {
                  this.yA--;
                  if (this.yA <= 0.0) {
                     this.abV = false;
                     aHu.bka.dDF = 1.0F;
                     this.toggle();
                  }
               }
            } else if (this.iD()) {
               this.yA = this.yA + this.abU.xq().doubleValue();
            }
         }
      }

      if (this.abR.xq() && aHu.bki.aO) {
         Packet var3 = var1.ds();
         if (var3 instanceof net.minecraft.network.play.server.bc) {
            abO.add(new ahv(var3));
            var1.cF();
         }
      }
   };
   @EventLink
   public final dk<Event_fi> acc = var1 -> {
      if (this.abR.xq()) {
         Packet var2 = var1.ds();
         if (var2 instanceof t) {
            var1.cF();
         }

         if (var2 instanceof net.minecraft.network.play.server.i) {
            var1.cF();
         }
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_fe> acd = var0 -> {
   };
   @EventLink
   public final dk<Event_ee> ace = var1 -> {
      if (this.abR.xq()) {
         var1.cF();
      }
   };
   @EventLink
   public final dk<Event_dx> acf = var1 -> {
      if (this.abS.xq() && var1.cO() == this.e(TimerModule.class).getKey() && this.isEnabled()) {
         if (!this.abV && this.yA > 0.0) {
            this.abV = true;
            aHu.bka.dDF = this.abT.xq().floatValue();
            var1.cF();
            return;
         }

         if (this.abV) {
            var1.cF();
            return;
         }
      }

      if (this.abR.xq() && var1.cO() == this.e(TimerModule.class).getKey() && !this.HL) {
         this.UW = System.currentTimeMillis() + 200L;
         this.HL = true;
         ChatUtil.b("sent");
         var1.cF();
      }

      if (this.abR.xq() && this.HL) {
         var1.cF();
      }
   };

   @Override
   public void onEnable() {
      this.yA = 0.0;
      this.abV = false;
      if (this.abR.xq()) {
         aHu.bki.cvJ = 0.0F;
         this.HL = false;
         this.abP = 0;
         this.UW = 0L;
      }
   }

   @Override
   public void onDisable() {
      if (aHu.bka.dDF != 1.0F) {
         aHu.bka.dDF = 1.0F;
      }

      if (this.abR.xq()) {
         aHu.bki.cvJ = 0.6F;
         aHu.bki.uf *= 0.0;
         aHu.bki.uh *= 0.0;
      }
   }

   private boolean iD() {
      return this.abQ.xq().floatValue() < 1.0F || aHu.bka.dDF < 1.0F;
   }
}
