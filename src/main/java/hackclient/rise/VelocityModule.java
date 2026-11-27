package hackclient.rise;

@gm(
   aliases = {"module.combat.velocity.name"},
   description = "module.combat.velocity.description",
   category = Category.COMBAT
)
public final class VelocityModule extends gj {
   public final BooleanModeValue qR = new BooleanModeValue("Mode", this)
      .add(new Velocity_StandardMode("Standard", this))
      .add(new Velocity_BufferAbuseMode("Buffer Abuse", this))
      .add(new Velocity_DelayMode("Delay", this))
      .add(new Velocity_LegitJumpResetMode("Legit/Jump Reset", this))
      .add(new Velocity_LegitJumpResetMode("Polar", this))
      .add(new Velocity_GroundMode("Ground", this))
      .add(new Velocity_IntaveMode("Intave", this))
      .add(new Velocity_MatrixMode("Matrix", this))
      .add(new Velocity_AACMode("AAC", this))
      .add(new Velocity_VulcanMode("Vulcan", this))
      .add(new Velocity_WatchdogDamageBoostFlyDisablerMode("Watchdog Damage Boost Fly Disabler", this))
      .add(new Velocity_TickMode("Tick", this))
      .add(new Velocity_BounceMode("Bounce", this))
      .add(new Velocity_KarhuMode("Karhu", this))
      .add(new Velocity_MMCMode("MMC", this))
      .add(new Velocity_UniversocraftMode("Universocraft", this))
      .add(new Velocity_GrimReduceMode("Grim Reduce", this))
      .add(new Velocity_GrimMode("Grim", this))
      .add(new Velocity_Grim2Mode("Grim 2", this))
      .add(new Velocity_WatchdogMode("Watchdog", this))
      .add(new Velocity_WatchdogPredictionMode("Watchdog Prediction", this))
      .add(new Velocity_WatchdogReduceMode("Watchdog Reduce", this))
      .add(new Velocity_GrimTestMode("Grim Test", this))
      .cr("Standard");
   public final BooleanValue qS = new BooleanValue("On Swing", this, false);
}
