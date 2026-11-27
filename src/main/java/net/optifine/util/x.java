package net.optifine.util;

public class x {
   private int eQq;

   public boolean aJY() {
      this.eQq++;
      return this.eQq == 1;
   }

   public boolean aJZ() {
      if (this.eQq <= 0) {
         return false;
      } else {
         this.eQq--;
         return this.eQq == 0;
      }
   }

   public boolean Jt() {
      return this.eQq > 0;
   }

   public int aKa() {
      return this.eQq;
   }

   @Override
   public String toString() {
      return "lockCount: " + this.eQq;
   }
}
