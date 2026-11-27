package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

class bb implements Predicate<Entity> {
   bb(int var1, int var2) {
      this.crS = var1;
      this.crT = var2;
   }

   public boolean C(Entity var1) {
      int var2 = az.ee((int)Math.floor((double)var1.po));
      return this.crS > this.crT ? var2 >= this.crS || var2 <= this.crT : var2 >= this.crS && var2 <= this.crT;
   }
}
