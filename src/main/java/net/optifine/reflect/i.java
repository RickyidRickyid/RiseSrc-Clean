package net.optifine.reflect;

import java.lang.reflect.Constructor;

public class i {
   private h eqt = null;
   private Class[] ewo = null;
   private boolean ewn = false;
   private Constructor ewp = null;

   public i(h var1, Class[] var2) {
      this.eqt = var1;
      this.ewo = var2;
      Constructor var3 = this.aEo();
   }

   public Constructor aEo() {
      if (this.ewn) {
         return this.ewp;
      } else {
         this.ewn = true;
         Class var1 = this.eqt.aEl();
         if (var1 == null) {
            return null;
         } else {
            try {
               this.ewp = a(var1, this.ewo);
               if (this.ewp == null) {
                  net.minecraft.src.a.fQ("(Reflector) Constructor not present: " + var1.getName() + ", params: " + net.minecraft.src.a.c(this.ewo));
               }

               if (this.ewp != null) {
                  this.ewp.setAccessible(true);
               }
            } catch (Throwable var3) {
               var3.printStackTrace();
            }

            return this.ewp;
         }
      }
   }

   private static Constructor a(Class var0, Class[] var1) {
      Constructor[] var2 = var0.getDeclaredConstructors();

      for (int var3 = 0; var3 < var2.length; var3++) {
         Constructor var4 = var2[var3];
         Class[] var5 = var4.getParameterTypes();
         if (g.a(var1, var5)) {
            return var4;
         }
      }

      return null;
   }

   public boolean aEm() {
      return this.ewn ? this.ewp != null : this.aEo() != null;
   }

   public void aEp() {
      this.ewn = true;
      this.ewp = null;
   }
}
