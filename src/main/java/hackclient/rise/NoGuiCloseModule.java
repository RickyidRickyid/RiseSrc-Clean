package hackclient.rise;

@gm(
   aliases = {"module.other.noguiclose.name"},
   category = Category.PLAYER,
   description = "module.other.noguiclose.description"
)
public final class NoGuiCloseModule extends gj {
   private final BooleanValue XL = new BooleanValue("Chat Only", this, false);
   @EventLink
   public final dk<Event_fi> XM = var1 -> {
      var1.ds();
      if (var1.ds() instanceof net.minecraft.network.play.server.ay && (aHu.bkp instanceof net.minecraft.client.gui.f || !this.XL.xq())) {
         var1.cF();
      }
   };
}
