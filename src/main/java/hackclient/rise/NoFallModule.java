package hackclient.rise;

@gm(
   aliases = {"module.player.nofall.name"},
   description = "module.player.nofall.description",
   category = Category.PLAYER
)
public class NoFallModule extends gj {
   private final BooleanModeValue ahY = new BooleanModeValue("Mode", this)
      .add(new NoFall_SpoofMode("Spoof", this))
      .add(new NoFall_FlagMode("Flag", this))
      .add(new NoFall_NoGroundMode("No Ground", this))
      .add(new NoFall_RoundMode("Round", this))
      .add(new NoFall_VulcanMode("Vulcan", this))
      .add(new NoFall_PacketMode("Packet", this))
      .add(new NoFall_GrimServer19Mode("Grim Server 1.9+", this))
      .add(new NoFall_ChunkLoadMode("Chunk Load", this))
      .add(new NoFall_HeypixelMode("Heypixel", this))
      .add(new NoFall_ClutchMode("Clutch", this))
      .add(new NoFall_MatrixMode("Matrix", this))
      .add(new NoFall_WatchdogPredictionMode("Watchdog Prediction", this))
      .add(new NoFall_WatchdogBlinkMode("Watchdog Blink", this))
      .add(new NoFall_WatchdogPacketMode("Watchdog Packet", this))
      .cr("Spoof");
}
