package net.optifine.util;

import java.util.Iterator;

class u implements Iterator<v<T>> {
   v<T> exB;

   u(t var1) {
      this.eQl = var1;
      this.exB = this.eQl.aJS();
   }

   @Override
   public boolean hasNext() {
      return this.exB != null;
   }

   public v<T> aJU() {
      v var1 = this.exB;
      if (this.exB != null) {
         this.exB = this.exB.eQo;
      }

      return var1;
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException("remove");
   }
}
