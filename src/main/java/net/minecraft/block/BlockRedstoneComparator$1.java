package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.util.ao;

class BlockRedstoneComparator$1 implements Predicate<Entity> {
   BlockRedstoneComparator$1(BlockRedstoneComparator var1, ao var2) {
      this.bcZ = var2;
   }

   public boolean C(Entity var1) {
      return var1 != null && var1.Vc() == this.bcZ;
   }
}
