package hackclient.rise;

public class akf {
   private final int aUC;
   private final float[] aUD;

   public akf(int var1) {
      this.aUC = var1;
      this.aUD = new float[var1];
   }

   public void vL() {
      float var1 = (float)this.aUC / 2.0F;
      float var2 = 0.0F;

      for (int var3 = 0; var3 < this.aUC; var3++) {
         float var4 = (float)var3 / var1;
         this.aUD[var3] = 1.0F / (Math.abs(var1) * 2.5066283F) * (float)Math.exp(-0.5 * (double)var4 * (double)var4);
         var2 += var3 > 0 ? this.aUD[var3] * 2.0F : this.aUD[0];
      }

      for (int var5 = 0; var5 < this.aUC; var5++) {
         this.aUD[var5] = this.aUD[var5] / var2;
      }
   }

   public int getSize() {
      return this.aUC;
   }

   public float[] wT() {
      return this.aUD;
   }
}
