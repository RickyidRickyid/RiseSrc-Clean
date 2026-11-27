package hackclient.rise;

@gm(
   aliases = {"module.movement.sneak.name"},
   description = "module.movement.sneak.description",
   category = Category.MOVEMENT
)
public class SneakModule extends gj {
   private final BooleanModeValue Eh = new BooleanModeValue("Mode", this)
      .add(new Sneak_StandardMode("Standard", this))
      .add(new Sneak_HoldMode("Hold", this))
      .add(new Sneak_NCPMode("NCP", this))
      .cr("Standard");
}
