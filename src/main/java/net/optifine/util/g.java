package net.optifine.util;

import java.util.ArrayList;

public class g {
   private ArrayList ePW = null;
   private int ePX = 0;
   private float ePY = 1.0F;
   private int ePZ = 0;

   public g() {
      this(10, 0.75F);
   }

   public g(int var1) {
      this(var1, 0.75F);
   }

   public g(int var1, float var2) {
      this.ePW = new ArrayList(var1);
      this.ePX = var1;
      this.ePY = var2;
   }

   public void d(int var1, Object var2) {
      if (var2 != null) {
         this.ePZ++;
      }

      this.ePW.add(var1, var2);
   }

   public boolean add(Object var1) {
      if (var1 != null) {
         this.ePZ++;
      }

      return this.ePW.add(var1);
   }

   public Object e(int var1, Object var2) {
      Object var3 = this.ePW.set(var1, var2);
      if (var2 != var3) {
         if (var3 == null) {
            this.ePZ++;
         }

         if (var2 == null) {
            this.ePZ--;
         }
      }

      return var3;
   }

   public Object ku(int var1) {
      Object var2 = this.ePW.remove(var1);
      if (var2 != null) {
         this.ePZ--;
      }

      return var2;
   }

   public void clear() {
      this.ePW.clear();
      this.ePZ = 0;
   }

   public void aJL() {
      if (this.ePZ <= 0 && this.ePW.size() <= 0) {
         this.clear();
      } else if (this.ePW.size() > this.ePX) {
         float var1 = (float)this.ePZ * 1.0F / (float)this.ePW.size();
         if (var1 <= this.ePY) {
            int var2 = 0;

            for (int var3 = 0; var3 < this.ePW.size(); var3++) {
               Object var4 = this.ePW.get(var3);
               if (var4 != null) {
                  if (var3 != var2) {
                     this.ePW.set(var2, var4);
                  }

                  var2++;
               }
            }

            if (this.ePW.size() > var2) {
               this.ePW.subList(var2, this.ePW.size()).clear();
            }
         }
      }
   }

   public boolean contains(Object var1) {
      return this.ePW.contains(var1);
   }

   public Object get(int var1) {
      return this.ePW.get(var1);
   }

   public boolean isEmpty() {
      return this.ePW.isEmpty();
   }

   public int size() {
      return this.ePW.size();
   }

   public int aJM() {
      return this.ePZ;
   }
}
