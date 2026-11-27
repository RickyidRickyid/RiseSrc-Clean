package net.optifine.reflect;

import java.lang.reflect.Method;
import java.util.ArrayList;

public class m {
   private h eqt = null;
   private String ewz = null;
   private Class[] ewA = null;
   private boolean ewn = false;
   private Method ewB = null;

   public m(h var1, String var2) {
      this(var1, var2, null, false);
   }

   public m(h var1, String var2, Class[] var3) {
      this(var1, var2, var3, false);
   }

   public m(h var1, String var2, Class[] var3, boolean var4) {
      this.eqt = var1;
      this.ewz = var2;
      this.ewA = var3;
      if (!var4) {
         Method var5 = this.aEu();
      }
   }

   public Method aEu() {
      if (this.ewn) {
         return this.ewB;
      } else {
         this.ewn = true;
         Class var1 = this.eqt.aEl();
         if (var1 == null) {
            return null;
         } else {
            try {
               if (this.ewA == null) {
                  Method[] var2 = g(var1, this.ewz);
                  if (var2.length <= 0) {
                     net.minecraft.src.a.co("(Reflector) Method not present: " + var1.getName() + "." + this.ewz);
                     return null;
                  }

                  if (var2.length > 1) {
                     net.minecraft.src.a.warn("(Reflector) More than one method found: " + var1.getName() + "." + this.ewz);

                     for (int var3 = 0; var3 < var2.length; var3++) {
                        Method var4 = var2[var3];
                        net.minecraft.src.a.warn("(Reflector)  - " + var4);
                     }

                     return null;
                  }

                  this.ewB = var2[0];
               } else {
                  this.ewB = a(var1, this.ewz, this.ewA);
               }

               if (this.ewB == null) {
                  net.minecraft.src.a.co("(Reflector) Method not present: " + var1.getName() + "." + this.ewz);
                  return null;
               } else {
                  this.ewB.setAccessible(true);
                  return this.ewB;
               }
            } catch (Throwable var5) {
               var5.printStackTrace();
               return null;
            }
         }
      }
   }

   public boolean aEm() {
      return this.ewn ? this.ewB != null : this.aEu() != null;
   }

   public Class aEv() {
      Method var1 = this.aEu();
      return var1 == null ? null : var1.getReturnType();
   }

   public void aEp() {
      this.ewn = true;
      this.ewB = null;
   }

   public static Method a(Class var0, String var1, Class[] var2) {
      Method[] var3 = var0.getDeclaredMethods();

      for (int var4 = 0; var4 < var3.length; var4++) {
         Method var5 = var3[var4];
         if (var5.getName().equals(var1)) {
            Class[] var6 = var5.getParameterTypes();
            if (g.a(var2, var6)) {
               return var5;
            }
         }
      }

      return null;
   }

   public static Method[] g(Class var0, String var1) {
      ArrayList var2 = new ArrayList();
      Method[] var3 = var0.getDeclaredMethods();

      for (int var4 = 0; var4 < var3.length; var4++) {
         Method var5 = var3[var4];
         if (var5.getName().equals(var1)) {
            var2.add(var5);
         }
      }

      return var2.toArray(new Method[var2.size()]);
   }
}
