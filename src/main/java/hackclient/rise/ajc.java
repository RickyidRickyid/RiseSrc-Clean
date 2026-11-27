package hackclient.rise;

import lombok.Generated;

public final class ajc {
   private float aTd;
   private float aTe;
   private float aLo;
   private float aLp;
   private float aTf;

   public void jR() {
      this.aLo = ahr.e(this.aLo, this.aTd, this.aTf);
      this.aLp = ahr.e(this.aLp, this.aTe, this.aTf);
      if (Math.abs(this.aLo - this.aTd) < 0.05F) {
         this.aLo = this.aTd;
      }

      if (Math.abs(this.aLp - this.aTe) < 0.05F) {
         this.aLp = this.aTe;
      }
   }

   public boolean wv() {
      return this.aLo == this.aTd && this.aLp == this.aTe;
   }

   @Generated
   public float ww() {
      return this.aTd;
   }

   @Generated
   public float wx() {
      return this.aTe;
   }

   @Generated
   public float wy() {
      return this.aLo;
   }

   @Generated
   public float wz() {
      return this.aLp;
   }

   @Generated
   public float wA() {
      return this.aTf;
   }

   @Generated
   public void D(float var1) {
      this.aTd = var1;
   }

   @Generated
   public void E(float var1) {
      this.aTe = var1;
   }

   @Generated
   public void F(float var1) {
      this.aLo = var1;
   }

   @Generated
   public void G(float var1) {
      this.aLp = var1;
   }

   @Generated
   public void H(float var1) {
      this.aTf = var1;
   }

   @Generated
   public ajc(float var1, float var2, float var3, float var4, float var5) {
      this.aTd = var1;
      this.aTe = var2;
      this.aLo = var3;
      this.aLp = var4;
      this.aTf = var5;
   }

   @Generated
   public ajc() {
   }
}
