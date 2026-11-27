package hackclient.rise;

@gm(
   aliases = {"OldAnimations", "Old Animations"},
   description = "1.7 blockhit, rod, red armor, health & sneak",
   category = Category.RENDER,
   autoEnabled = true
)
public final class OldAnimationsModule extends gj {
   private final BooleanValue blockhitValue = new BooleanValue("1.7 Blockhit & Use Swing", this, true);
   private final BooleanValue swingValue = new BooleanValue("Left+Right Swing", this, true);
   private final BooleanValue rodValue = new BooleanValue("1.7 Rod", this, true);
   private final BooleanValue armorValue = new BooleanValue("1.7 Red Armor", this, true);
   private final BooleanValue healthValue = new BooleanValue("1.7 Health Bar", this, true);
   private final BooleanValue sneakValue = new BooleanValue("1.7 Smooth Sneak", this, true);

   public boolean blockhit() {
      return this.isEnabled() && this.blockhitValue.xq();
   }

   public boolean swingWhileUsing() {
      return this.isEnabled() && this.swingValue.xq();
   }

   public boolean oldRod() {
      return this.isEnabled() && this.rodValue.xq();
   }

   public boolean redArmor() {
      return this.isEnabled() && this.armorValue.xq();
   }

   public boolean oldHealth() {
      return this.isEnabled() && this.healthValue.xq();
   }

   public boolean smoothSneak() {
      return this.isEnabled() && this.sneakValue.xq();
   }

   @Override
   public void onDisable() {
      ModHooks.resetSneakEye();
   }
}
