package net.minecraft.entity.boss;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.z;

class e implements Predicate<Entity> {
   public boolean C(Entity var1) {
      return var1 instanceof EntityLivingBase && ((EntityLivingBase)var1).WK() != z.czn;
   }
}
