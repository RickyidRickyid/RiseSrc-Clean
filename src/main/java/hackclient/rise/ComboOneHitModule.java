package hackclient.rise;

@gm(
   aliases = {"module.combat.comboonehit.name", "Insta Kill", "Instant Kill"},
   description = "module.combat.comboonehit.description",
   category = Category.COMBAT
)
public final class ComboOneHitModule extends gj {
   public final NumberValue lI = new NumberValue("Attack Packets", this, 50, 1, 1000, 1);
   @EventLink
   public final dk<Event_er> lJ = var1 -> {
      for (int var2 = 0; var2 < this.lI.xq().intValue(); var2++) {
         ahu.m(new net.minecraft.network.play.client.c(var1.dd(), net.minecraft.network.play.client.d.dek));
      }
   };
}
