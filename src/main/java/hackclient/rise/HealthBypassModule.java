package hackclient.rise;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

@gm(
   aliases = {"module.player.healthbypass.name"},
   description = "module.player.healthbypass.description",
   category = Category.PLAYER
)
public final class HealthBypassModule extends gj {
   @EventLink
   public final dk<Event_ff> afH = var0 -> {
      if (aHu.bki != null && aHu.bkd != null) {
         for (Entity var2 : aHu.bkd.dGi) {
            if (var2 instanceof EntityPlayer) {
               EntityPlayer var3 = (EntityPlayer)var2;
               if (var3 != aHu.bki) {
                  float var4 = B(var3);
                  if ((!(var4 <= 0.0F) || var3.cvw) && !Float.isNaN(var4) && !Float.isInfinite(var4)) {
                     float var5 = var3.getMaxHealth();
                     if (var5 > 0.0F) {
                        var4 = Math.min(var4, var5);
                     }

                     var3.aY(var4);
                  }
               }
            }
         }
      }
   };

   public static float B(EntityLivingBase var0) {
      if (!(var0 instanceof EntityPlayer var1)) {
         return var0.getHealth();
      } else {
         net.minecraft.scoreboard.i var2 = var1.acO();
         if (var2 == null) {
            return var0.getHealth();
         } else {
            net.minecraft.scoreboard.g var3 = var2.gY(2);
            if (var3 == null) {
               return var0.getHealth();
            } else {
               net.minecraft.scoreboard.d var4 = var2.b(var1.yH(), var3);
               return (float)var4.akY();
            }
         }
      }
   }
}
