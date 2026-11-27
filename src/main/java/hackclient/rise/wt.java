package hackclient.rise;

class wt {
   private final Vector3d apa;
   private final double apb;
   private final wv apc;
   private boolean apd = true;
   private double[] ape = null;
   private int apf = 999;

   wt(Vector3d var1, double var2, wv var4) {
      this.apa = var1;
      this.apb = var2;
      this.apc = var4;
   }

   public Vector3d lF() {
      return this.apa;
   }

   public double lG() {
      return this.apb;
   }

   public wv lH() {
      return this.apc;
   }

   public boolean lI() {
      return this.apd;
   }

   public void w(boolean var1) {
      this.apd = var1;
   }

   public double[] lJ() {
      return this.ape;
   }

   public void a(double[] var1) {
      this.ape = var1;
      this.apf = 0;
   }

   public int lK() {
      return this.apf;
   }

   public void lL() {
      this.apf++;
   }
}
