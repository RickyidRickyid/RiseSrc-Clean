package net.minecraft.command;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

class bk implements Predicate<Entity> {
   bk(net.minecraft.util.b var1, int var2, int var3, int var4, int var5) {
      this.csg = var1;
      this.csh = var2;
      this.csi = var3;
      this.csj = var4;
      this.csk = var5;
   }

   public boolean C(Entity var1) {
      int var2 = (int)var1.ab(this.csg);
      return (this.csh < 0 || var2 >= this.csi) && (this.csj < 0 || var2 <= this.csk);
   }
}
