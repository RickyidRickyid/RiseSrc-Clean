package hackclient.rise;

@gm(
   aliases = {"module.ghost.hitbox.name"},
   description = "module.ghost.hitbox.description",
   category = Category.GHOST
)
public class HitboxModule extends gj {
   public final NumberValue Bl = new NumberValue("Expand Amount", this, 0, 0, 6, 0.01);
   private final BooleanValue Bm = new BooleanValue("Effect range", this, true);
   @EventLink
   public final dk<Event_fs> Bn = var1 -> {
      var1.c(this.Bl.xq().floatValue());
      if (!this.Bm.xq()) {
         var1.i(var1.dC() - this.Bl.xq().doubleValue());
      }
   };
   @EventLink
   public final dk<Event_eb> Bo = var0 -> aHu.bkA = aep.c(bs.fk, 4.5);
}
