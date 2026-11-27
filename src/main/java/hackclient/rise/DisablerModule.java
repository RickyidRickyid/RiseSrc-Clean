package hackclient.rise;

@gm(
   aliases = {"module.combat.disabler.name"},
   description = "module.exploit.disabler.description",
   category = Category.EXPLOIT
)
public class DisablerModule extends gj {
   private final BooleanValue wl = new BooleanValue("Cubecraft", this, false, new Disabler_Mode_ju("", this));
   private final BooleanValue wm = new BooleanValue("Mine Land Kick Checks", this, false, new Disabler_Mode_kc("", this));
   private final BooleanValue wn = new BooleanValue("Watchdog", this, false, new Disabler_Mode_jp("", this));
   private final BooleanValue wo = new BooleanValue("Verus Checks", this, false, new Disabler_Mode_ko("", this));
   private final BooleanValue wp = new BooleanValue("Verus Checks 2", this, false, new Disabler_Mode_kn("", this));
   private final BooleanValue wq = new BooleanValue("Vehicle Packets", this, false, new Disabler_Mode_km("", this));
   private final BooleanValue wr = new BooleanValue("Force Server Teleport", this, false, new Disabler_Mode_ki("", this));
   private final BooleanValue ws = new BooleanValue("Convert Moving Packets", this, false, new Disabler_Mode_jt("", this));
   public final BooleanValue wt = new BooleanValue("Vulcan Checks", this, false, new Disabler_Mode_kp("", this));
   private final BooleanValue wu = new BooleanValue("Cancel Sprint Packet", this, false, new Disabler_Mode_kh("", this));
   public final BooleanValue wv = new BooleanValue("Watchdog Fly", this, false, new Disabler_Mode_jw("", this));
   private final BooleanValue ww = new BooleanValue("OmniSprint", this, false, new Disabler_Mode_ke("", this));
   private final BooleanValue wx = new BooleanValue("UniversoCraft", this, false, new Disabler_Mode_kl("", this));
   private final BooleanValue wy = new BooleanValue("Cubecraft Bedrock", this, false, new Disabler_Mode_kb("", this));
   private final BooleanValue wz = new BooleanValue("Rise Balance Timer Abuse", this, false, new Disabler_Mode_kf("", this));
   private final BooleanValue wA = new BooleanValue("Cancel Transactions", this, false, new Disabler_Mode_kk("", this));
   private final BooleanValue wB = new BooleanValue("Watchdog Prediction", this, false, new Disabler_Mode_kq("", this));
   private final BooleanValue wC = new BooleanValue("Abilities", this, false, new Disabler_Mode_jr("", this));
   private final BooleanValue wD = new BooleanValue("Input", this, false, new Disabler_Mode_jz("", this));
   private final BooleanValue wE = new BooleanValue("Spectate", this, false, new Disabler_Mode_kg("", this));
   private final BooleanValue wF = new BooleanValue("Cancel Keep Alive", this, false, new Disabler_Mode_ka("", this));
   private final BooleanValue wG = new BooleanValue("No Rules", this, false, new Disabler_Mode_kd("", this));
   private final BooleanValue wH = new BooleanValue("MiniBlox", this, false, new Disabler_Mode_js("", this));
   private final BooleanValue wI = new BooleanValue("Grim Inventory Move", this, false, new Disabler_Mode_jx("", this));
   private final BooleanValue wJ = new BooleanValue("Grim Spectate", this, false, new Disabler_Mode_jy("", this));
   public final BooleanValue wK = new BooleanValue("Deprecated", this, false);
   private final BooleanValue wL = new BooleanValue("Experimental (Used for testing)", this, false, new Disabler_Mode_jw("", this));
   public final BooleanValue wM = new BooleanValue("Test", this, false, new Disabler_TestMode("Test", this));
   private final BooleanValue wN = new BooleanValue("Hypixel Slime (Deprecated)", this, false, new Disabler_Mode_jr("", this));
   private final BooleanValue wO = new BooleanValue("MMC Partial Reach (Deprecated)", this, false, new Disabler_Mode_kk("", this));
   private final BooleanValue wP = new BooleanValue("MMC Keep Sprint (Deprecated)", this, false, new Disabler_Mode_kh("", this));
   private final BooleanValue wQ = new BooleanValue("Dynamic PVP (Deprecated)", this, false, new Disabler_Mode_jv("", this));

   public boolean gE() {
      return this.isEnabled() && this.wI.xq();
   }

   public DisablerModule() {
      boolean var1 = false;

      for (Value var3 : this.getValues()) {
         if (var1) {
            var3.a(() -> !this.wK.xq());
         }

         if (var3.getName().equalsIgnoreCase("deprecated")) {
            var1 = true;
         }
      }
   }
}
