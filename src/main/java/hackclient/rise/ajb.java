package hackclient.rise;

import lombok.Generated;

public class ajb {
   private long aTa;
   private long aTb;
   private final String aTc;

   public ajb(String var1) {
      this.kw_if();
      this.aTc = var1;
   }

   public void kw_if() {
      this.aTa = System.nanoTime();
   }

   public void wt() {
      this.aTb = this.aTb + (System.nanoTime() - this.aTa);
   }

   public void aX() {
      this.aTb = 0L;
   }

   @Generated
   public long wu() {
      return this.aTb;
   }

   @Generated
   public String getName() {
      return this.aTc;
   }
}
