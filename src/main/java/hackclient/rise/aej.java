package hackclient.rise;

import java.io.Serializable;
import java.util.Collection;
import java.util.LinkedList;
import lombok.Generated;

public class aej<T> extends LinkedList<T> implements Serializable {
   private int aHw;

   public aej(int var1) {
      this.aHw = var1;
   }

   public aej(Collection<? extends T> var1, int var2) {
      super(var1);
      this.aHw = var2;
   }

   @Override
   public boolean add(T var1) {
      if (this.size() >= this.sC()) {
         this.removeFirst();
      }

      return super.add(var1);
   }

   public boolean sA() {
      return this.size() >= this.sC();
   }

   public aej<T> sB() {
      aej var1 = new aej(this.aHw);

      for (int var2 = this.size() - 1; var2 >= 0; var2--) {
         var1.add(this.get(var2));
      }

      return var1;
   }

   @Generated
   public int sC() {
      return this.aHw;
   }

   @Generated
   public void aj(int var1) {
      this.aHw = var1;
   }
}
