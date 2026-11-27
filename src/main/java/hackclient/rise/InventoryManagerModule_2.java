package hackclient.rise;

import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ai;
import net.minecraft.item.y;

@gm(
   aliases = {"module.player.manager.name", "Manager"},
   description = "module.player.manager.description",
   category = Category.PLAYER
)
public final class InventoryManagerModule_2 extends gj {
   @EventLink
   public final dk<Event_ek> ahz = var0 -> {
      net.minecraft.inventory.b var1 = aHu.bki.cLp;
      if (aHu.bkp instanceof net.minecraft.client.gui.inventory.q && aHu.bki.cLq == var1) {
         int var2 = -1;
         int var3 = -1;
         ArrayList<Integer> var4 = new ArrayList<>();
         int[] var5 = new int[3];
         int[] var6 = new int[4];
         Arrays.fill(var6, -1);
         Arrays.fill(var5, -1);

         for (int var7 = 5; var7 < 45; var7++) {
            ItemStack var8 = var1.fM(var7).lN();
            if (var8 != null && var8.bP() != null) {
               if (var8.bP() instanceof net.minecraft.item.cp) {
                  if (ais.b(var8, var1)) {
                     var2 = var7;
                  }
               } else if (var8.bP() instanceof ai) {
                  if (ais.c(var8, var1)) {
                     var3 = var7;
                  }
               } else {
                  Item var11 = var8.bP();
                  if (var11 instanceof net.minecraft.item.cq) {
                     net.minecraft.item.cq var9 = (net.minecraft.item.cq)var11;
                     int var22 = ais.d(var9);
                     if (ais.b(var8, var1, var22)) {
                        var5[var22] = var7;
                     }
                  } else {
                     var11 = var8.bP();
                     if (var11 instanceof y) {
                        y var10 = (y)var11;
                        if (ais.a(var8, var1, var10.cYX)) {
                           var6[var10.cYX] = var7;
                        }
                     }
                  }
               }

               if (!ais.a(var8, var1)) {
                  var4.add(var7);
               }
            }
         }

         boolean var15 = true;

         for (int var14 = 0; var14 < var6.length; var14++) {
            int var16 = var6[var14];
            int var19 = var14 + 5;
            if (var16 != -1 && var16 != var19 && var1.fM(var19).lN() == null && var15) {
               aiq.a(aHu, var1.cWb, var16, 0, air.aRU);
               return;
            }
         }

         for (int var20 : var4) {
            if (var15) {
               aiq.a(aHu, var1.cWb, var20, 1, air.aRX);
               return;
            }
         }

         int var18 = 36;
         if (var2 != -1) {
            if (var2 != var18 && var15) {
               aiq.a(aHu, var1.cWb, var2, var18 - 36, air.aRV);
               return;
            }

            var18++;
         }

         if (var3 != -1) {
            if (var3 != var18 && var15) {
               aiq.a(aHu, var1.cWb, var3, var18 - 36, air.aRV);
               return;
            }

            var18++;
         }

         for (int var13 : var5) {
            if (var13 != -1) {
               if (var13 != var18 && var15) {
                  aiq.a(aHu, var1.cWb, var13, var18 - 36, air.aRV);
                  return;
               }

               var18++;
            }
         }
      }
   };
}
