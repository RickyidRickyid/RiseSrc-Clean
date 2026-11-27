package hackclient.rise;

@gm(
   aliases = {"module.movement.nojumpdelay.name"},
   description = "module.movement.nojumpdelay.description",
   category = Category.MOVEMENT
)
public class NoJumpDelayModule extends gj {
   @EventLink
   public final dk<Event_ek> DO = var1 -> {
      ScaffoldModule var2 = this.e(ScaffoldModule.class);
      if (!var2.isEnabled() || !var2.aiJ.xq().getName().equals("Telly") || !aHu.aLB.ckO.RQ() || !var2.kN()) {
         aHu.bki.cyD = 0;
      }
   };
}
