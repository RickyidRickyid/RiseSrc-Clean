package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

class bh implements Predicate<Entity> {
   bh(String var1, boolean var2) {
      this.csb = var1;
      this.csc = var2;
   }

   public boolean C(Entity var1) {
      if (!(var1 instanceof EntityLivingBase var2)) {
         return false;
      } else {
         net.minecraft.scoreboard.l var3 = var2.Wi();
         String var4 = var3 == null ? "" : var3.alc();
         return var4.equals(this.csb) != this.csc;
      }
   }
}
