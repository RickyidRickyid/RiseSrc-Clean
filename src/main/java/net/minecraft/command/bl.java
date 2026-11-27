package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

class bl implements Predicate<Entity> {
   bl(int var1, int var2) {
      this.csl = var1;
      this.csm = var2;
   }

   public boolean C(Entity var1) {
      int var2 = az.ee((int)Math.floor((double)var1.pn));
      return this.csl > this.csm ? var2 >= this.csl || var2 <= this.csm : var2 >= this.csl && var2 <= this.csm;
   }
}
