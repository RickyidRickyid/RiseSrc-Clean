package net.minecraft.entity.passive;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

class aj implements Predicate<Entity> {
   aj(ai var1) {
   }

   public boolean C(Entity var1) {
      return var1 instanceof u || var1 instanceof l;
   }
}
