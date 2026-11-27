package net.minecraft.util;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

class ak implements Predicate<Entity> {
   public boolean C(Entity var1) {
      return var1 instanceof net.minecraft.inventory.ab && var1.UE();
   }
}
