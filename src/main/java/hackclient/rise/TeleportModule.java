package hackclient.rise;

@gm(
   aliases = {"module.movement.teleport.name"},
   description = "module.movement.teleport.description",
   category = Category.MOVEMENT
)
public class TeleportModule extends gj {
   private final BooleanModeValue Ff = new BooleanModeValue("Mode", this)
      .add(new Teleport_MiniBloxMode("MiniBlox", this))
      .add(new Teleport_WatchdogBedWarsMode("Watchdog BedWars", this))
      .cr("Vanilla");
}
