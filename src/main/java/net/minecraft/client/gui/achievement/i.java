package net.minecraft.client.gui.achievement;

import java.util.Comparator;
import net.minecraft.item.Item;
import net.minecraft.stats.l;
import net.minecraft.stats.n;

class i implements Comparator<l> {
   i(h var1, c var2) {
      this.bze = var1;
      this.bzd = var2;
   }

   public int a(l var1, l var2) {
      int var3 = Item.p(var1.aqi());
      int var4 = Item.p(var2.aqi());
      net.minecraft.stats.f var5 = null;
      net.minecraft.stats.f var6 = null;
      if (this.bze.byV == 0) {
         var5 = n.dtV[var3];
         var6 = n.dtV[var4];
      } else if (this.bze.byV == 1) {
         var5 = n.dtT[var3];
         var6 = n.dtT[var4];
      } else if (this.bze.byV == 2) {
         var5 = n.dtU[var3];
         var6 = n.dtU[var4];
      }

      if (var5 != null || var6 != null) {
         if (var5 == null) {
            return 1;
         }

         if (var6 == null) {
            return -1;
         }

         int var7 = this.bze.bzc.byO.c(var5);
         int var8 = this.bze.bzc.byO.c(var6);
         if (var7 != var8) {
            return (var7 - var8) * this.bze.byW;
         }
      }

      return var3 - var4;
   }
}
