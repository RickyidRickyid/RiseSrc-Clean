package net.minecraft.entity.passive;

import java.util.Random;
import net.minecraft.util.cw;

class ag extends cw<Integer, Integer> {
   public ag(int var1, int var2) {
      super(var1, var2);
   }

   public int e(Random var1) {
      return this.wU() >= this.wV() ? this.wU() : this.wU() + var1.nextInt(this.wV() - this.wU() + 1);
   }
}
