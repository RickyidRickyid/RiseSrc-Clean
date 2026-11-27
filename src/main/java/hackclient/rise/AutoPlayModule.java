package hackclient.rise;

@gm(
   aliases = {"module.other.hypixelautoplay.name"},
   description = "module.other.hypixelautoplay.description",
   category = Category.PLAYER
)
public final class AutoPlayModule extends gj {
   private final BooleanModeValue Wg = new BooleanModeValue("Mode", this).add(new SubMode("Hypixel")).cr("Hypixel");
   @EventLink
   public final dk<Event_fi> Wh = var1 -> {
      if (var1.ds() instanceof net.minecraft.network.play.server.c var3 && this.Wg.xq().getName().equals("Hypixel")) {
         if (var3.isChat()) {
            return;
         }

         if (var3.Ey().getFormattedText().contains("play again?")) {
            for (net.minecraft.util.ba var5 : var3.Ey().asa()) {
               for (String var9 : var5.toString().split("'")) {
                  if (var9.startsWith("/play") && !var9.contains(".")) {
                     ChatUtil.i(var9);
                     cg.a("Auto Play", "Joined a new game", 7000);
                     break;
                  }
               }
            }
         }
      }
   };
}
