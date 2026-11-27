package net.minecraft.command;

import com.google.common.collect.ComparisonChain;
import java.util.Comparator;
import net.minecraft.entity.Entity;

class bd implements Comparator<Entity> {
   bd(net.minecraft.util.b var1) {
      this.crV = var1;
   }

   public int b(Entity var1, Entity var2) {
      return ComparisonChain.start().compare(var1.aa(this.crV), var2.aa(this.crV)).result();
   }
}
