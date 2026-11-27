package rip.vantage.commons.util.time;

public class a {
   public long aJv;

   public a() {
      this.aX();
   }

   public boolean T(long var1) {
      return System.currentTimeMillis() - var1 >= this.aJv;
   }

   public void aX() {
      this.aJv = System.currentTimeMillis();
   }

   public long aLy() {
      return System.currentTimeMillis() - this.aJv;
   }

   public void i(long var1) {
      this.aJv = var1;
   }
}
