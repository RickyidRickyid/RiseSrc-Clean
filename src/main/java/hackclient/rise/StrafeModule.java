package hackclient.rise;

@gm(
   aliases = {"module.movement.strafe.name"},
   description = "module.movement.strafe.description",
   category = Category.MOVEMENT
)
public class StrafeModule extends gj {
   private NumberValue EA = new NumberValue("Strength", this, 100, 1, 100, 1);
   public final BooleanValue EB = new BooleanValue("Hypixel Fly Disabler", this, false);
   @EventLink
   public final dk<Event_ep> EC = var1 -> {
      if (!this.EB.xq()) {
         ait.partialStrafePercent((double)this.EA.xq().floatValue());
      }
   };
   @EventLink
   public final dk<Event_ei> ED = var1 -> {
      double var2 = net.minecraft.util.bt.aM(Math.toDegrees(ait.direction()));
      double var4 = net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2(aHu.bki.uh, aHu.bki.uf)) - 90.0);
      if (this.EB.xq()) {
         if (!aHu.bki.aO && aHu.bki.tT != 1 && aHu.bki.ae >= 20) {
            if (aHu.bki.ae <= 1 || !(ahr.n(var2, var4) > 90.0)) {
               double var6 = aHu.bki.uf;
               double var8 = aHu.bki.uh;
               ait.strafe();
               aHu.bki.uh = (aHu.bki.uh * 2.1 + var8 * 1.0) / 3.1;
               aHu.bki.uf = (aHu.bki.uf * 2.1 + var6 * 1.0) / 3.1;
            } else if (ahr.n(var2, var4) > 90.0) {
               ait.a(ait.speed(), (float)var4 - 180.0F);
            }
         } else {
            ait.strafe();
         }
      }
   };

   @Override
   public void onDisable() {
      aHu.bka.dDF = 1.0F;
   }
}
