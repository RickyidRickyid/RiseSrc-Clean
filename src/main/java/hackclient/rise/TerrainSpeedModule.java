package hackclient.rise;

@gm(
   aliases = {"module.movement.terrainspeed.name"},
   description = "module.movement.terrainspeed.description",
   category = Category.MOVEMENT
)
public class TerrainSpeedModule extends gj {
   public final BooleanModeValue Fg = new BooleanModeValue("Mode", this)
      .add(new TerrainSpeed_WatchdogMode("Watchdog", this))
      .add(new TerrainSpeed_BloxdMode("Bloxd", this))
      .cr("Watchdog");
}
