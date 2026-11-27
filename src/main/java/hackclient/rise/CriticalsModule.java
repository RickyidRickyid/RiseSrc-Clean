package hackclient.rise;

@gm(
   aliases = {"module.combat.criticals.name"},
   description = "module.combat.criticals.description",
   category = Category.COMBAT
)
public final class CriticalsModule extends gj {
   private final BooleanModeValue lK = new BooleanModeValue("Mode", this)
      .add(new Criticals_PacketMode("Packet", this))
      .add(new Criticals_EditMode("Edit", this))
      .add(new Criticals_NoGroundMode("No Ground", this))
      .add(new Criticals_VulcanMode("Vulcan", this))
      .add(new Criticals_WatchdogMode("Watchdog", this))
      .add(new Criticals_VerusMode("Verus", this))
      .cr("Packet");
}
