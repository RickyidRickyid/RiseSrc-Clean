package hackclient.rise;

public class aki<A, B, C> {
   private A aUF;
   private B aUG;
   private C aUH;

   public aki(A var1, B var2, C var3) {
      this.aUF = (A)var1;
      this.aUG = (B)var2;
      this.aUH = (C)var3;
   }

   public A wU() {
      return this.aUF;
   }

   public void j(A var1) {
      this.aUF = (A)var1;
   }

   public B wV() {
      return this.aUG;
   }

   public void k(B var1) {
      this.aUG = (B)var1;
   }

   public C wW() {
      return this.aUH;
   }

   public void l(C var1) {
      this.aUH = (C)var1;
   }

   @Override
   public String toString() {
      return this.wU().toString() + " " + this.wV() + " " + this.wW();
   }
}
