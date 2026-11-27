package hackclient.rise;

import net.minecraft.network.play.client.ad;
import net.minecraft.network.play.client.ae;

@gm(
   aliases = {"Resource Pack Spoof"},
   description = "Allows you to pretend you loaded a resource pack a server requested",
   category = Category.MOVEMENT
)
public final class ResourcePackSpoofModule extends gj {
   @EventLink
   public final dk<Event_fi> Yn = var0 -> {
      if (var0.ds() instanceof net.minecraft.network.play.server.ce var1) {
         var0.cF();
         ahu.m(new ad(var1.getHash(), ae.dfm));
         ChatUtil.b("Spoofed resource pack from " + var1.getURL());
      }
   };
}
