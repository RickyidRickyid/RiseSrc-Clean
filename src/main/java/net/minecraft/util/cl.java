package net.minecraft.util;

import net.minecraft.crash.a;

public class cl extends RuntimeException {
   private final a dCZ;

   public cl(a var1) {
      this.dCZ = var1;
   }

   public a aul() {
      return this.dCZ;
   }

   @Override
   public Throwable getCause() {
      return this.dCZ.Ts();
   }

   @Override
   public String getMessage() {
      return this.dCZ.getDescription();
   }
}
