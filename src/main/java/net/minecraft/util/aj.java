package net.minecraft.util;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

class aj implements Predicate<Entity> {
   public boolean C(Entity var1) {
      return var1.UE() && var1.cuY == null && var1.cva == null;
   }
}
