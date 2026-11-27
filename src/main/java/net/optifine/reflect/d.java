package net.optifine.reflect;

import java.lang.reflect.Field;

public class d implements f {
   private h eqt = null;
   private Class eqv = null;
   private final int eqw;

   public d(h var1, Class var2) {
      this(var1, var2, 0);
   }

   public d(h var1, Class var2, int var3) {
      this.eqt = var1;
      this.eqv = var2;
      this.eqw = var3;
   }

   @Override
   public Field aEj() {
      Class var1 = this.eqt.aEl();
      if (var1 == null) {
         return null;
      } else {
         try {
            Field[] var2 = var1.getDeclaredFields();
            int var3 = 0;

            for (int var4 = 0; var4 < var2.length; var4++) {
               Field var5 = var2[var4];
               if (var5.getType() == this.eqv) {
                  if (var3 == this.eqw) {
                     var5.setAccessible(true);
                     return var5;
                  }

                  var3++;
               }
            }

            net.minecraft.src.a.co("(Reflector) Field not present: " + var1.getName() + ".(type: " + this.eqv + ", index: " + this.eqw + ")");
            return null;
         } catch (SecurityException var6) {
            var6.printStackTrace();
            return null;
         } catch (Throwable var7) {
            var7.printStackTrace();
            return null;
         }
      }
   }
}
