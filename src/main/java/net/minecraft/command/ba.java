package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

class ba implements Predicate<Entity> {
   public boolean C(Entity var1) {
      return var1 instanceof EntityPlayer;
   }
}
