package hackclient.rise;

@gm(
   aliases = {"module.movement.flight.name", "Fly"},
   description = "module.movement.flight.description",
   category = Category.MOVEMENT,
   keyBind = 33
)
public class FlightModule extends gj {
   private final BooleanModeValue Dp = new BooleanModeValue("Mode", this)
      .add(new Flight_VanillaMode("Vanilla", this))
      .add(new Flight_MatrixMode("Matrix", this))
      .add(new Flight_MatrixHighJumpMode("Matrix High Jump", this))
      .add(new Flight_MatrixDamageMode("Matrix Damage", this))
      .add(new Flight_Grim191181Mode("Grim 1.9-1.18.1", this))
      .add(new Flight_Grim2Mode("Grim 2", this))
      .add(new Flight_Grim3Mode("Grim 3", this))
      .add(new Flight_WatchdogPredictionMode("Watchdog Prediction", this))
      .add(new Flight_WatchdogPrediction2Mode("Watchdog Prediction 2", this))
      .add(new Flight_Watchdog2Mode("Watchdog 2", this))
      .add(new Flight_MiniBloxMode("MiniBlox", this))
      .add(new Flight_Vulcan2Mode("Vulcan 2", this))
      .add(new Flight_AirWalkMode("Air Walk", this))
      .add(new Flight_OldNCPMode("Old NCP", this))
      .add(new Flight_FuncraftMode("Funcraft", this))
      .add(new Flight_RewoundFlyMode("Rewound Fly", this))
      .add(new Flight_PredictionTestMode("Prediction Test", this))
      .add(new Flight_SkyCaveMode("SkyCave", this))
      .add(new Flight_LatestNCPMode("Latest NCP", this))
      .add(new Flight_VerusMode("Verus", this))
      .add(new Flight_BlockMode("Block", this))
      .add(new Flight_MMCMode("MMC", this))
      .add(new Flight_BufferAbuseMode("Buffer Abuse", this))
      .add(new Flight_ZoneCraftMode("Zone Craft", this))
      .add(new Flight_WatchdogPrediction2Mode("Slime NCP", this))
      .add(new Flight_AirJumpMode("Air Jump", this))
      .add(new Flight_CubeCraftMode("CubeCraft", this))
      .add(new Flight_MineLandMode("MineLand", this))
      .add(new Flight_VulcanDeprecatedMode("Vulcan (Deprecated)", this))
      .add(new Flight_BloxdMode("Bloxd", this))
      .add(new Flight_VerusDamageNewMode("Verus Damage New", this))
      .add(new Flight_WatchdogMode("Watchdog", this))
      .add(new Flight_WatchdogBoatMode("Watchdog Boat", this))
      .add(new Flight_DamageDeprecatedMode("Damage (Deprecated)", this))
      .add(new Flight_MMCFireballMode("MMC Fireball", this))
      .add(new Flight_VulcanDamageMode("Vulcan Damage", this))
      .add(new Flight_AirJumpMode("Spartan (Deprecated)", this))
      .add(new Flight_BufferAbuseMode("Vicnix (Deprecated)", this))
      .cr("Prediction Test");
   private final BooleanValue Dq = new BooleanValue("Disable on Teleport", this, false);
   private final BooleanValue Dr = new BooleanValue("View Bobbing", this, true);
   private final BooleanValue Ds = new BooleanValue("Fake Damage", this, false);
   private final BooleanValue Dt = new BooleanValue("Smooth Camera", this, false);
   private final BooleanValue Du = new BooleanValue("Visual Dragon", this, false);
   private net.minecraft.entity.boss.b Dv;
   private boolean zb;
   @EventLink
   public final dk<ej> Dw = var1 -> {
      if (this.Dr.xq()) {
         aHu.bki.aTt = 0.1F;
      }

      if (this.Dt.xq()) {
         cl.cn();
      }
   };
   @EventLink
   public final dk<Event_fu> Dx = var1 -> {
      if (this.Du.xq()) {
         if (this.Dv == null) {
            this.Dv = new net.minecraft.entity.boss.b(aHu.bkd);
            aHu.bkd.a(-1, this.Dv);
            a.a.x().b(this, this.Dv);
         }

         javax.vecmath.Vector3d var2 = new javax.vecmath.Vector3d(
            aHu.bki.cvC + (aHu.bki.gW - aHu.bki.cvC) * (double)aHu.bka.caw,
            aHu.bki.cvD + (aHu.bki.gX - aHu.bki.cvD) * (double)aHu.bka.caw,
            aHu.bki.cvE + (aHu.bki.gY - aHu.bki.cvE) * (double)aHu.bka.caw
         );
         this.Dv.a(var2.x, var2.y - 3.0, var2.z, aHu.bki.pn - 180.0F, aHu.bki.po);
      }
   };
   @EventLink
   public final dk<Event_er> Dy = var1 -> {
      if (var1.dd() == this.Dv) {
         var1.cF();
      }
   };
   @EventLink
   public final dk<Event_fe> Dz = var1 -> {
      if (this.Dq.xq()) {
         this.toggle();
      }
   };

   @Override
   public void onEnable() {
      if (this.Ds.xq() && aHu.bki.aUE > 1) {
         aiv.fakeDamage();
      }

      this.zb = false;
   }

   @Override
   public void onDisable() {
      if (this.Dv != null) {
         aHu.bkd.I(this.Dv);
         this.Dv = null;
      }

      aHu.bka.dDF = 1.0F;
   }
}
