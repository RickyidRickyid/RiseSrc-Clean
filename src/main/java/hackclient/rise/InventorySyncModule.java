package hackclient.rise;

@gm(
   aliases = {"module.player.inventorysync.name"},
   description = "module.player.inventorysync.description",
   category = Category.PLAYER
)
public class InventorySyncModule extends gj {
   public short afI;
   @EventLink
   public final dk<Event_fi> afJ = var1 -> {
      if (var1.ds() instanceof net.minecraft.network.play.server.bc var3) {
         net.minecraft.inventory.b var4 = aHu.bki.cLp;
         if (var3.getWindowId() == var4.cWb) {
            this.afI = var3.getActionNumber();
            if (this.afI > 0 && this.afI < var4.cWc) {
               var4.cWc = (short)(this.afI + 1);
            }
         }
      }
   };
}
