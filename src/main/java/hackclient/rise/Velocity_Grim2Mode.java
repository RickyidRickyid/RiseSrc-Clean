package hackclient.rise;

import java.util.Random;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public final class Velocity_Grim2Mode extends aks<VelocityModule> {
   private final BooleanValue uo = new BooleanValue("Full Rotation Fix", this, true);
   private final BooleanValue up = new BooleanValue("Fake S08", this, true);
   private final BooleanValue uq = new BooleanValue("Cancel Velocity", this, true);
   private final NumberValue ur = new NumberValue("Rotation Noise", this, 0.001, 0.0, 0.1, 0.001);
   private final BooleanValue us = new BooleanValue("Debug Log", this, false);
   private final Random ut = new Random();
   @EventLink
   public final dk<Event_fj> uu = var1x -> {
      if (aHu.bki != null && aHu.bkd != null) {
         if (this.uo.xq() && var1x.ds() instanceof net.minecraft.network.play.client.e var3 && var3.agH()) {
            float var4 = var3.getYaw();
            float var5 = var3.getPitch();
            if (this.h(var4) || this.h(var5)) {
               float var6 = this.ur.xq().floatValue();
               var4 += (float)(this.ut.nextBoolean() ? 1 : -1) * var6;
               var5 += (float)(this.ut.nextBoolean() ? 1 : -1) * var6;
               Object var7;
               if (var3.isMoving()) {
                  var7 = new net.minecraft.network.play.client.h(var3.agE(), var3.agF(), var3.agG(), var4, var5, var3.isOnGround());
               } else {
                  var7 = new net.minecraft.network.play.client.g(var4, var5, var3.isOnGround());
               }

               var1x.e((Packet<?>)var7);
               this.debug("Full rotation bypass");
            }
         }
      }
   };
   @EventLink
   public final dk<Event_fi> uv = var1x -> {
      if (aHu.bki != null && aHu.bkd != null) {
         Packet var2x = var1x.ds();
         if (this.up.xq() && var2x instanceof net.minecraft.network.play.server.i var3) {
            aHu.bki.setPosition(var3.getX(), var3.getY(), var3.getZ());
            aHu.bki.uf = 0.0;
            aHu.bki.ug = 0.0;
            aHu.bki.uh = 0.0;
            var1x.setCancelled(true);
            this.debug("Fake S08");
         }

         if (this.uq.xq() && var2x instanceof t var4 && var4.getEntityID() == aHu.bki.getEntityId()) {
            var1x.setCancelled(true);
            this.debug("Velocity cancelled");
         }
      }
   };

   public Velocity_Grim2Mode(String var1, VelocityModule var2) {
      super(var1, var2);
   }

   private boolean h(float var1) {
      float var2 = Math.abs(var1 % 90.0F);
      return var2 < 0.01F || var2 > 89.99F;
   }

   private void debug(String var1) {
      if (this.us.xq()) {
         ChatUtil.b("§8[§cGrimVelocity2§8] §7" + var1);
      }
   }
}
