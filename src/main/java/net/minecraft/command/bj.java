package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

class bj implements Predicate<Entity> {
   bj(String var1, boolean var2) {
      this.cse = var1;
      this.csf = var2;
   }

   public boolean C(Entity var1) {
      return var1.yH().equals(this.cse) != this.csf;
   }
}
