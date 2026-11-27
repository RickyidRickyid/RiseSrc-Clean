package hackclient.rise;

import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.s;

public class Disabler_Mode_kn extends aks<DisablerModule> {
   private final BooleanValue yW = new BooleanValue("Movement", this, false);
   private final BooleanValue yX = new BooleanValue("Sprint", this, false);
   private final BooleanValue yY = new BooleanValue("Damage", this, false);
   private final ConcurrentLinkedQueue<Packet<?>> yZ = new ConcurrentLinkedQueue<>();
   private final ConcurrentLinkedQueue<Packet<?>> za = new ConcurrentLinkedQueue<>();
   private boolean zb;
   private final rip.vantage.commons.util.time.a zc = new rip.vantage.commons.util.time.a();
   private int zd = 0;
   @EventLink
   public final dk<ej> ze = var1x -> {
      if (this.yW.xq()) {
         this.zd++;
         if (aHu.bki.aUE % 100 == 0) {
            ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, aHu.bki.aO));
            ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW, -0.015625, aHu.bki.gY, false));
            ahu.n(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, aHu.bki.aO));
            this.zb = true;
         }

         if (this.zc.T(500L) && !this.yZ.isEmpty()) {
            ahu.n(this.yZ.poll());
            this.zc.aX();
         }

         if (this.yY.xq()) {
            if (aHu.bki.aUE % 200 == 0 && this.zd >= 100) {
               ain.a(aio.aRL, 3.42F, 1, false, false);
            }

            if (this.zd > 101) {
               cg.a("Verus Movement Disabler", "you must get damaged now", 3000);
            }
         }
      }

      if (aHu.bki.cxN > 0) {
         this.zd = 0;
      }

      if (this.zc.T(400L) && !this.za.isEmpty()) {
         ahu.n(this.za.poll());
         this.zc.aX();
      }

      if (this.yX.xq() && ait.isMoving()) {
         ahu.n(
            new net.minecraft.network.play.client.n(
               aHu.bki, aHu.bki.aUE % 2 == 0 ? net.minecraft.network.play.client.o.deJ : net.minecraft.network.play.client.o.deI
            )
         );
      }
   };
   @EventLink
   public final dk<Event_fj> zf = var1x -> {
      Packet var2x = var1x.ds();
      if (this.yX.xq()
         && var2x instanceof net.minecraft.network.play.client.n var3
         && (var3.agN() == net.minecraft.network.play.client.o.deI || var3.agN() == net.minecraft.network.play.client.o.deJ)) {
         var1x.cF();
      }

      if (this.yW.xq()) {
         if (var2x instanceof s) {
            this.yZ.add(var2x);
            var1x.cF();
            if (this.yZ.size() > 300) {
               ahu.n(this.yZ.poll());
            }
         }

         if (var2x instanceof net.minecraft.network.play.client.a var4) {
            var4.key -= 30;
            this.za.add(var4);
            var1x.cF();
         }
      }
   };
   @EventLink
   public final dk<Event_fe> zg = var1x -> {
      if (this.yW.xq()) {
         if (this.zb) {
            var1x.cF();
         }

         this.zb = false;
      }
   };
   @EventLink
   public final dk<fh> zh = var1x -> {
      cg.a("Verus Movement Disabler", "wait for damage from disabler or otherwise", 3000);
      this.yZ.clear();
      this.za.clear();
      this.zb = false;
   };

   public Disabler_Mode_kn(String var1, DisablerModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      cg.a("Verus Movement Disabler", "wait for damage from disabler or otherwise", 3000);
   }
}
