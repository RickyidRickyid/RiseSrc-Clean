package hackclient.rise;

@gm(
   aliases = {"module.movement.step.name"},
   description = "module.movement.step.description",
   category = Category.MOVEMENT
)
public class StepModule extends gj {
   private final BooleanModeValue Ez = new BooleanModeValue("Mode", this)
      .add(new Step_VanillaMode("Vanilla", this))
      .add(new Step_NCPMode("NCP", this))
      .add(new Step_NewNCPMode("New NCP", this))
      .add(new Step_NCPPacketlessMode("NCP Packetless", this))
      .add(new Step_VulcanMode("Vulcan", this))
      .add(new Step_MatrixMode("Matrix", this))
      .add(new Step_JumpMode("Jump", this))
      .add(new Step_WatchdogMode("Watchdog", this))
      .cr("Vanilla");
}
