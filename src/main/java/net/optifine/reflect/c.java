package net.optifine.reflect;

import java.lang.reflect.Field;

public class c implements f {
   private h eqt = null;
   private String equ = null;

   public c(h var1, String var2) {
      this.eqt = var1;
      this.equ = var2;
   }

   @Override
   public Field aEj() {
      Class var1 = this.eqt.aEl();
      if (var1 == null) {
         return null;
      } else {
         try {
            Field var2 = this.f(var1, this.equ);
            var2.setAccessible(true);
            return var2;
         } catch (NoSuchFieldException var3) {
            net.minecraft.src.a.co("(Reflector) Field not present: " + var1.getName() + "." + this.equ);
            return null;
         } catch (SecurityException var4) {
            var4.printStackTrace();
            return null;
         } catch (Throwable var5) {
            var5.printStackTrace();
            return null;
         }
      }
   }

   private Field f(Class var1, String var2) {
      Field[] var3 = var1.getDeclaredFields();

      for (int var4 = 0; var4 < var3.length; var4++) {
         Field var5 = var3[var4];
         if (var5.getName().equals(var2)) {
            return var5;
         }
      }

      if (var1 == Object.class) {
         throw new NoSuchFieldException(var2);
      } else {
         return this.f(var1.getSuperclass(), var2);
      }
   }
}
