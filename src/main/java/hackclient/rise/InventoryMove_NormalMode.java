package hackclient.rise;

public final class InventoryMove_NormalMode extends aks<InventoryMoveModule> {
   private final net.minecraft.client.settings.d[] Mh = new net.minecraft.client.settings.d[]{aHu.aLB.ckK, aHu.aLB.ckM, aHu.aLB.ckN, aHu.aLB.ckL, aHu.aLB.ckO};
   @EventLink
   private final dk<Event_ek> Mi = var1x -> {
      if (aHu.bkp != null && !(aHu.bkp instanceof net.minecraft.client.gui.f) && aHu.bkp != this.v()) {
         for (net.minecraft.client.settings.d var5 : this.Mh) {
            var5.az(net.minecraft.client.settings.a.a(var5));
         }
      }
   };

   public InventoryMove_NormalMode(String var1, InventoryMoveModule var2) {
      super(var1, var2);
   }
}
