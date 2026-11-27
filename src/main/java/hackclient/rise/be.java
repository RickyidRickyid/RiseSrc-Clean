package hackclient.rise;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.inventory.ak;
import net.minecraft.item.ItemStack;

public final class be extends am {
   private static boolean da;
   @EventLink(
      cH = 4
   )
   public final dk<ej> db = var1 -> {
      da = false;
      if (aHu.bkp instanceof net.minecraft.client.gui.inventory.h) {
         net.minecraft.inventory.b var2 = aHu.bki.cLq;
         int var3 = 0;
         int var4 = 0;
         int var5 = 0;

         for (ak var7 : var2.cWa) {
            if (var7.Hv() && var5++ <= 26) {
               ItemStack var8 = var7.lN();
               if (var8 != null) {
                  String var9 = var8.getDisplayName();
                  String var10 = this.b(var8);
                  String var11 = var9.toLowerCase().replace(" ", "");
                  String var12 = var10.toLowerCase().replace(" ", "");
                  if (var11.contains(var12)) {
                     var3 = (int)((double)var3 - 0.1);
                  } else {
                     var3++;
                  }

                  var4++;
               }
            }
         }

         da = (float)var3 / (float)var4 > 0.5F;
      }
   };

   public static boolean aY() {
      return da;
   }

   private String b(ItemStack var1) {
      String var2 = ("" + net.minecraft.util.cr.go(var1.yo() + ".name")).trim();
      String var3 = net.minecraft.entity.n.eF(var1.yP());
      if (var3 != null) {
         var2 = var2 + " " + net.minecraft.util.cr.go("entity." + var3 + ".name");
      }

      return var2;
   }
}
