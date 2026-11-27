package hackclient.rise;

@gm(
   aliases = {"module.player.antivoid.name"},
   description = "module.player.antivoid.description",
   category = Category.PLAYER
)
public class AntiVoidModule extends gj {
   private final BooleanModeValue adG = new BooleanModeValue("Mode", this)
      .add(new AntiVoid_PacketMode("Packet", this))
      .add(new AntiVoid_PositionMode("Position", this))
      .add(new AntiVoid_RewoundJumpMode("Rewound Jump", this))
      .add(new AntiVoid_VulcanMode("Vulcan", this))
      .add(new AntiVoid_CollisionMode("Collision", this))
      .add(new AntiVoid_WatchdogMode("Watchdog", this))
      .add(new AntiVoid_BlinkMode("Blink", this))
      .cr("Packet");
}
