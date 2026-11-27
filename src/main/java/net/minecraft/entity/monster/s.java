package net.minecraft.entity.monster;

import com.google.common.base.Predicate;

class s implements Predicate<net.minecraft.entity.player.e> {
   s(r var1) {
      this.cHS = var1;
   }

   public boolean i(net.minecraft.entity.player.e var1) {
      return this.cHS.U(var1) < 2500.0 && var1.cMp.amS();
   }
}
