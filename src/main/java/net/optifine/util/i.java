package net.optifine.util;

public class i {
   private final int eQc;
   private int did;

   public i(int var1) {
      this.eQc = var1;
      this.did = var1;
   }

   public synchronized int aJP() {
      return this.did++;
   }

   public synchronized void aX() {
      this.did = this.eQc;
   }

   public int aIf() {
      return this.did;
   }
}
