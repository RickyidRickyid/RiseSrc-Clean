package hackclient.rise;

import java.util.Comparator;
import java.util.List;

class sp implements Comparator<Integer> {
   final int aao;
   final int[] aap;
   final int[] aaq;
   final List aar;

   sp(SpotifyModule var1, int var2, int[] var3, int[] var4, List var5) {
      this.aao = var2;
      this.aap = var3;
      this.aaq = var4;
      this.aar = var5;
   }

   public int a(Integer var1, Integer var2) {
      if (var1 == this.aao - 1) {
         return 1;
      } else if (var2 == this.aao - 1) {
         return -1;
      } else {
         int var3 = this.aap[var1] - this.aaq[var1];
         int var4 = this.aap[var2] - this.aaq[var2];
         return var3 != var4 ? Integer.compare(var4, var3) : Integer.compare((Integer)this.aar.get(var1), (Integer)this.aar.get(var2));
      }
   }

   @Override
   public int compare(Integer var1, Integer var2) {
      return this.a(var1, var2);
   }
}
