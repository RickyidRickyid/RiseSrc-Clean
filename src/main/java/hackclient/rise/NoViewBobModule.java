package hackclient.rise;

@gm(
   aliases = {"NoViewBob", "No View Bob"},
   description = "Disables camera or full hand view bobbing",
   category = Category.RENDER
)
public final class NoViewBobModule extends gj {
   private final BooleanModeValue mode = new BooleanModeValue("Mode", this)
      .add(new SubMode("Full"))
      .add(new SubMode("Camera Only"))
      .cr("Full");

   /** True when the first-person hand bobbing should also be removed (Full mode). */
   public boolean cancelsHand() {
      return this.isEnabled() && "Full".equals(this.mode.xq().getName());
   }
}
