package hackclient.rise;

public final class InventoryMove_GrimMode extends aks<InventoryMoveModule> {
   private final net.minecraft.client.settings.d[] Ma = new net.minecraft.client.settings.d[]{aHu.aLB.ckK, aHu.aLB.ckM, aHu.aLB.ckN, aHu.aLB.ckL, aHu.aLB.ckO};
   private final NumberValue Mb = new NumberValue("Manager Extra Sprint Ticks", this, 9, 0, 20, 1);
   @EventLink
   public final dk<Event_ek> Mc = var1x -> {
      if (aHu.bkp != null && !(aHu.bkp instanceof net.minecraft.client.gui.f) && aHu.bkp != this.v()) {
         for (net.minecraft.client.settings.d var5 : this.Ma) {
            var5.az(net.minecraft.client.settings.a.a(var5));
         }
      }
   };
   @EventLink
   public final dk<Event_eo> Md = var0 -> {
      if (aHu.bkp instanceof net.minecraft.client.gui.inventory.q || aHu.bkp instanceof net.minecraft.client.gui.inventory.h) {
         aHu.bki.setSprinting(false);
      }
   };

   public InventoryMove_GrimMode(String var1, InventoryMoveModule var2) {
      super(var1, var2);
   }

   public int hQ() {
      return this.Mb.xq().intValue();
   }
}
