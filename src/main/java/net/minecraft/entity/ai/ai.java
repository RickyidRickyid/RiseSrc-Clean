package net.minecraft.entity.ai;

import java.util.Comparator;
import net.minecraft.entity.Entity;

public class ai implements Comparator<Entity> {
   private final Entity cCr;

   public ai(Entity var1) {
      this.cCr = var1;
   }

   public int b(Entity var1, Entity var2) {
      double var3 = this.cCr.U(var1);
      double var5 = this.cCr.U(var2);
      return var3 < var5 ? -1 : (var3 > var5 ? 1 : 0);
   }
}
