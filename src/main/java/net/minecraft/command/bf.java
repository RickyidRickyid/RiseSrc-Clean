package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

class bf implements Predicate<Entity> {
   bf(int var1, int var2) {
      this.crY = var1;
      this.crZ = var2;
   }

   public boolean C(Entity var1) {
      return !(var1 instanceof net.minecraft.entity.player.e var2)
         ? false
         : (this.crY <= -1 || var2.cLK >= this.crY) && (this.crZ <= -1 || var2.cLK <= this.crZ);
   }
}
