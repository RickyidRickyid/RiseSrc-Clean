package net.optifine.util;

import java.lang.reflect.Array;
import java.util.ArrayDeque;

public class a {
   private Class ePJ = null;
   private int bRc = 0;
   private final ArrayDeque ePK = new ArrayDeque();

   public a(Class var1, int var2) {
      this.ePJ = var1;
      this.bRc = var2;
   }

   public synchronized Object kr(int var1) {
      Object var2 = this.ePK.pollLast();
      if (var2 == null || Array.getLength(var2) < var1) {
         var2 = Array.newInstance(this.ePJ, var1);
      }

      return var2;
   }

   public synchronized void G(Object var1) {
      if (var1 != null) {
         Class var2 = var1.getClass();
         if (var2.getComponentType() != this.ePJ) {
            throw new IllegalArgumentException("Wrong component type");
         }

         if (this.ePK.size() < this.bRc) {
            this.ePK.add(var1);
         }
      }
   }
}
