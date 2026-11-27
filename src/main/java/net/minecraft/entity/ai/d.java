package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

class d implements Predicate<Entity> {
   d(c var1) {
      this.cAj = var1;
   }

   public boolean C(Entity var1) {
      return var1.UE() && this.cAj.cAb.VH().am(var1);
   }
}
