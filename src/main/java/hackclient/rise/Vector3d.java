package hackclient.rise;

import lombok.Generated;

public class Vector3d {
   public double x;
   public double y;
   public double z;

   public Vector3d(double var1, double var3, double var5) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
   }

   public Vector3d x(double var1, double var3, double var5) {
      return new Vector3d(this.x + var1, this.y + var3, this.z + var5);
   }

   public Vector3d e(Vector3d var1) {
      return this.x(var1.x, var1.y, var1.z);
   }

   public Vector3d y(double var1, double var3, double var5) {
      return this.x(-var1, -var3, -var5);
   }

   public Vector3d f(Vector3d var1) {
      return this.x(-var1.x, -var1.y, -var1.z);
   }

   public double xh() {
      return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
   }

   public Vector3d xi() {
      double var1 = this.xh();
      return var1 == 0.0 ? new Vector3d(0.0, 0.0, 0.0) : new Vector3d(this.x / var1, this.y / var1, this.z / var1);
   }

   public double getX() {
      return this.x;
   }

   public double getY() {
      return this.y;
   }

   public double getZ() {
      return this.z;
   }

   public Vector3d aj(double var1) {
      return new Vector3d(this.x * var1, this.y * var1, this.z * var1);
   }

   public double g(Vector3d var1) {
      return Math.sqrt(Math.pow(var1.x - this.x, 2.0) + Math.pow(var1.y - this.y, 2.0) + Math.pow(var1.z - this.z, 2.0));
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof Vector3d var2)
         ? false
         : Math.floor(this.x) == Math.floor(var2.x) && Math.floor(this.y) == Math.floor(var2.y) && Math.floor(this.z) == Math.floor(var2.z);
   }

   @Generated
   public void setX(double var1) {
      this.x = var1;
   }

   @Generated
   public void setY(double var1) {
      this.y = var1;
   }

   @Generated
   public void setZ(double var1) {
      this.z = var1;
   }
}
