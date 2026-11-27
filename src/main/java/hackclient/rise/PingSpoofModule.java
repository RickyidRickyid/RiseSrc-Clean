package hackclient.rise;

@gm(
   aliases = {"module.combat.pingspoof.name"},
   description = "module.exploit.pingspoof.description",
   category = Category.EXPLOIT
)
public class PingSpoofModule extends gj {
   private final BoundsNumberValue xb = new BoundsNumberValue("Delay", this, 1000, 1500, 50, 30000, 1);
   private final BooleanValue xc = new BooleanValue("Delay Teleports", this, false);
   private final BooleanValue xd = new BooleanValue("Delay Velocity", this, false);
   private final BooleanValue xe = new BooleanValue("Delay Entity Movements", this, false);
   @EventLink
   public final dk<Event_ek> xf = var1 -> bm.a(
         (int)ahr.l((double)this.xb.xq().intValue(), (double)this.xb.xC().intValue()), true, this.xd.xq(), this.xc.xq(), this.xe.xq()
      );
}
