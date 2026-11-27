package hackclient.rise;

enum ux {
   alu,
   alv,
   alw,
   alx,
   aly,
   alz;

   private static final ux[] alA = lj();

   private static ux[] lj() {
      return new ux[]{alu, alv, alw, alx, aly, alz};
   }
}
