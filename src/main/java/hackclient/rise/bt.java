package hackclient.rise;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.item.ItemStack;

public final class bt extends am {
   private static boolean fU;
   @EventLink(
      cH = 4
   )
   public final dk<Event_ek> fV = var1 -> {
      bu var10000 = this.d(bu.class);
      if (bu.bO() != null) {
         var10000 = this.d(bu.class);
         ItemStack var2 = bu.bO();
         fU = !d(var2).contains(var2.getDisplayName());
      } else {
         fU = false;
      }
   };

   public static boolean bM() {
      return fU;
   }

   public static boolean c(ItemStack var0) {
      if (var0 == null) {
         return false;
      } else {
         return var0 == aHu.bki.cLn.bO() ? bM() : !d(var0).contains(var0.getDisplayName());
      }
   }

   public static boolean a(ItemStack var0, boolean var1) {
      if (var0 == null) {
         return false;
      } else if (var0 == aHu.bki.cLn.bO()) {
         return bM();
      } else {
         return var1 ? !d(var0).contains(var0.getDisplayName()) : false;
      }
   }

   public static boolean h(int var0) {
      return c(aHu.bki.cLn.fi(var0));
   }

   public static boolean a(int var0, boolean var1) {
      return a(aHu.bki.cLn.fi(var0), var1);
   }

   public static String d(ItemStack var0) {
      String var1 = ("" + net.minecraft.util.cr.go(var0.yo() + ".name")).trim();
      String var2 = net.minecraft.entity.n.eF(var0.yP());
      if (var2 != null) {
         var1 = var1 + " " + net.minecraft.util.cr.go("entity." + var2 + ".name");
      }

      return var1;
   }
}
