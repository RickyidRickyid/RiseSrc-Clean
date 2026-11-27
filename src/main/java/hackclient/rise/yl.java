package hackclient.rise;

import lombok.Generated;
import net.minecraft.item.ItemStack;

public final class yl implements aeh {
   public static ym t(ItemStack var0) {
      net.minecraft.item.bg var1 = (net.minecraft.item.bg)var0.bP();
      int var2 = var1 != null ? var1.aE(var0) : 0;
      float var3 = var1 != null ? var1.aF(var0) : 0.0F;
      return new ym(var2, var3);
   }

   public static boolean u(ItemStack var0) {
      if (!(var0.bP() instanceof net.minecraft.item.bg)) {
         return false;
      } else {
         net.minecraft.item.bg var1 = (net.minecraft.item.bg)var0.bP();
         return var1.ar(var0) != null ? net.minecraft.potion.a.djJ[var1.aeH()].ajL() : false;
      }
   }

   @Generated
   private yl() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
