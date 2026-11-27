package net.minecraft.client.gui.achievement;

import com.google.common.collect.Lists;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.item.Item;
import net.minecraft.stats.l;
import net.minecraft.stats.n;

class h extends d {
   public h(c var1, net.minecraft.client.d var2) {
      super(var1, var2);
      this.bzc = var1;
      this.byT = Lists.newArrayList();

      for (l var4 : n.dsU) {
         boolean var5 = false;
         int var6 = Item.p(var4.aqi());
         if (var1.byO.c(var4) > 0) {
            var5 = true;
         } else if (n.dtV[var6] != null && var1.byO.c(n.dtV[var6]) > 0) {
            var5 = true;
         } else if (n.dtT[var6] != null && var1.byO.c(n.dtT[var6]) > 0) {
            var5 = true;
         }

         if (var5) {
            this.byT.add(var4);
         }
      }

      this.byU = new i(this, var1);
   }

   @Override
   protected void drawListHeader(int var1, int var2, Tessellator var3) {
      super.drawListHeader(var1, var2, var3);
      if (this.byS == 0) {
         this.bzc.f(var1 + 115 - 18 + 1, var2 + 1 + 1, 72, 18);
      } else {
         this.bzc.f(var1 + 115 - 18, var2 + 1, 72, 18);
      }

      if (this.byS == 1) {
         this.bzc.f(var1 + 165 - 18 + 1, var2 + 1 + 1, 18, 18);
      } else {
         this.bzc.f(var1 + 165 - 18, var2 + 1, 18, 18);
      }

      if (this.byS == 2) {
         this.bzc.f(var1 + 215 - 18 + 1, var2 + 1 + 1, 36, 18);
      } else {
         this.bzc.f(var1 + 215 - 18, var2 + 1, 36, 18);
      }
   }

   @Override
   protected void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6) {
      l var7 = this.cb(var1);
      Item var8 = var7.aqi();
      this.bzc.a(var2 + 40, var3, var8);
      int var9 = Item.p(var8);
      this.a(n.dtV[var9], var2 + 115, var3, var1 % 2 == 0);
      this.a(n.dtT[var9], var2 + 165, var3, var1 % 2 == 0);
      this.a(var7, var2 + 215, var3, var1 % 2 == 0);
   }

   @Override
   protected String cc(int var1) {
      return var1 == 1 ? "stat.crafted" : (var1 == 2 ? "stat.used" : "stat.depleted");
   }
}
