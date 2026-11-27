package hackclient.rise;

import net.minecraft.item.af;

@gm(
   aliases = {"module.ghost.fastplace.name"},
   description = "module.ghost.fastplace.description",
   category = Category.GHOST
)
public class FastPlaceModule extends gj {
   private final NumberValue Bh = new NumberValue("Delay", this, 0, 0, 3, 1);
   @EventLink
   public final dk<ej> Bi = var1 -> {
      bu var10000 = this.d(bu.class);
      if (bu.bO() != null) {
         var10000 = this.d(bu.class);
         if (bu.bO().bP() instanceof af) {
            aHu.bkJ = Math.min(aHu.bkJ, this.Bh.xq().intValue());
         }
      }
   };
}
