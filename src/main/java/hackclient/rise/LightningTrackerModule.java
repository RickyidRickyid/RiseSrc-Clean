package hackclient.rise;

@gm(
   aliases = {"module.combat.lightningtracker.name"},
   description = "module.exploit.lightningtracker.description",
   category = Category.EXPLOIT
)
public class LightningTrackerModule extends gj {
   @EventLink
   public final dk<Event_fi> wZ = var0 -> {
      if (var0.ds() instanceof net.minecraft.network.play.server.aw var2) {
         int var3 = (int)((float)Math.round((double)var2.aij() / 32.0 * 100.0) / 100.0F);
         int var4 = (int)((float)Math.round((double)var2.aik() / 32.0 * 100.0) / 100.0F);
         int var5 = (int)((float)Math.round((double)var2.ail() / 32.0 * 100.0) / 100.0F);
         if (var2.aim() == 1) {
            ChatUtil.b(
               "Lightning struck at "
                  + var3
                  + ", "
                  + var4
                  + ", "
                  + var5
                  + " ("
                  + (int)aHu.bki.getDistance((double)var3, (double)var4, (double)var5)
                  + " blocks away)"
            );
         }
      }
   };
}
