package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

class be implements Predicate<Entity> {
   be(String var1, boolean var2) {
      this.crW = var1;
      this.crX = var2;
   }

   public boolean C(Entity var1) {
      return net.minecraft.entity.n.a(var1, this.crW) != this.crX;
   }
}
