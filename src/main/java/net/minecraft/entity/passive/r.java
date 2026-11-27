package net.minecraft.entity.passive;

import net.minecraft.entity.ai.bg;

public class r extends bg {
   private final l cKj;
   private boolean cKk = false;

   public r(l var1, l var2) {
      super(var2);
      this.cKj = var2;
   }

   public boolean abS() {
      return this.cyn;
   }

   public boolean abT() {
      return this.cKk;
   }

   public void bB(boolean var1) {
      this.cKk = var1;
   }

   @Override
   public void XO() {
      if (this.cyn) {
         this.cKj.b(q.cKb);
         this.cyn = false;
      }
   }
}
