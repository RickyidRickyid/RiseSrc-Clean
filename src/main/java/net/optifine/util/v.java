package net.optifine.util;

public class v<T> {
   private final T eQm;
   private v<T> eQn;
   v<T> eQo;
   t<T> eQp;

   public v(T var1) {
      this.eQm = (T)var1;
   }

   public T aJV() {
      return this.eQm;
   }

   public v<T> aJW() {
      return this.eQn;
   }

   public v<T> aJX() {
      return this.eQo;
   }

   void g(v<T> var1) {
      this.eQn = var1;
   }

   void h(v<T> var1) {
      this.eQo = var1;
   }

   void a(t<T> var1) {
      this.eQp = var1;
   }

   @Override
   public String toString() {
      return this.eQm + "";
   }
}
