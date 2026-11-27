package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.network.play.client.aa;
import net.minecraft.network.play.client.z;

public class InventoryMove_CancelMode extends aks<InventoryMoveModule> {
   @EventLink
   public final dk<Event_fj> LW = var0 -> {
      Packet var1x = var0.ds();
      if (var1x instanceof z var2x && var2x.agT() == aa.dfh) {
         var0.cF();
      }

      if (var1x instanceof net.minecraft.network.play.client.n var3 && var3.agN() == net.minecraft.network.play.client.o.deL) {
         var0.cF();
      }

      if (var1x instanceof net.minecraft.network.play.client.q) {
         var0.cF();
      }
   };
   private final net.minecraft.client.settings.d[] LX = new net.minecraft.client.settings.d[]{aHu.aLB.ckK, aHu.aLB.ckM, aHu.aLB.ckN, aHu.aLB.ckL, aHu.aLB.ckO};
   @EventLink
   public final dk<Event_eo> LY = var0 -> {
   };
   @EventLink
   public final dk<Event_ek> LZ = var1x -> {
      if (!(aHu.bkp instanceof net.minecraft.client.gui.f) && aHu.bkp != this.v()) {
         for (net.minecraft.client.settings.d var5 : this.LX) {
            var5.az(net.minecraft.client.settings.a.a(var5));
         }
      }
   };

   public InventoryMove_CancelMode(String var1, InventoryMoveModule var2) {
      super(var1, var2);
   }
}
