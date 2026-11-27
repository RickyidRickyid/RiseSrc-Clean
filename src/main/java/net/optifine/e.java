package net.optifine;

import java.util.Iterator;

class e implements Iterable {
   e(net.minecraft.util.b var1, net.minecraft.util.b var2) {
      this.dYQ = var1;
      this.dYR = var2;
   }

   @Override
   public Iterator iterator() {
      return new f(this);
   }
}
