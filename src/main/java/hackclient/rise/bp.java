package hackclient.rise;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import net.minecraft.network.Packet;

final class bp {
   private final String ej;
   bn ek;
   long dQ;
   long el;
   private boolean em;
   private boolean af;
   private boolean en;
   private boolean eo;
   private boolean ep;
   private boolean eq;
   private boolean er;
   private final Deque<Integer> es = new ArrayDeque<>();
   private int et;

   bp(String var1) {
      this.ej = var1;
   }

   void a(long var1, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9) {
      this.dQ = var1;
      this.em = var3;
      this.af = var4;
      this.en = var5;
      this.eo = var6;
      this.ep = var7;
      this.eq = var8;
      this.er = var9;
      this.el = System.currentTimeMillis();
      this.bo();
   }

   void bo() {
      if (this.ek == null) {
         this.ek = new bn(this);
      }

      this.el = System.currentTimeMillis();
   }

   bn bp() {
      bn var1 = this.ek;
      if (var1 != null) {
         var1.dj = false;
         this.ek = null;
      }

      this.bs();
      return var1;
   }

   boolean d(Packet<?> var1) {
      return a(bm.dV, this.em, var1)
         || a(bm.dW, this.af, var1)
         || a(bm.dX, this.en, var1)
         || a(bm.dY, this.eo, var1)
         || a(bm.dZ, this.ep, var1)
         || a(bm.ea, this.eq, var1)
         || a(bm.eb, this.er, var1);
   }

   boolean bd() {
      return this.ek != null && this.ek.dj;
   }

   void bq() {
      this.et++;
   }

   void br() {
      if (this.et > 0) {
         this.es.add(this.et);
         this.et = 0;
      }
   }

   int g(int var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < var1; var3++) {
         Integer var4 = this.es.poll();
         if (var4 == null) {
            break;
         }

         var2 += var4;
      }

      return var2;
   }

   private void bs() {
      this.es.clear();
      this.et = 0;
   }

   static boolean a(net.minecraft.util.cw<Class[], Boolean> var0, boolean var1, Packet<?> var2) {
      return var1 && Arrays.<Class>stream((Class[])var0.wU()).anyMatch(var1x -> var1x == var2.getClass());
   }
}
