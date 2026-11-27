package hackclient.rise;

@gm(
   aliases = {"module.ghost.wtap.name", "Extra Knock Back", "Super Knock Back", "Knock Back", "Sprint Reset"},
   description = "module.ghost.wtap.description",
   category = Category.GHOST
)
public class WTapModule_2 extends gj {
   private final BooleanModeValue Cf = new BooleanModeValue("Mode", this)
      .add(new WTap_LegitMode("Legit", this))
      .add(new WTap_SilentMode("Silent", this))
      .cr("Legit");
   public final NumberValue Cg = new NumberValue("WTap Chance", this, 100, 0, 100, 1);
}
