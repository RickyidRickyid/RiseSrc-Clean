package hackclient.rise;

import java.util.Collection;

public class td<T> extends aej<T> implements Cloneable {
   public td(int var1) {
      super(var1);
   }

   public td(Collection<? extends T> var1, int var2) {
      super(var1, var2);
   }

   public td(td<? extends T> var1) {
      super(var1, var1.sC());
   }

   public T jN() {
      return this.getLast();
   }

   @Override
   public T get(int var1) {
      return super.get(this.size() - var1 - 1);
   }

   public td<T> jO() {
      return (td<T>)super.clone();
   }

   @Override
   public Object clone() {
      return this.jO();
   }
}
