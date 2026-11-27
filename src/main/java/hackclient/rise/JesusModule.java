package hackclient.rise;

@gm(
   aliases = {"module.movement.jesus.name"},
   description = "module.movement.jesus.description",
   category = Category.MOVEMENT
)
public class JesusModule extends gj {
   public final BooleanModeValue DC = new BooleanModeValue("Mode", this)
      .add(new Jesus_VanillaMode("Vanilla", this))
      .add(new Jesus_VulcanGravityMode("Vulcan Gravity", this))
      .add(new Jesus_KarhuMode("Karhu", this))
      .add(new Jesus_NCPMode("NCP", this))
      .add(new Jesus_WatchdogMode("Watchdog", this))
      .add(new Jesus_VulcanDolphinMode("Vulcan Dolphin", this))
      .add(new Jesus_WatchdogDolphin118Mode("Watchdog Dolphin 1.18+", this))
      .cr("Vanilla");
   private final BooleanValue DD = new BooleanValue("Allow Jump", this, true);
   @EventLink
   public final dk<Event_ee> DE = var1 -> {
      if (!this.DD.xq() && aiv.wf()) {
         var1.cF();
      }
   };
}
