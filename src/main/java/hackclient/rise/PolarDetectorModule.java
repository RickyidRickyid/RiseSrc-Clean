package hackclient.rise;

import net.minecraft.network.play.client.s;

@gm(
   aliases = {"module.player.polardetector.name"},
   description = "module.player.polardetector.description",
   category = Category.PLAYER
)
public class PolarDetectorModule extends gj {
   boolean aiF = false;
   @EventLink
   public final dk<ej> aiG = var1 -> {
      if (aHu.bki.aUE == 30) {
         ChatUtil.b(this.aiF ? "Polar is enabled" : "Polar is disabled");
      }
   };
   @EventLink
   public final dk<Event_fj> aiH = var1 -> {
      if (var1.ds() instanceof s) {
         this.aiF = true;
      }
   };
   @EventLink
   public final dk<fh> aiI = var1 -> this.aiF = false;

   @Override
   public void onEnable() {
      cg.e("Polar Detector", "Join a game and this module will notify you of polars status");
   }
}
