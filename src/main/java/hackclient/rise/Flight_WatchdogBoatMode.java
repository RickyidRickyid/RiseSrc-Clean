package hackclient.rise;

import java.util.Deque;
import java.util.concurrent.ConcurrentLinkedDeque;
import net.minecraft.network.Packet;
import org.lwjgl.input.Keyboard;

public final class Flight_WatchdogBoatMode extends aks<FlightModule> {
   private static final long KW = 1000L;
   private static final double KX = 0.42;
   private final NumberValue KY = new NumberValue("Speed", this, 1, 0.1, 9.5, 0.1);
   private final Deque<Packet<?>> KZ = new ConcurrentLinkedDeque<>();
   private double La;
   private net.minecraft.entity.item.b Lb;
   private boolean Lc;
   private boolean Ld;
   private long Le;
   @EventLink
   public final dk<fh> Lf = var1x -> {
      if (this.xk().isEnabled()) {
         this.xk().toggle();
      }
   };
   @EventLink
   public final dk<Event_fj> Lg = var1x -> {
      if (this.j(var1x.ds())) {
         var1x.cF();
      }
   };
   @EventLink
   public final dk<Event_fi> Lh = var1x -> {
      if (this.Lc && var1x.ds() instanceof net.minecraft.network.play.server.bc) {
         this.KZ.offer(var1x.ds());
         var1x.cF();
      }
   };
   @EventLink
   public final dk<Event_ek> Li = var1x -> {
      this.hG();
      if (this.hI()) {
         this.La = 0.0;
         this.hJ();
      } else if (this.Ld) {
         this.La = 0.0;
         if (aHu.bkp == null) {
            if (Keyboard.isKeyDown(aHu.aLB.ckO.cO())) {
               this.La = 0.42;
            } else if (Keyboard.isKeyDown(aHu.aLB.ckP.cO())) {
               this.La = -0.42;
            }

            aHu.aLB.ckP.az(false);
         }
      }
   };
   @EventLink
   public final dk<Event_ep> Lj = var1x -> {
      if (this.hI()) {
         this.hJ();
         var1x.setStrafe(0.0F);
         var1x.setForward(0.0F);
         var1x.setFriction(0.0F);
      } else if (this.Ld) {
         if (aHu.bki.gX % 1.0 != 0.0) {
            aHu.bki.ug = this.La;
         }

         aHu.bki.uf = 0.0;
         aHu.bki.uh = 0.0;
         var1x.setFriction(this.KY.xq().floatValue());
      }
   };

   public Flight_WatchdogBoatMode(String var1, FlightModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.gU();
   }

   @Override
   public void onDisable() {
      this.hK();
   }

   private void hG() {
      if (this.hI()) {
         this.hJ();
      }

      if (!this.Lc && aHu.bki.cva instanceof net.minecraft.entity.item.b) {
         this.Lb = (net.minecraft.entity.item.b)aHu.bki.cva;
         aHu.bki.swingItem();
         ahu.m(new net.minecraft.network.play.client.c(this.Lb, net.minecraft.network.play.client.d.dek));
         this.Lc = true;
         this.Le = System.currentTimeMillis() + 1000L;
         this.hJ();
      }

      if (this.Lc && !this.Ld && this.hH()) {
         this.Ld = true;
         this.Le = System.currentTimeMillis() + 1000L;
         this.hJ();
      }
   }

   private boolean hH() {
      return this.Lb == null || this.Lb.cvw || aHu.bkd == null || aHu.bkd.cn(this.Lb.getEntityId()) != this.Lb;
   }

   private boolean j(Packet<?> var1) {
      return !(var1 instanceof net.minecraft.network.play.client.n var2)
         ? false
         : var2.agN() == net.minecraft.network.play.client.o.deF && (aHu.bki.cva instanceof net.minecraft.entity.item.b || this.Lb != null);
   }

   private boolean hI() {
      return this.Le > System.currentTimeMillis();
   }

   private void hJ() {
      if (aHu.bki != null) {
         aHu.bki.uf = 0.0;
         aHu.bki.ug = 0.0;
         aHu.bki.uh = 0.0;
      }
   }

   private void hK() {
      this.hL();
      this.gU();
      this.hJ();
      if (aHu.aLB != null) {
         int var1 = aHu.aLB.ckP.cO();
         net.minecraft.client.settings.d.k(var1, Keyboard.isKeyDown(var1));
      }
   }

   private void hL() {
      Packet var1;
      while ((var1 = this.KZ.poll()) != null) {
         if (aHu.BG() != null) {
            try {
               var1.a(aHu.BG());
            } catch (Exception var2) {
            }
         }
      }
   }

   private void gU() {
      this.Lb = null;
      this.Lc = false;
      this.Ld = false;
      this.Le = 0L;
      this.La = 0.0;
      this.KZ.clear();
   }
}
