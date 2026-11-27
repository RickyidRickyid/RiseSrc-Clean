package hackclient.rise;

import lombok.Generated;

public class akq {
   public int aom;
   public int aon;
   public int aUP;

   public akq(int var1, int var2, int var3) {
      this.aom = var1;
      this.aon = var2;
      this.aUP = var3;
   }

   public akq l(int var1, int var2, int var3) {
      return new akq(this.aom + var1, this.aon + var2, this.aUP + var3);
   }

   public akq c(akq var1) {
      return this.l(var1.aom, var1.aon, var1.aUP);
   }

   public akq m(int var1, int var2, int var3) {
      return this.l(-var1, -var2, -var3);
   }

   public akq d(akq var1) {
      return this.l(-var1.aom, -var1.aon, -var1.aUP);
   }

   public double xh() {
      return Math.sqrt((double)(this.aom * this.aom + this.aon * this.aon + this.aUP * this.aUP));
   }

   public int xf() {
      return this.aom;
   }

   public int xg() {
      return this.aon;
   }

   public int xj() {
      return this.aUP;
   }

   public Vector3d aj(double var1) {
      return new Vector3d((double)this.aom * var1, (double)this.aon * var1, (double)this.aUP * var1);
   }

   public double e(akq var1) {
      return Math.sqrt(
         Math.pow((double)(var1.aom - this.aom), 2.0) + Math.pow((double)(var1.aon - this.aon), 2.0) + Math.pow((double)(var1.aUP - this.aUP), 2.0)
      );
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof Vector3d var2)
         ? false
         : (double)this.aom == Math.floor(var2.x) && (double)this.aon == Math.floor(var2.y) && (double)this.aUP == Math.floor(var2.z);
   }

   @Generated
   public void aG(int var1) {
      this.aom = var1;
   }

   @Generated
   public void aH(int var1) {
      this.aon = var1;
   }

   @Generated
   public void aI(int var1) {
      this.aUP = var1;
   }
}
