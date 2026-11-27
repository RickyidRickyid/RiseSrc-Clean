package hackclient.rise;

import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class Velocity_DelayMode extends aks<VelocityModule> {
   private final NumberValue tn = new NumberValue("Delay (ticks)", this, 5, 0, 40, 1);
   private final BooleanValue to = new BooleanValue("Delay Explosions", this, true);
   private final Deque<in> tp = new ArrayDeque<>();
   private boolean tq = false;
   @EventLink
   public final dk<Event_fi> tr = var1x -> {
      if (!this.tq && aHu.bki != null) {
         Packet var2x = var1x.ds();
         if (var2x instanceof t var7) {
            if (var7.getEntityID() == aHu.bki.getEntityId()) {
               var1x.cF();
               int var9 = this.tn.xq().intValue();
               int var10 = aHu.bki.aUE;
               this.tp.addLast(new in(var7, var10 + var9));
            }
         } else if (var2x instanceof net.minecraft.network.play.server.bc var6) {
            var1x.cF();
            int var8 = this.tn.xq().intValue();
            int var5 = aHu.bki.aUE;
            this.tp.addLast(new in(var6, var5 + var8));
         } else {
            if (this.to.xq() && var2x instanceof net.minecraft.network.play.server.ar) {
               var1x.cF();
               int var3 = this.tn.xq().intValue();
               int var4 = aHu.bki.aUE;
               this.tp.addLast(new in(var2x, var4 + var3));
            }
         }
      }
   };
   @EventLink
   public final dk<Event_ff> ts = var1x -> {
      if (aHu.bki != null && !this.tp.isEmpty()) {
         int var2x = aHu.bki.aUE;

         while (!this.tp.isEmpty() && this.tp.peekFirst().tu <= var2x) {
            Packet var3 = this.tp.removeFirst().tt;
            this.tq = true;

            try {
               ahu.q(var3);
            } finally {
               this.tq = false;
            }
         }

         ChatUtil.c(this.tp.peekFirst().tu - var2x);
      }
   };

   public Velocity_DelayMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      if (!this.tp.isEmpty()) {
         this.tq = true;

         try {
            for (in var2 : this.tp) {
               ahu.q(var2.tt);
            }
         } finally {
            this.tq = false;
            this.tp.clear();
         }
      }
   }
}
