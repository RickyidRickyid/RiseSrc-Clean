package hackclient.rise;

@gm(
   aliases = {"module.render.hurtcolor.name"},
   description = "module.render.hurtcolor.description",
   category = Category.RENDER
)
public final class HurtColorModule extends gj {
   private final BooleanValue ari = new BooleanValue("1.7 Damage Animation", this, true);
   @EventLink
   public final dk<Event_fo> arj = var1 -> var1.o(this.ari.xq());
}
