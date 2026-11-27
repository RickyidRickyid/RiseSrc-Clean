package hackclient.rise;

import java.util.HashSet;
import java.util.UUID;
import net.minecraft.entity.Entity;

@gm(
   aliases = {"module.player.antifireball.name"},
   description = "module.player.antifireball.description",
   category = Category.PLAYER
)
public class AntiFireBallModule extends gj {
   private final BooleanValue adw = new BooleanValue("Rotate", this, true);
   private final BooleanValue adx = new BooleanValue("Movement Correction", this, true, () -> !this.adw.xq());
   private final BooleanValue ady = new BooleanValue("Bad Packets Check", this, false);
   public final rip.vantage.commons.util.time.a adz = new rip.vantage.commons.util.time.a();
   public int adA = 0;
   private final HashSet<UUID> adB = new HashSet<>();
   @EventLink(
      cH = -100
   )
   public final dk<Event_ek> adC = var1 -> this.jP();
   @EventLink(
      cH = -100
   )
   public final dk<Event_ff> adD = var1 -> this.jP();

   public final void jP() {
      if ((!bb.aW() || !this.ady.xq()) && this.adz.T((long)this.adA)) {
         for (Entity var2 : aHu.bkd.dGi) {
            if (var2 instanceof net.minecraft.entity.projectile.c && var2.T(aHu.bki) < 6.0F) {
               if (this.adw.xq()) {
                  bs.a(ajj.z(var2), 10.0, this.adx.xq() ? cb.gH : cb.gG);
               }

               ait.strafe(0.0);
               if (var2.T(aHu.bki) <= 3.0F && !this.adB.contains(var2.UX())) {
                  ahu.m(new net.minecraft.network.play.client.m());
                  ahu.m(new net.minecraft.network.play.client.c(var2, net.minecraft.network.play.client.d.dek));
                  this.adB.add(var2.UX());
                  break;
               }

               aiv.h(0, true);
               aiv.h(0, false);
               break;
            }
         }
      }
   }
}
