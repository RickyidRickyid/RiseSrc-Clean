package net.minecraft.server.management;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.entity.player.e;
import net.minecraft.src.a;
import net.minecraft.util.bq;
import net.minecraft.util.bt;
import net.minecraft.world.ac;
import net.minecraft.world.ai;
import net.minecraft.world.b;
import net.optifine.g;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PlayerManager {
   static final Logger dpk = LogManager.getLogger();
   final ai dpl;
   private final List<e> dpm = Lists.newArrayList();
   final bq<PlayerManager$PlayerInstance> dpn = new bq<>();
   final List<PlayerManager$PlayerInstance> dpo = Lists.newArrayList();
   final List<PlayerManager$PlayerInstance> dpp = Lists.newArrayList();
   private int dpq;
   private long dpr;
   private final int[][] dps = new int[][]{{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
   private final Map<e, Set<b>> dpt = new HashMap<>();

   public PlayerManager(ai var1) {
      this.dpl = var1;
      this.hd(var1.axf().amq().anl());
   }

   public ai amW() {
      return this.dpl;
   }

   public void amX() {
      Set var1 = this.dpt.entrySet();
      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         Set var4 = (Set)var3.getValue();
         if (!var4.isEmpty()) {
            e var5 = (e)var3.getKey();
            if (var5.bes != this.dpl) {
               var2.remove();
            } else {
               int var6 = this.dpq / 3 + 1;
               if (!a.apz()) {
                  var6 = this.dpq * 2 + 1;
               }

               for (b var8 : this.a(var4, var5, var6)) {
                  PlayerManager$PlayerInstance var9 = this.d(var8.dFa, var8.dFb, true);
                  var9.k(var5);
                  var4.remove(var8);
               }
            }
         }
      }

      long var10 = this.dpl.getTotalWorldTime();
      if (var10 - this.dpr > 8000L) {
         this.dpr = var10;

         for (int var11 = 0; var11 < this.dpp.size(); var11++) {
            PlayerManager$PlayerInstance var14 = this.dpp.get(var11);
            var14.DY();
            var14.amY();
         }
      } else {
         for (int var12 = 0; var12 < this.dpo.size(); var12++) {
            PlayerManager$PlayerInstance var15 = this.dpo.get(var12);
            var15.DY();
         }
      }

      this.dpo.clear();
      if (this.dpm.isEmpty()) {
         ac var13 = this.dpl.dGB;
         if (!var13.awJ()) {
            this.dpl.dHr.ayS();
         }
      }
   }

   public boolean aD(int var1, int var2) {
      long var3 = (long)var1 + 2147483647L | (long)var2 + 2147483647L << 32;
      return this.dpn.B(var3) != null;
   }

   private PlayerManager$PlayerInstance d(int var1, int var2, boolean var3) {
      long var4 = (long)var1 + 2147483647L | (long)var2 + 2147483647L << 32;
      PlayerManager$PlayerInstance var6 = this.dpn.B(var4);
      if (var6 == null && var3) {
         var6 = new PlayerManager$PlayerInstance(this, var1, var2);
         this.dpn.a(var4, var6);
         this.dpp.add(var6);
      }

      return var6;
   }

   public void P(net.minecraft.util.b var1) {
      int var2 = var1.xf() >> 4;
      int var3 = var1.xj() >> 4;
      PlayerManager$PlayerInstance var4 = this.d(var2, var3, false);
      if (var4 != null) {
         var4.z(var1.xf() & 15, var1.xg(), var1.xj() & 15);
      }
   }

   public void k(e var1) {
      int var2 = (int)var1.gW >> 4;
      int var3 = (int)var1.gY >> 4;
      var1.cMq = var1.gW;
      var1.cMr = var1.gY;
      int var4 = Math.min(this.dpq, 8);
      int var5 = var2 - var4;
      int var6 = var2 + var4;
      int var7 = var3 - var4;
      int var8 = var3 + var4;
      Set var9 = this.o(var1);

      for (int var10 = var2 - this.dpq; var10 <= var2 + this.dpq; var10++) {
         for (int var11 = var3 - this.dpq; var11 <= var3 + this.dpq; var11++) {
            if (var10 >= var5 && var10 <= var6 && var11 >= var7 && var11 <= var8) {
               this.d(var10, var11, true).k(var1);
            } else {
               var9.add(new b(var10, var11));
            }
         }
      }

      this.dpm.add(var1);
      this.l(var1);
   }

   public void l(e var1) {
      ArrayList var2 = Lists.newArrayList(var1.cMs);
      int var3 = 0;
      int var4 = this.dpq;
      int var5 = (int)var1.gW >> 4;
      int var6 = (int)var1.gY >> 4;
      int var7 = 0;
      int var8 = 0;
      b var9 = this.d(var5, var6, true).dpv;
      var1.cMs.clear();
      if (var2.contains(var9)) {
         var1.cMs.add(var9);
      }

      for (int var10 = 1; var10 <= var4 * 2; var10++) {
         for (int var11 = 0; var11 < 2; var11++) {
            int[] var12 = this.dps[var3++ % 4];

            for (int var13 = 0; var13 < var10; var13++) {
               var7 += var12[0];
               var8 += var12[1];
               var9 = this.d(var5 + var7, var6 + var8, true).dpv;
               if (var2.contains(var9)) {
                  var1.cMs.add(var9);
               }
            }
         }
      }

      var3 %= 4;

      for (int var17 = 0; var17 < var4 * 2; var17++) {
         var7 += this.dps[var3][0];
         var8 += this.dps[var3][1];
         var9 = this.d(var5 + var7, var6 + var8, true).dpv;
         if (var2.contains(var9)) {
            var1.cMs.add(var9);
         }
      }
   }

   public void m(e var1) {
      this.dpt.remove(var1);
      int var2 = (int)var1.cMq >> 4;
      int var3 = (int)var1.cMr >> 4;

      for (int var4 = var2 - this.dpq; var4 <= var2 + this.dpq; var4++) {
         for (int var5 = var3 - this.dpq; var5 <= var3 + this.dpq; var5++) {
            PlayerManager$PlayerInstance var6 = this.d(var4, var5, false);
            if (var6 != null) {
               var6.m(var1);
            }
         }
      }

      this.dpm.remove(var1);
   }

   private boolean d(int var1, int var2, int var3, int var4, int var5) {
      int var6 = var1 - var3;
      int var7 = var2 - var4;
      return var6 >= -var5 && var6 <= var5 && var7 >= -var5 && var7 <= var5;
   }

   public void n(e var1) {
      int var2 = (int)var1.gW >> 4;
      int var3 = (int)var1.gY >> 4;
      double var4 = var1.cMq - var1.gW;
      double var6 = var1.cMr - var1.gY;
      double var8 = var4 * var4 + var6 * var6;
      if (var8 >= 64.0) {
         int var10 = (int)var1.cMq >> 4;
         int var11 = (int)var1.cMr >> 4;
         int var12 = this.dpq;
         int var13 = var2 - var10;
         int var14 = var3 - var11;
         if (var13 != 0 || var14 != 0) {
            Set var15 = this.o(var1);

            for (int var16 = var2 - var12; var16 <= var2 + var12; var16++) {
               for (int var17 = var3 - var12; var17 <= var3 + var12; var17++) {
                  if (!this.d(var16, var17, var10, var11, var12)) {
                     if (a.apz()) {
                        var15.add(new b(var16, var17));
                     } else {
                        this.d(var16, var17, true).k(var1);
                     }
                  }

                  if (!this.d(var16 - var13, var17 - var14, var2, var3, var12)) {
                     var15.remove(new b(var16 - var13, var17 - var14));
                     PlayerManager$PlayerInstance var18 = this.d(var16 - var13, var17 - var14, false);
                     if (var18 != null) {
                        var18.m(var1);
                     }
                  }
               }
            }

            this.l(var1);
            var1.cMq = var1.gW;
            var1.cMr = var1.gY;
         }
      }
   }

   public boolean a(e var1, int var2, int var3) {
      PlayerManager$PlayerInstance var4 = this.d(var2, var3, false);
      return var4 != null && var4.dpu.contains(var1) && !var1.cMs.contains(var4.dpv);
   }

   public void hd(int var1) {
      var1 = bt.F(var1, 3, 64);
      if (var1 != this.dpq) {
         int var2 = var1 - this.dpq;

         for (e var4 : Lists.newArrayList(this.dpm)) {
            int var5 = (int)var4.gW >> 4;
            int var6 = (int)var4.gY >> 4;
            Set var7 = this.o(var4);
            if (var2 > 0) {
               for (int var12 = var5 - var1; var12 <= var5 + var1; var12++) {
                  for (int var13 = var6 - var1; var13 <= var6 + var1; var13++) {
                     if (a.apz()) {
                        var7.add(new b(var12, var13));
                     } else {
                        PlayerManager$PlayerInstance var14 = this.d(var12, var13, true);
                        if (!var14.dpu.contains(var4)) {
                           var14.k(var4);
                        }
                     }
                  }
               }
            } else {
               for (int var8 = var5 - this.dpq; var8 <= var5 + this.dpq; var8++) {
                  for (int var9 = var6 - this.dpq; var9 <= var6 + this.dpq; var9++) {
                     if (!this.d(var8, var9, var5, var6, var1)) {
                        var7.remove(new b(var8, var9));
                        PlayerManager$PlayerInstance var10 = this.d(var8, var9, true);
                        if (var10 != null) {
                           var10.m(var4);
                        }
                     }
                  }
               }
            }
         }

         this.dpq = var1;
      }
   }

   public static int he(int var0) {
      return var0 * 16 - 16;
   }

   private PriorityQueue<b> a(Set<b> var1, e var2, int var3) {
      float var4 = var2.pn + 90.0F;

      while (var4 <= -180.0F) {
         var4 += 360.0F;
      }

      while (var4 > 180.0F) {
         var4 -= 360.0F;
      }

      double var5 = (double)var4 * (Math.PI / 180.0);
      double var7 = (double)var2.po;
      double var9 = var7 * (Math.PI / 180.0);
      g var11 = new g(var2.cwc, var2.cwe, var5, var9);
      Comparator var12 = Collections.reverseOrder(var11);
      PriorityQueue var13 = new PriorityQueue(var3, var12);

      for (b var15 : var1) {
         if (var13.size() < var3) {
            var13.add(var15);
         } else {
            b var16 = (b)var13.peek();
            if (var11.a(var15, var16) < 0) {
               var13.remove();
               var13.add(var15);
            }
         }
      }

      return var13;
   }

   private Set<b> o(e var1) {
      Set var2 = this.dpt.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         int var3 = Math.min(this.dpq, 8);
         int var4 = this.dpq * 2 + 1;
         int var5 = var3 * 2 + 1;
         int var6 = var4 * var4 - var5 * var5;
         var6 = Math.max(var6, 16);
         HashSet var7 = new HashSet(var6);
         this.dpt.put(var1, var7);
         return var7;
      }
   }
}
