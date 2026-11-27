package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;

class bc implements Predicate<Entity> {
   bc(AxisAlignedBB var1) {
      this.crU = var1;
   }

   public boolean C(Entity var1) {
      return var1.gW >= this.crU.dwX
         && var1.gX >= this.crU.dwY
         && var1.gY >= this.crU.dwZ
         && var1.gW < this.crU.dxa
         && var1.gX < this.crU.dxb
         && var1.gY < this.crU.dxc;
   }
}
