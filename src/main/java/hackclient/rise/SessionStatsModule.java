package hackclient.rise;

@gm(
   aliases = {"module.render.sessionstats.name"},
   description = "module.render.sessionstats.description",
   category = Category.RENDER
)
public final class SessionStatsModule extends gj {
   private final DragValue asS = new DragValue("", this, new Vector2d(100.0, 200.0), true);
   private final BooleanModeValue asT = new BooleanModeValue("Mode", this)
      .add(new SessionStats_RueMode("Rue", this))
      .add(new SessionStats_ModernMode("Modern", this))
      .cr("Modern");

   public DragValue mS() {
      return this.asS;
   }
}
