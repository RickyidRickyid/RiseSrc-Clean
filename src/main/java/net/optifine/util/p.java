package net.optifine.util;

import java.util.List;

public class p implements q<Object> {
   private List<Object> efJ;
   private int Hq;
   private boolean eyI;

   @Override
   public void Y(List<Object> var1) {
      if (this.eyI) {
         throw new RuntimeException("Iterator still used, oldList: " + this.efJ + ", newList: " + var1);
      } else {
         this.efJ = var1;
         this.Hq = 0;
         this.eyI = var1 != null && this.Hq < var1.size();
      }
   }

   @Override
   public Object next() {
      if (!this.eyI) {
         return null;
      } else if (this.Hq <= this.efJ.size()) {
         try {
            Object var1 = this.efJ.get(this.Hq);
            this.Hq++;
            this.eyI = this.Hq < this.efJ.size();
            return var1;
         } catch (Exception var2) {
            this.Hq++;
            this.eyI = this.Hq < this.efJ.size();
            System.out.println("IteratorChache: 65");
            var2.printStackTrace();
            return null;
         }
      } else {
         return null;
      }
   }

   @Override
   public boolean hasNext() {
      if (!this.eyI) {
         o.a(this);
         return false;
      } else {
         return this.eyI;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException("remove");
   }
}
