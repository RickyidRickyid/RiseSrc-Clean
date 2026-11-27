package hackclient.rise;

@gm(
   aliases = {"module.player.antisuffocate.name"},
   description = "module.player.antifsuffocate.description",
   category = Category.PLAYER
)
public class AntiSuffocateModule extends gj {
   private final BooleanValue adE = new BooleanValue("Swing", this, true);
   @EventLink
   public final dk<ej> adF = var1 -> {
      if (aHu.bki.UF()) {
         ahu.m(
            new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.dep, new net.minecraft.util.b(aHu.bki).arK(), net.minecraft.util.ao.dzH)
         );
         if (this.adE.xq()) {
            aHu.bki.swingItem();
         }
      }
   };
}
