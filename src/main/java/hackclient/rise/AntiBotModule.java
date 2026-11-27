package hackclient.rise;

@gm(
   aliases = {"module.combat.antibot.name"},
   description = "module.combat.antibot.description",
   category = Category.COMBAT
)
public final class AntiBotModule extends gj {
   private final BooleanValue lw = new BooleanValue("Funcraft Check", this, false, new AntiBot_Mode_ho("", this));
   private final BooleanValue lx = new BooleanValue("Tab Check", this, false, new AntiBot_Mode_hp("", this));
   private final BooleanValue ly = new BooleanValue("NPC Detection Check", this, false, new AntiBot_Mode_hs("", this));
   private final BooleanValue lz = new BooleanValue("Duplicate Name Check", this, false, new AntiBot_Mode_hn("", this));
   private final BooleanValue lA = new BooleanValue("No Ping Check", this, false, new AntiBot_Mode_hu("", this));
   private final BooleanValue lB = new BooleanValue("Cubecraft Bedrock Check", this, false, new AntiBot_Mode_ht("", this));
   private final BooleanValue lC = new BooleanValue("Duplicate Unique ID Check", this, false, new AntiBot_Mode_hm("", this));
   private final BooleanValue lD = new BooleanValue("Colour Check", this, false, new AntiBot_Mode_hm("", this));
   private final BooleanValue lE = new BooleanValue("Time Visible Check", this, false, new AntiBot_Mode_hv("", this));
   private final BooleanValue lF = new BooleanValue("Middle Click Bot", this, false, new AntiBot_Mode_hr("", this));
   private final BooleanValue lG = new BooleanValue("Advanced", this, false, new AntiBot_Mode_hk("", this));
   private final BooleanValue lH = new BooleanValue("Advanced 2", this, false, new AntiBot_Mode_hj("", this));

   @Override
   public void onDisable() {
      a.a.x().clear();
   }
}
