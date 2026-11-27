package hackclient.rise;

import lombok.Generated;

public class afq {
   private afr aJt;
   private long aJu;
   private long aJv;
   private long fa;
   private double aJw;
   private double aJx;
   private double aJy;
   private boolean fY;

   public afq(afr var1, long var2) {
      this.aJt = var1;
      this.fa = System.currentTimeMillis();
      this.aJu = var2;
   }

   public void S(double var1) {
      this.aJv = System.currentTimeMillis();
      if (this.aJx != var1) {
         this.aJx = var1;
         this.aX();
      } else {
         this.fY = this.aJv - this.aJu > this.fa;
         if (this.fY) {
            this.aJy = var1;
            return;
         }
      }

      double var3 = this.aJt.tq().apply(this.ti());
      if (this.aJy > var1) {
         this.aJy = this.aJw - (this.aJw - var1) * var3;
      } else {
         this.aJy = this.aJw + (var1 - this.aJw) * var3;
      }
   }

   public double ti() {
      return (double)(System.currentTimeMillis() - this.fa) / (double)this.aJu;
   }

   public void aX() {
      this.fa = System.currentTimeMillis();
      this.aJw = this.aJy;
      this.fY = false;
   }

   @Generated
   public afr tj() {
      return this.aJt;
   }

   @Generated
   public long tk() {
      return this.aJu;
   }

   @Generated
   public long tl() {
      return this.aJv;
   }

   @Generated
   public long tm() {
      return this.fa;
   }

   @Generated
   public double tn() {
      return this.aJw;
   }

   @Generated
   public double to() {
      return this.aJx;
   }

   @Generated
   public double tp() {
      return this.aJy;
   }

   @Generated
   public boolean le() {
      return this.fY;
   }

   @Generated
   public void a(afr var1) {
      this.aJt = var1;
   }

   @Generated
   public void h(long var1) {
      this.aJu = var1;
   }

   @Generated
   public void i(long var1) {
      this.aJv = var1;
   }

   @Generated
   public void j(long var1) {
      this.fa = var1;
   }

   @Generated
   public void T(double var1) {
      this.aJw = var1;
   }

   @Generated
   public void U(double var1) {
      this.aJx = var1;
   }

   @Generated
   public void V(double var1) {
      this.aJy = var1;
   }

   @Generated
   public void C(boolean var1) {
      this.fY = var1;
   }
}
