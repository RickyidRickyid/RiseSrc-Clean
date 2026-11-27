package net.minecraft.command.server;

import com.google.common.base.Predicate;

class b implements Predicate<net.minecraft.stats.a> {
   b(a var1, net.minecraft.entity.player.e var2, net.minecraft.stats.f var3) {
      this.csn = var2;
      this.cso = var3;
   }

   public boolean c(net.minecraft.stats.a var1) {
      return this.csn.adh().d(var1) && var1 != this.cso;
   }
}
