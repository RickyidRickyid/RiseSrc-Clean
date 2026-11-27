package hackclient.rise;

public final class InventoryMove_Grim2Mode extends aks<InventoryMoveModule> {
   private final net.minecraft.client.settings.d[] Me = new net.minecraft.client.settings.d[]{aHu.aLB.ckK, aHu.aLB.ckM, aHu.aLB.ckN, aHu.aLB.ckL, aHu.aLB.ckO};
   @EventLink
   public final dk<Event_eo> Mf = var0 -> {
      if (aHu.bkp instanceof net.minecraft.client.gui.inventory.q || aHu.bkp instanceof net.minecraft.client.gui.inventory.h) {
         aHu.bki.setSprinting(false);
      }
   };
   @EventLink
   private final dk<Event_ek> Mg = var1x -> {
      if (aHu.bkp != null && !(aHu.bkp instanceof net.minecraft.client.gui.f) && aHu.bkp != this.v()) {
         for (net.minecraft.client.settings.d var5 : this.Me) {
            var5.az(net.minecraft.client.settings.a.a(var5));
         }
      }
   };

   public InventoryMove_Grim2Mode(String var1, InventoryMoveModule var2) {
      super(var1, var2);
   }
}
