package net.optifine.util;

import java.lang.reflect.Method;

class ad implements y {
   private boolean qY;

   ad(Method var1, Object var2) {
      this.eQC = var1;
      this.eQD = var2;
      this.qY = false;
   }

   @Override
   public long aKb() {
      if (this.qY) {
         return -1L;
      } else {
         try {
            return (Long)this.eQC.invoke(this.eQD);
         } catch (Throwable var2) {
            net.minecraft.src.a.warn(var2.getClass().getName() + ": " + var2.getMessage());
            this.qY = true;
            return -1L;
         }
      }
   }
}
