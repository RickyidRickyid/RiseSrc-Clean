package hackclient.rise;

@gm(
   aliases = {"module.player.fastuse.name"},
   description = "module.player.fastuse.description",
   category = Category.PLAYER
)
public class FastUseModule extends gj {
   private final NumberValue afF = new NumberValue("Speed", this, 1, 1, 24, 1);
   @EventLink
   public final dk<ej> afG = var1 -> {
      if (aHu.bki.isUsingItem()) {
         for (int var2 = 0; var2 <= this.afF.xq().intValue(); var2++) {
            ahu.m(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, aHu.bki.pn, aHu.bki.po, aHu.bki.aO));
         }
      }
   };
}
