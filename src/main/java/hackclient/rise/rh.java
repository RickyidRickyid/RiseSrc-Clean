package hackclient.rise;

final class rh {
   ri Vy = new ri(0.0, 0.0, 0.0);
   ri Vz = new ri(0.0, 0.0, 0.0);
   ri VA = new ri(0.0, 0.0, 0.0);
   ri VB = new ri(0.0, -10.0, 0.0);
   double VC = 2.0;
   double VD = 1.0;

   rh() {
   }

   ri ig() {
      double var1 = 1.0 / this.VD;
      this.Vz.p(var1);
      this.Vz.a(this.VB).p(this.VC);
      this.Vy.p(var1);
      this.Vz.p(0.03333333333333333);
      this.Vy.a(this.Vz);
      this.VA.a(this.Vy);
      this.Vz.e(0.0, 0.0, 0.0);
      this.Vy.e(0.0, 0.0, 0.0);
      return this.VA;
   }
}
