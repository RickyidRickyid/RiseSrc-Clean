package hackclient.rise;

final class wz {
   final int apW;
   final double[] apX;
   final double[] apY;
   int apZ = 0;
   boolean aqa = false;

   wz(int var1) {
      this.apW = var1;
      this.apX = new double[var1];
      this.apY = new double[var1];
   }

   void h(double var1, double var3) {
      this.apX[this.apZ] = var1;
      this.apY[this.apZ] = var3;
      this.apZ++;
      if (this.apZ >= this.apW) {
         this.apZ = 0;
         this.aqa = true;
      }
   }

   void clear() {
      this.apZ = 0;
      this.aqa = false;
   }

   int lY() {
      return this.aqa ? this.apW : this.apZ;
   }

   double O(int var1) {
      int var2 = this.Q(var1);
      return this.apX[var2];
   }

   double P(int var1) {
      int var2 = this.Q(var1);
      return this.apY[var2];
   }

   int Q(int var1) {
      int var2 = this.aqa ? this.apW : this.apZ;
      if (var2 <= 0) {
         return 0;
      } else {
         int var3 = (this.apZ - 1 + this.apW) % this.apW;
         return (var3 - (var2 - 1 - var1) + this.apW) % this.apW;
      }
   }
}
