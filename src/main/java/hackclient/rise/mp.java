package hackclient.rise;

@gm(
   aliases = {"module.movement.wallclimb.name", "Spider"},
   description = "module.movement.wallclimb.description",
   category = Category.MOVEMENT
)
public class mp extends gj {
   private final BooleanModeValue Fh = new BooleanModeValue("Mode", this)
      .add(new WallClimb_VulcanMode("Vulcan", this))
      .add(new WallClimb_VerusMode("Verus", this))
      .add(new rk("Grim", this))
      .add(new WallClimb_WatchdogMode("Watchdog", this))
      .add(new WallClimb_MineMenClubMode("MineMenClub", this))
      .cr("Vulcan");
}
