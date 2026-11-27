package net.optifine.util;

import java.util.Iterator;

public class t<T> {
   private v<T> eQj;
   private v<T> eQk;
   private int apW;

   public void a(v<T> var1) {
      this.e(var1);
      if (this.isEmpty()) {
         this.eQj = var1;
         this.eQk = var1;
      } else {
         v var2 = this.eQj;
         var1.h(var2);
         var2.g(var1);
         this.eQj = var1;
      }

      var1.a(this);
      this.apW++;
   }

   public void b(v<T> var1) {
      this.e(var1);
      if (this.isEmpty()) {
         this.eQj = var1;
         this.eQk = var1;
      } else {
         v var2 = this.eQk;
         var1.g(var2);
         var2.h(var1);
         this.eQk = var1;
      }

      var1.a(this);
      this.apW++;
   }

   public void a(v<T> var1, v<T> var2) {
      if (var1 == null) {
         this.a(var2);
      } else if (var1 == this.eQk) {
         this.b(var2);
      } else {
         this.d(var1);
         this.e(var2);
         v var3 = var1.aJX();
         var1.h(var2);
         var2.g(var1);
         var3.g(var2);
         var2.h(var3);
         var2.a(this);
         this.apW++;
      }
   }

   public v<T> c(v<T> var1) {
      this.d(var1);
      v var2 = var1.aJW();
      v var3 = var1.aJX();
      if (var2 != null) {
         var2.h(var3);
      } else {
         this.eQj = var3;
      }

      if (var3 != null) {
         var3.g(var2);
      } else {
         this.eQk = var2;
      }

      var1.g(null);
      var1.h(null);
      var1.a(null);
      this.apW--;
      return var1;
   }

   public void b(v<T> var1, v<T> var2) {
      this.c(var2);
      this.a(var1, var2);
   }

   public boolean a(v<T> var1, v<T> var2, v<T> var3) {
      this.d(var2);
      if (var3 != null) {
         this.d(var3);
      }

      v var4;
      for (var4 = var2; var4 != null && var4 != var3; var4 = var4.aJX()) {
         if (var4 == var1) {
            return true;
         }
      }

      if (var4 != var3) {
         throw new IllegalArgumentException("Sublist is not linked, from: " + var2 + ", to: " + var3);
      } else {
         return false;
      }
   }

   private void d(v<T> var1) {
      if (var1.eQp != this) {
         throw new IllegalArgumentException("Node has different parent, node: " + var1 + ", parent: " + var1.eQp + ", this: " + this);
      }
   }

   private void e(v<T> var1) {
      if (var1.eQp != null) {
         throw new IllegalArgumentException("Node has different parent, node: " + var1 + ", parent: " + var1.eQp + ", this: " + this);
      }
   }

   public boolean f(v<T> var1) {
      return var1.eQp == this;
   }

   public Iterator<v<T>> iterator() {
      return new u(this);
   }

   public v<T> aJS() {
      return this.eQj;
   }

   public v<T> aJT() {
      return this.eQk;
   }

   public int getSize() {
      return this.apW;
   }

   public boolean isEmpty() {
      return this.apW <= 0;
   }

   @Override
   public String toString() {
      StringBuffer var1 = new StringBuffer();

      for (v var3 : this) {
         if (var1.length() > 0) {
            var1.append(", ");
         }

         var1.append(var3.aJV());
      }

      return this.apW + " [" + var1 + "]";
   }
}
