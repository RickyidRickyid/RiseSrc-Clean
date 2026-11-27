package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class cx {
   public static void azW() {
      t.d(dd.class, "ViBH");
      t.d(da.class, "ViDF");
      t.d(db.class, "ViF");
      t.d(dl.class, "ViL");
      t.d(dc.class, "ViPH");
      t.d(dg.class, "ViSH");
      t.d(StructurePiece_do.class, "ViSmH");
      t.d(cz.class, "ViST");
      t.d(de.class, "ViS");
      t.d(dk.class, "ViStart");
      t.d(dh.class, "ViSR");
      t.d(df.class, "ViTRH");
      t.d(dn.class, "ViW");
   }

   public static List<di> a(Random var0, int var1) {
      ArrayList var2 = Lists.newArrayList();
      var2.add(new di(dg.class, 4, net.minecraft.util.bt.b(var0, 2 + var1, 4 + var1 * 2)));
      var2.add(new di(cz.class, 20, net.minecraft.util.bt.b(var0, 0 + var1, 1 + var1)));
      var2.add(new di(dd.class, 20, net.minecraft.util.bt.b(var0, 0 + var1, 2 + var1)));
      var2.add(new di(StructurePiece_do.class, 3, net.minecraft.util.bt.b(var0, 2 + var1, 5 + var1 * 3)));
      var2.add(new di(dc.class, 15, net.minecraft.util.bt.b(var0, 0 + var1, 2 + var1)));
      var2.add(new di(da.class, 3, net.minecraft.util.bt.b(var0, 1 + var1, 4 + var1)));
      var2.add(new di(db.class, 3, net.minecraft.util.bt.b(var0, 2 + var1, 4 + var1 * 2)));
      var2.add(new di(de.class, 15, net.minecraft.util.bt.b(var0, 0, 1 + var1)));
      var2.add(new di(df.class, 8, net.minecraft.util.bt.b(var0, 0 + var1, 3 + var1 * 2)));
      Iterator var3 = var2.iterator();

      while (var3.hasNext()) {
         if (((di)var3.next()).dWa == 0) {
            var3.remove();
         }
      }

      return var2;
   }

   private static int L(List<di> var0) {
      boolean var1 = false;
      int var2 = 0;

      for (di var4 : var0) {
         if (var4.dWa > 0 && var4.dVZ < var4.dWa) {
            var1 = true;
         }

         var2 += var4.dVY;
      }

      return var1 ? var2 : -1;
   }

   private static dm a(dk var0, di var1, List<y> var2, Random var3, int var4, int var5, int var6, net.minecraft.util.ao var7, int var8) {
      Class var9 = var1.dVX;
      Object var10 = null;
      if (var9 == dg.class) {
         var10 = dg.k(var0, var2, var3, var4, var5, var6, var7, var8);
      } else if (var9 == cz.class) {
         var10 = cz.d(var0, var2, var3, var4, var5, var6, var7, var8);
      } else if (var9 == dd.class) {
         var10 = dd.h(var0, var2, var3, var4, var5, var6, var7, var8);
      } else if (var9 == StructurePiece_do.class) {
         var10 = StructurePiece_do.l(var0, var2, var3, var4, var5, var6, var7, var8);
      } else if (var9 == dc.class) {
         var10 = dc.g(var0, var2, var3, var4, var5, var6, var7, var8);
      } else if (var9 == da.class) {
         var10 = da.e(var0, var2, var3, var4, var5, var6, var7, var8);
      } else if (var9 == db.class) {
         var10 = db.f(var0, var2, var3, var4, var5, var6, var7, var8);
      } else if (var9 == de.class) {
         var10 = de.i(var0, var2, var3, var4, var5, var6, var7, var8);
      } else if (var9 == df.class) {
         var10 = df.j(var0, var2, var3, var4, var5, var6, var7, var8);
      }

      return (dm)var10;
   }

   private static dm a(dk var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      int var8 = L(var0.dWe);
      if (var8 <= 0) {
         return null;
      } else {
         int var9 = 0;

         while (var9 < 5) {
            var9++;
            int var10 = var2.nextInt(var8);

            for (di var12 : var0.dWe) {
               var10 -= var12.dVY;
               if (var10 < 0) {
                  if (!var12.iL(var7) || var12 == var0.dWd && var0.dWe.size() > 1) {
                     break;
                  }

                  dm var13 = a(var0, var12, var1, var2, var3, var4, var5, var6, var7);
                  if (var13 != null) {
                     var12.dVZ++;
                     var0.dWd = var12;
                     if (!var12.azX()) {
                        var0.dWe.remove(var12);
                     }

                     return var13;
                  }
               }
            }
         }

         w var14 = dl.b(var0, var1, var2, var3, var4, var5, var6);
         return var14 != null ? new dl(var0, var7, var2, var14, var6) : null;
      }
   }

   static y b(dk var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      if (var7 > 50) {
         return null;
      } else if (Math.abs(var3 - var0.azD().dTR) <= 112 && Math.abs(var5 - var0.azD().dTT) <= 112) {
         dm var8 = a(var0, var1, var2, var3, var4, var5, var6, var7 + 1);
         if (var8 != null) {
            int var9 = (var8.dTY.dTR + var8.dTY.dTU) / 2;
            int var10 = (var8.dTY.dTT + var8.dTY.dTW) / 2;
            int var11 = var8.dTY.dTU - var8.dTY.dTR;
            int var12 = var8.dTY.dTW - var8.dTY.dTT;
            int var13 = var11 > var12 ? var11 : var12;
            if (var0.awb().a(var9, var10, var13 / 2 + 4, u.dTM)) {
               var1.add(var8);
               var0.dWf.add(var8);
               return var8;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   static y c(dk var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      if (var7 > 3 + var0.dTN) {
         return null;
      } else if (Math.abs(var3 - var0.azD().dTR) <= 112 && Math.abs(var5 - var0.azD().dTT) <= 112) {
         w var8 = dh.a(var0, var1, var2, var3, var4, var5, var6);
         if (var8 != null && var8.dTS > 10) {
            dh var9 = new dh(var0, var7, var2, var8, var6);
            int var10 = (var9.dTY.dTR + var9.dTY.dTU) / 2;
            int var11 = (var9.dTY.dTT + var9.dTY.dTW) / 2;
            int var12 = var9.dTY.dTU - var9.dTY.dTR;
            int var13 = var9.dTY.dTW - var9.dTY.dTT;
            int var14 = var12 > var13 ? var12 : var13;
            if (var0.awb().a(var10, var11, var14 / 2 + 4, u.dTM)) {
               var1.add(var9);
               var0.dWg.add(var9);
               return var9;
            }
         }

         return null;
      } else {
         return null;
      }
   }
}
