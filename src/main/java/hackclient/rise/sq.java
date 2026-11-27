package hackclient.rise;

import java.util.Comparator;
import java.util.List;

class sq implements Comparator<Integer> {
   final int aas;
   final double[] aat;
   final List aau;

   sq(SpotifyModule var1, int var2, double[] var3, List var4) {
      this.aas = var2;
      this.aat = var3;
      this.aau = var4;
   }

   public int a(Integer var1, Integer var2) {
      if (var1 == this.aas - 1) {
         return -1;
      } else if (var2 == this.aas - 1) {
         return 1;
      } else {
         int var3 = Double.compare(this.aat[var2], this.aat[var1]);
         return var3 != 0 ? var3 : -Integer.compare((Integer)this.aau.get(var1), (Integer)this.aau.get(var2));
      }
   }

   @Override
   public int compare(Integer var1, Integer var2) {
      return this.a(var1, var2);
   }
}
