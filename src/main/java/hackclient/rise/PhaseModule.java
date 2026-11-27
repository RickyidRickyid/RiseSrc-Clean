package hackclient.rise;

@gm(
   aliases = {"module.movement.phase.name"},
   description = "module.movement.phase.description",
   category = Category.MOVEMENT
)
public class PhaseModule extends gj {
   private final BooleanModeValue DU = new BooleanModeValue("Mode", this)
      .add(new Phase_NormalMode("Normal", this))
      .add(new Phase_NCPMode("NCP", this))
      .add(new Phase_WatchdogSemiBlockMode("Watchdog Semi Block", this))
      .add(new Phase_WatchdogPredictionFullBlockMode("Watchdog Prediction Full Block", this))
      .add(new Phase_Watchdog1171FullBlockMode("Watchdog 1.17.1 Full Block", this))
      .add(new Phase_WatchdogBlinkMode("Watchdog Blink", this))
      .add(new Phase_BlocksMCMode("BlocksMC", this))
      .add(new Phase_VulcanMode("Vulcan", this))
      .add(new Phase_GrimMode("Grim", this))
      .cr("Normal");
}
