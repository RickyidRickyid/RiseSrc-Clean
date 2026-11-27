package hackclient.rise;

import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.ad;

@e(
   R = "AutoBlock",
   S = "B",
   description = "Impossible 'Sprinting' and 'Use-Item' status combination."
)
public final class h extends d {
   public h(m var1) {
      super(var1);
   }

   @Override
   public void a(Packet<?> var1) {
      if (var1 instanceof ad var2
         && var2.getEntityId() == this.R.Y().getEntityId()
         && var2.ahJ() != null
         && this.R.W() > 1
         && this.R.isUsingItem()
         && this.R.isSprinting()) {
         net.minecraft.client.entity.b var3 = this.R.Y();
         ItemStack var4 = var3.VW();
         if (var4 != null && var4.bP() instanceof net.minecraft.item.cp) {
            double var5 = this.a(1.0);
            if (var5 >= 4.0) {
               this.J();
               this.M();
            }
         }
      }
   }
}
