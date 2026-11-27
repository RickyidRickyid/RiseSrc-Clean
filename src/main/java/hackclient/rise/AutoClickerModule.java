package hackclient.rise;

import net.minecraft.client.renderer.EntityRenderer;

@gm(
   aliases = {"module.ghost.autoclicker.name"},
   description = "module.ghost.autoclicker.description",
   category = Category.GHOST
)
public class AutoClickerModule extends gj {
   private final BooleanModeValue AI = new BooleanModeValue("Mode", this)
      .add(new AutoClicker_NormalMode("Normal", this))
      .add(new AutoClicker_DragClickSimulationsMode("Drag Click Simulations", this))
      .cr("Normal");
   private final BooleanValue AJ = new BooleanValue("Jitter", this, false);
   private final rip.vantage.commons.util.time.a AK = new rip.vantage.commons.util.time.a();
   private double AL;
   private double AM;
   @EventLink
   public final dk<Event_dr> AN = var1 -> {
      this.AK.aX();
      this.AL = (Math.random() - 0.5) * 4.0;
      this.AM = (Math.random() - 0.5) * 4.0;
   };
   @EventLink
   public final dk<Event_fu> AO = var1 -> {
      aHu.bkt = -1;
      if (!this.AK.T(100L) && this.AJ.xq() && aHu.aLB.ckU.RQ()) {
         EntityRenderer.bMA = (float)((Math.random() - 0.5) * 400.0 / (double)net.minecraft.client.d.Cu() * this.AL);
         EntityRenderer.bMB = (float)((Math.random() - 0.5) * 400.0 / (double)net.minecraft.client.d.Cu() * this.AM);
      }
   };
}
