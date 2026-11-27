package hackclient.rise;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;
import net.minecraft.network.play.server.z;

public class Velocity_WatchdogReduceMode extends aks<VelocityModule> {
   private final BooleanValue vK = new BooleanValue("Cancel On Ground", this, true);
   private final BooleanValue vL = new BooleanValue("Cancel On Attack", this, true);
   private final BooleanValue vM = new BooleanValue("Cancel Explosions", this, true);
   private final List<Packet<?>> vN = new ArrayList<>();
   private boolean vO = false;
   @EventLink
   public final dk<Event_fi> vP = var1x -> {
      if (!this.vO && aHu.bki != null) {
         Packet var2x = var1x.ds();
         if (var2x instanceof t var12) {
            if (var12.getEntityID() == aHu.bki.getEntityId()) {
               var1x.cF();
               synchronized (this.vN) {
                  this.vN.add(var2x);
               }
            }
         } else if (var2x instanceof net.minecraft.network.play.server.bc) {
            synchronized (this.vN) {
               if (!this.vN.isEmpty()) {
                  var1x.cF();
                  this.vN.add(var2x);
               }
            }
         } else if (var2x instanceof z) {
            synchronized (this.vN) {
               if (!this.vN.isEmpty()) {
                  var1x.cF();
                  this.vN.add(var2x);
               }
            }
         }
      }
   };
   @EventLink
   public final dk<Event_fj> vQ = var1x -> {
      if (this.vL.xq()) {
         if (var1x.ds() instanceof net.minecraft.network.play.client.c var2x && var2x.agC() == net.minecraft.network.play.client.d.dek) {
            this.v("attack");
         }
      }
   };
   @EventLink
   public final dk<ej> vR = var1x -> {
      if (this.vK.xq()) {
         if (aHu.bki.aO && !this.vN.isEmpty()) {
            this.v("ground");
         }
      }
   };

   public Velocity_WatchdogReduceMode(String var1, VelocityModule var2) {
      super(var1, var2);
   }

   private void v(String var1) {
      ArrayList var2;
      synchronized (this.vN) {
         if (this.vN.isEmpty()) {
            return;
         }

         var2 = new ArrayList<>(this.vN);
         this.vN.clear();
      }

      this.vO = true;

      try {
         for (Packet var4 : (Iterable<Packet>)(Object)(var2)) {
            ahu.q(var4);
         }
      } finally {
         this.vO = false;
      }
   }

   @Override
   public void onDisable() {
      this.v("disable");
   }
}
