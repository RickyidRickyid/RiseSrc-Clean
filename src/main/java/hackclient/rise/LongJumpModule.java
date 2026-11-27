package hackclient.rise;

@gm(
   aliases = {"module.movement.longjump.name"},
   description = "module.movement.longjump.description",
   category = Category.MOVEMENT
)
public class LongJumpModule extends gj {
   public final BooleanModeValue DF = new BooleanModeValue("Mode", this)
      .add(new LongJump_VanillaMode("Vanilla", this))
      .add(new LongJump_Matrix2Mode("Matrix 2", this))
      .add(new LongJump_NCPMode("NCP", this))
      .add(new LongJump_VulcanMode("Vulcan", this))
      .add(new LongJump_WatchdogWater118Mode("Watchdog Water 1.18+", this))
      .add(new LongJump_Watchdog2Mode("Watchdog 2", this))
      .add(new LongJump_FireBallMode("Fire Ball", this))
      .add(new LongJump_WatchdogMode("Watchdog", this))
      .add(new LongJump_WatchdogGlideMode("Watchdog Glide", this))
      .add(new LongJump_WatchdogFireBallMode("Watchdog Fire Ball", this))
      .add(new LongJump_WatchdogFireBall2Mode("Watchdog Fire Ball 2", this))
      .add(new LongJump_GrimMode("Grim", this))
      .add(new LongJump_BloxdMode("Bloxd", this))
      .add(new LongJump_Vulcan2Mode("Vulcan 2", this))
      .cr("Vanilla");
   public final BooleanValue DG = new BooleanValue("Auto Disable", this, true);
   private final BooleanValue DH = new BooleanValue("Fake Damage", this, false);
   private boolean DI;
   @EventLink
   public final dk<ej> DJ = var1 -> {
      if (this.DG.xq() && this.DI && aHu.bki.aO && !this.DF.xq().getName().equals("Watchdog") && !this.DF.xq().getName().equals("Watchdog 2")) {
         this.toggle();
      }

      this.DI = !aHu.bki.aO && !bk.bd();
   };

   @Override
   public void onEnable() {
      if (this.DH.xq() && aHu.bki.aUE > 1) {
         aiv.fakeDamage();
      }
   }

   @Override
   public void onDisable() {
      aHu.bka.dDF = 1.0F;
      this.DI = false;
   }
}
