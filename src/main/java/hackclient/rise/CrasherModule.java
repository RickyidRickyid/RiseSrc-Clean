package hackclient.rise;

@gm(
   aliases = {"module.combat.crasher.name"},
   description = "module.exploit.crasher.description",
   category = Category.EXPLOIT
)
public class CrasherModule extends gj {
   private final BooleanModeValue wk = new BooleanModeValue("Mode", this)
      .add(new Crasher_VanillaMode("Vanilla", this))
      .add(new Crasher_CustomMode("Custom", this))
      .cr("Vanilla");
}
