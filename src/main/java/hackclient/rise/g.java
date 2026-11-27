package hackclient.rise;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.ad;
import net.minecraft.network.play.server.v;

@e(
   R = "AutoBlock",
   S = "A",
   description = "Unlikely sword blocking/unblocking"
)
public final class g extends d {
   public g(m var1) {
      super(var1);
   }

   @Override
   public void a(Packet<?> var1) {
      if (var1 instanceof ad var2 && var2.getEntityId() == this.R.Y().getEntityId() && var2.ahJ() != null) {
         int var3 = this.a(this.R.Y());
         int var4 = this.R.W();
         if (var3 != -1 && var4 > var3) {
            if (this.a(1.0) > 2.0) {
               this.J();
            }
         } else {
            this.b(0.1F);
         }
      }

      if (o.b(var1) && ((v)var1).cuU == this.R.Y().getEntityId() && !this.R.V()) {
         this.b(0.985F);
      }
   }

   private int a(net.minecraft.client.entity.b var1) {
      ItemStack var2 = var1.VW();
      if (var2 == null) {
         return -1;
      } else {
         Item var3 = var2.bP();
         if (var3 == Items.cSz) {
            return 4;
         } else {
            return !(var3 instanceof net.minecraft.item.cp)
                  && !(var3 instanceof net.minecraft.item.bg)
                  && (!(var3 instanceof net.minecraft.item.by) || net.minecraft.item.by.gb(var2.yP()))
               ? -1
               : 1;
         }
      }
   }
}
