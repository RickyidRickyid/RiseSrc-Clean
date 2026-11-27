package net.minecraft.util;

import java.util.Iterator;

class e implements Iterable<g> {
   e(b var1, b var2) {
      this.dxq = var1;
      this.dxr = var2;
   }

   @Override
   public Iterator<g> iterator() {
      return new f(this);
   }
}
