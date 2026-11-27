package net.minecraft.util;

import java.util.Iterator;

class c implements Iterable<b> {
   c(b var1, b var2) {
      this.dxm = var1;
      this.dxn = var2;
   }

   @Override
   public Iterator<b> iterator() {
      return new d(this);
   }
}
