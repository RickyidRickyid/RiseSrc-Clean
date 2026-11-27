package hackclient.rise;

@gm(
   aliases = {"module.ghost.noclickdelay.name"},
   description = "module.ghost.noclickdelay.description",
   category = Category.GHOST
)
public class NoClickDelayModule extends gj {
   @EventLink
   public final dk<ej> BR = var0 -> {
      if (aHu.bki != null && aHu.bkd != null) {
         aHu.bkt = 0;
      }
   };
}
