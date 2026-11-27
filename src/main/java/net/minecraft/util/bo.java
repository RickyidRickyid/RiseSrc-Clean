package net.minecraft.util;

public abstract class bo<T> {
   private T aUW;
   private boolean dBS = false;

   public T xq() {
      if (!this.dBS) {
         this.dBS = true;
         this.aUW = this.afY();
      }

      return this.aUW;
   }

   protected abstract T afY();
}
