package hackclient.rise;

final class ri {
   double x;
   double y;
   double z;

   ri(double var1, double var3, double var5) {
      this.e(var1, var3, var5);
   }

   ri a(ri var1) {
      this.x = this.x + var1.x;
      this.y = this.y + var1.y;
      this.z = this.z + var1.z;
      return this;
   }

   ri p(double var1) {
      this.x *= var1;
      this.y *= var1;
      this.z *= var1;
      return this;
   }

   ri e(double var1, double var3, double var5) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
      return this;
   }
}
