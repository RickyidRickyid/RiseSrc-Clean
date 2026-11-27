package net.minecraft.entity.passive;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

class g implements Predicate<Entity> {
   public boolean C(Entity var1) {
      return var1 instanceof f && ((f)var1).aaU();
   }
}
