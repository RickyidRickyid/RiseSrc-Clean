package hackclient.rise;

@gm(
   aliases = {"module.combat.fences.name"},
   description = "module.combat.fences.description",
   category = Category.COMBAT
)
public final class FencesModule extends gj {
   @EventLink
   public final dk<Event_em> lL = var0 -> {
      aHu.bki.cvk = true;
      var0.h(-5.0);
   };

   @Override
   public void onDisable() {
      aHu.bki.cvk = false;
   }
}
