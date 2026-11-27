package hackclient.rise;

@gm(
   aliases = {"module.combat.norotate.name"},
   description = "module.exploit.norotate.description",
   category = Category.EXPLOIT
)
public class NoRotateModule extends gj {
   private final BooleanModeValue xa = new BooleanModeValue("Mode", this)
      .add(new NoRotate_CancelMode("Cancel", this))
      .add(new NoRotate_EditMode("Edit", this))
      .cr("Edit");
}
