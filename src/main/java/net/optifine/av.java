package net.optifine;

public class av {
   public long egB = 0L;
   public long egC = 0L;

   public void kw_if() {
      if (au.dj && this.egB == 0L) {
         this.egB = System.nanoTime();
      }
   }

   public void wJ() {
      if (au.dj && this.egB != 0L) {
         this.egC = this.egC + (System.nanoTime() - this.egB);
         this.egB = 0L;
      }
   }

   void aX() {
      this.egC = 0L;
      this.egB = 0L;
   }
}
