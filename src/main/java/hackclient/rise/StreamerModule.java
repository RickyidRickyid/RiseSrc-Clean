package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.util.s;

@gm(
   aliases = {"module.render.streamer.name"},
   description = "module.render.streamer.description",
   category = Category.RENDER
)
public final class StreamerModule extends gj {
   public final BooleanValue asU = new BooleanValue("Name", this, true);
   public final StringValue asV = new StringValue("Replacement", this, "You");
   @EventLink
   public final dk<Event_fi> asW = var1 -> {
      Packet var2 = var1.ds();
      if (var2 instanceof net.minecraft.network.play.server.c && this.asU.xq()) {
         net.minecraft.network.play.server.c var3 = (net.minecraft.network.play.server.c)var2;
         net.minecraft.util.ba var4 = var3.Ey();
         if (var4 instanceof s) {
            String var5 = var4.getFormattedText().replace(aHu.bki.IQ().getName(), this.asV.xq());
            s var6 = new s(var5);
            var3.l(var6);
         }

         var1.e(var3);
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<ft> asX = var1 -> {
      if (!this.asU.xq() || aHu.bki == null || aHu.BG() == null) {
         return;
      }

      String selfName = aHu.bki.IQ().getName();
      String replacement = this.asV.xq();
      if (selfName == null || selfName.length() < 3 || replacement == null || selfName.equals(replacement) || replacement.contains(selfName)) {
         return;
      }

      for (net.minecraft.client.network.o var3 : aHu.BG().IP()) {
         if (var3.IQ().getName().length() >= 3 && var3.yJ() != null) {
            // Only rewrite when the plain component text actually contains the player's name;
            // calling getFormattedText() unconditionally every frame appends '§r' infinitely and freezes Tab.
            String plain = var3.yJ().asc();
            if (plain != null && plain.contains(selfName)) {
               var3.g(new s(var3.yJ().getFormattedText().replace(selfName, replacement)));
            }
         }
      }
   };
}
