package hackclient.rise;

@gm(
   aliases = {"Mimic"},
   description = "",
   category = Category.COMBAT
)
public final class MimicModule extends gj {
   private BooleanValue qg = new BooleanValue("Rotations", this, true, new Mimic_RotationsMode("Rotations", this));
   private BooleanValue qh = new BooleanValue("Clicker", this, true, new Mimic_ClickerMode("Clicker", this));
}
