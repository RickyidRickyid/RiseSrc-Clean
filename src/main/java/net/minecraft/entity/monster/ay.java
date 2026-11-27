package net.minecraft.entity.monster;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

class ay implements Predicate<Entity> {
   public boolean C(Entity var1) {
      return var1 instanceof aw && !var1.isInvisible();
   }
}
