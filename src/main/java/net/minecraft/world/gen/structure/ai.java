package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;

public class ai {
   static final aw[] dUm = new aw[]{
      new aw(az.class, 30, 0, true), new aw(ar.class, 10, 4), new aw(ap.class, 10, 4), new aw(ax.class, 10, 3), new aw(ba.class, 5, 2), new aw(at.class, 5, 1)
   };
   static final aw[] dUn = new aw[]{
      new aw(ao.class, 25, 0, true),
      new aw(aq.class, 15, 5),
      new aw(al.class, 5, 10),
      new aw(ak.class, 5, 10),
      new aw(am.class, 10, 3, true),
      new aw(an.class, 7, 2),
      new aw(au.class, 5, 2)
   };

   public static void azH() {
      t.d(ar.class, "NeBCr");
      t.d(as.class, "NeBEF");
      t.d(az.class, "NeBS");
      t.d(am.class, "NeCCS");
      t.d(an.class, "NeCTB");
      t.d(at.class, "NeCE");
      t.d(aq.class, "NeSCSC");
      t.d(ak.class, "NeSCLT");
      t.d(ao.class, "NeSC");
      t.d(al.class, "NeSCRT");
      t.d(au.class, "NeCSR");
      t.d(ba.class, "NeMT");
      t.d(ap.class, "NeRC");
      t.d(ax.class, "NeSR");
      t.d(ay.class, "NeStart");
   }

   static av a(aw var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      Class var8 = var0.dUt;
      Object var9 = null;
      if (var8 == az.class) {
         var9 = az.m(var1, var2, var3, var4, var5, var6, var7);
      } else if (var8 == ar.class) {
         var9 = ar.i(var1, var2, var3, var4, var5, var6, var7);
      } else if (var8 == ap.class) {
         var9 = ap.g(var1, var2, var3, var4, var5, var6, var7);
      } else if (var8 == ax.class) {
         var9 = ax.a(var1, var2, var3, var4, var5, var7, var6);
      } else if (var8 == ba.class) {
         var9 = ba.b(var1, var2, var3, var4, var5, var7, var6);
      } else if (var8 == at.class) {
         var9 = at.k(var1, var2, var3, var4, var5, var6, var7);
      } else if (var8 == ao.class) {
         var9 = ao.f(var1, var2, var3, var4, var5, var6, var7);
      } else if (var8 == al.class) {
         var9 = al.c(var1, var2, var3, var4, var5, var6, var7);
      } else if (var8 == ak.class) {
         var9 = ak.b(var1, var2, var3, var4, var5, var6, var7);
      } else if (var8 == am.class) {
         var9 = am.d(var1, var2, var3, var4, var5, var6, var7);
      } else if (var8 == an.class) {
         var9 = an.e(var1, var2, var3, var4, var5, var6, var7);
      } else if (var8 == aq.class) {
         var9 = aq.h(var1, var2, var3, var4, var5, var6, var7);
      } else if (var8 == au.class) {
         var9 = au.l(var1, var2, var3, var4, var5, var6, var7);
      }

      return (av)var9;
   }
}
