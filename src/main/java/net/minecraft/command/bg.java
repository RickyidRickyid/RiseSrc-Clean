package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

class bg implements Predicate<Entity> {
   bg(int var1) {
      this.csa = var1;
   }

   public boolean C(Entity var1) {
      return !(var1 instanceof net.minecraft.entity.player.e var2) ? false : var2.cMp.IR().axq() == this.csa;
   }
}
