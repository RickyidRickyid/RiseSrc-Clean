package hackclient.rise;

@gm(
   aliases = {"module.movement.noslow.name"},
   description = "module.movement.noslow.description",
   category = Category.MOVEMENT
)
public class NoSlowModule extends gj {
   private final BooleanModeValue DP = new BooleanModeValue("Mode", this)
      .add(new NoSlow_VanillaMode("Vanilla", this))
      .add(new NoSlow_NCPMode("NCP", this))
      .add(new NoSlow_NewNCPMode("New NCP", this))
      .add(new NoSlow_IntaveMode("Intave", this))
      .add(new NoSlow_LegitMode("Legit", this))
      .add(new NoSlow_WatchdogPredictionMode("Watchdog Prediction", this))
      .add(new NoSlow_VariableMode("Variable", this))
      .add(new NoSlow_PredictionMode("Prediction", this))
      .add(new NoSlow_WatchdogMode("Watchdog", this))
      .add(new NoSlow_Grim19Mode("Grim 1.9", this))
      .add(new NoSlow_GrimMode("Grim", this))
      .add(new NoSlow_Grim30Mode("Grim 3.0", this))
      .add(new NoSlow_MatrixMode("Matrix", this))
      .cr("Vanilla");
   public final BooleanValue DQ = new BooleanValue("Food", this, false);
   public final BooleanValue DR = new BooleanValue("Potion", this, false);
   public final BooleanValue DS = new BooleanValue("Sword", this, false);
   public final BooleanValue DT = new BooleanValue("Bow", this, false);
}
