package hackclient.rise;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

@gm(
   aliases = {"module.player.autohead.name"},
   description = "module.player.autohead.description",
   category = Category.PLAYER
)
public class AutoHeadModule extends gj {
   private final NumberValue adH = new NumberValue("Health", this, 15, 1, 20, 1);
   private final BoundsNumberValue adI = new BoundsNumberValue("Delay", this, 500, 1000, 50, 5000, 50);
   private final rip.vantage.commons.util.time.a adJ = new rip.vantage.commons.util.time.a();
   private long adK;
   @EventLink
   public final dk<ej> adL = var1 -> {
      if (this.adJ.T(this.adK) && !(aHu.bki.WU() > 0.0F) && !this.e(ScaffoldModule.class).isEnabled()) {
         for (int var2 = 0; var2 < 9; var2++) {
            ItemStack var3 = aHu.bki.cLn.fi(var2);
            if (var3 != null) {
               Item var4 = var3.bP();
               if (var4 instanceof net.minecraft.item.ci && !(aHu.bki.getHealth() > this.adH.xq().floatValue())) {
                  bu var10000 = this.d(bu.class);
                  bu.setSlot(var2);
                  if (!bb.aW()) {
                     aHu.bjS.If();
                     bu var10002 = this.d(bu.class);
                     ahu.m(new net.minecraft.network.play.client.k(bu.bO()));
                     this.adK = Math.round(ahr.l((double)this.adI.xq().longValue(), (double)this.adI.xC().longValue()));
                     this.adJ.aX();
                  }
               }
            }
         }
      }
   };
}
