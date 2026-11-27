package hackclient.rise;

public class adt extends adw {
   public String aFp;
   public String aFq;

   public adt(double var1, double var3, double var5, double var7, Runnable var9, String var10, String var11) {
      super(var1, var3, var5, var7, var9, var10);
      this.aFp = var11;
      this.aFq = var10;
   }

   @Override
   public void c(int var1, int var2, float var3) {
      super.c(var1, var2, var3);
      if (!ael.a(this.getX(), this.getY(), this.px(), this.db(), var1, var2)) {
         this.gK = this.aFq;
      }
   }

   @Override
   public void rX() {
      super.rX();
      this.gK = this.aFp;
   }
}
