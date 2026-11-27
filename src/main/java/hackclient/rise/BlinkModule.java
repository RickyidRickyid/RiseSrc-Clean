package hackclient.rise;

@gm(
   aliases = {"module.player.blink.name"},
   description = "module.player.blink.description",
   category = Category.PLAYER
)
public class BlinkModule extends gj {
   public BooleanValue yx = new BooleanValue("Pulse", this, false);
   public BoundsNumberValue xb = new BoundsNumberValue("Delay", this, 2, 2, 2, 40, 1, () -> !this.yx.xq());
   public int pu;
   private net.minecraft.client.entity.b px;
   @EventLink
   public final dk<ej> adZ = var0 -> bm.blink();
   @EventLink
   public final dk<Event_eh> aea = var1 -> {
      if (aHu.bki.aUE > this.pu && this.yx.xq()) {
         this.gk();
         bm.dispatch();
         this.gl();
      }
   };
   @EventLink
   public final dk<fh> aeb = var1 -> this.gk();

   @Override
   public void onEnable() {
      this.gk();
   }

   @Override
   public void onDisable() {
      this.gl();
   }

   public void gk() {
      if (aHu.bki != null) {
         this.pu = aHu.bki.aUE + (int)ahr.l((double)this.xb.xq().intValue(), (double)this.xb.xC().intValue());
      }
   }

   public void gl() {
      if (this.px != null) {
         a.a.x().c(this, this.px);
         aHu.bkd.co(this.px.getEntityId());
         this.px = null;
      }
   }
}
