package hackclient.rise;

@gm(
   aliases = {"Peircing", "Piercing"},
   description = "Allows attacks to raycast through blocks",
   category = Category.COMBAT
)
public final class PeircingModule extends gj {
   @EventLink
   public final dk<Event_dr> qi = var1 -> {
      if (aHu.bki != null && aHu.bkd != null) {
         if (aHu.bkA == null || aHu.bkA.dCK != net.minecraft.util.cf.dCP) {
            net.minecraft.util.ce var2 = aep.a(bs.bH(), this.gs(), this.gt(), aHu.bki, true);
            if (var2 != null && var2.dCK == net.minecraft.util.cf.dCP) {
               aHu.bkA = var2;
               aHu.bkk = var2.dCM;
            }
         }
      }
   };

   public double gs() {
      ReachModule var1 = this.e(ReachModule.class);
      return var1 != null && var1.isEnabled() ? Math.max(var1.BS.xq().doubleValue(), var1.BS.xC().doubleValue()) : 3.0;
   }

   public float gt() {
      HitboxModule var1 = this.e(HitboxModule.class);
      return var1 != null && var1.isEnabled() ? var1.Bl.xq().floatValue() : 0.0F;
   }
}
