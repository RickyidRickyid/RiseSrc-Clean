package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class cc {
   private static final cl[] dVj = new cl[]{
      new cl(cu.class, 40, 0),
      new cl(cn.class, 5, 5),
      new cl(cj.class, 20, 0),
      new cl(co.class, 20, 0),
      new cl(cp.class, 10, 6),
      new cl(cs.class, 5, 5),
      new cl(cq.class, 5, 5),
      new cl(ci.class, 5, 4),
      new cl(cg.class, 5, 4),
      new cd(ck.class, 10, 2),
      new ce(cm.class, 20, 1)
   };
   private static List<cl> dVk;
   static Class<? extends cv> dVl;
   static int cjy;
   static final ct dVm = new ct();

   public static void azR() {
      t.d(cg.class, "SHCC");
      t.d(ch.class, "SHFC");
      t.d(ci.class, "SH5C");
      t.d(cj.class, "SHLT");
      t.d(ck.class, "SHLi");
      t.d(cm.class, "SHPR");
      t.d(cn.class, "SHPH");
      t.d(co.class, "SHRT");
      t.d(cp.class, "SHRC");
      t.d(cq.class, "SHSD");
      t.d(cr.class, "SHStart");
      t.d(cu.class, "SHS");
      t.d(cs.class, "SHSSD");
   }

   public static void azS() {
      dVk = Lists.newArrayList();

      for (cl var3 : dVj) {
         var3.dVz = 0;
         dVk.add(var3);
      }

      dVl = null;
   }

   private static boolean azT() {
      boolean var0 = false;
      cjy = 0;

      for (cl var2 : dVk) {
         if (var2.dVA > 0 && var2.dVz < var2.dVA) {
            var0 = true;
         }

         cjy = cjy + var2.dVy;
      }

      return var0;
   }

   private static cv a(Class<? extends cv> var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      Object var8 = null;
      if (var0 == cu.class) {
         var8 = cu.w(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == cn.class) {
         var8 = cn.s(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == cj.class) {
         var8 = cj.p(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == co.class) {
         var8 = co.p(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == cp.class) {
         var8 = cp.t(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == cs.class) {
         var8 = cs.v(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == cq.class) {
         var8 = cq.u(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == ci.class) {
         var8 = ci.o(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == cg.class) {
         var8 = cg.n(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == ck.class) {
         var8 = ck.q(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == cm.class) {
         var8 = cm.r(var1, var2, var3, var4, var5, var6, var7);
      }

      return (cv)var8;
   }

   private static cv a(cr var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      if (!azT()) {
         return null;
      } else {
         if (dVl != null) {
            cv var8 = a(dVl, var1, var2, var3, var4, var5, var6, var7);
            dVl = null;
            if (var8 != null) {
               return var8;
            }
         }

         int var13 = 0;

         while (var13 < 5) {
            var13++;
            int var9 = var2.nextInt(cjy);

            for (cl var11 : dVk) {
               var9 -= var11.dVy;
               if (var9 < 0) {
                  if (!var11.iK(var7) || var11 == var0.dVE) {
                     break;
                  }

                  cv var12 = a(var11.dVx, var1, var2, var3, var4, var5, var6, var7);
                  if (var12 != null) {
                     var11.dVz++;
                     var0.dVE = var11;
                     if (!var11.azU()) {
                        dVk.remove(var11);
                     }

                     return var12;
                  }
               }
            }
         }

         w var14 = ch.d(var1, var2, var3, var4, var5, var6);
         return var14 != null && var14.dTS > 1 ? new ch(var7, var2, var14, var6) : null;
      }
   }

   static y b(cr var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      if (var7 > 50) {
         return null;
      } else if (Math.abs(var3 - var0.azD().dTR) <= 112 && Math.abs(var5 - var0.azD().dTT) <= 112) {
         cv var8 = a(var0, var1, var2, var3, var4, var5, var6, var7 + 1);
         if (var8 != null) {
            var1.add(var8);
            var0.dVG.add(var8);
         }

         return var8;
      } else {
         return null;
      }
   }
}
