package hackclient.rise;

@gm(
   aliases = {"module.combat.regen.name"},
   description = "module.combat.regen.description",
   category = Category.COMBAT
)
public final class RegenModule extends gj {
   private final BooleanModeValue qj = new BooleanModeValue("Mode", this)
      .add(new Regen_VanillaMode("Vanilla", this))
      .add(new Regen_VerusRegenMode("Verus Regen", this))
      .add(new Regen_WorldGuardMode("World Guard", this))
      .cr("Vanilla");
}
