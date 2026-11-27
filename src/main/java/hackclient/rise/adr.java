package hackclient.rise;

public class adr extends adq {
   private final Runnable aFk;
   private final afq aFl = new afq(afr.aJK, 500L);
   private final afq aFm = new afq(afr.aJN, 250L);

   public adr(double var1, double var3, double var5, double var7, Runnable var9) {
      super(var1, var3, var5, var7);
      this.aFk = var9;
   }

   public void c(int var1, int var2, float var3) {
      this.aFm.S(ael.a(this.getX(), this.getY(), this.px(), this.db(), var1, var2) ? 100.0 : 45.0);
   }

   public void rX() {
      this.aFk.run();
   }

   public afq nn() {
      return this.aFl;
   }

   public afq pw() {
      return this.aFm;
   }
}
