package net.minecraft.world.gen.layer;

import net.minecraft.util.cl;
import net.minecraft.world.ap;

public abstract class a {
   private long dSA;
   protected a dSB;
   private long dSC;
   protected long dSD;

   public static a[] a(long var0, ap var2, String var3) {
      n var4 = new n(1L);
      l var33 = new l(2000L, var4);
      d var5 = new d(1L, var33);
      w var6 = new w(2001L, var5);
      d var7 = new d(2L, var6);
      var7 = new d(50L, var7);
      var7 = new d(70L, var7);
      p var8 = new p(2L, var7);
      f var9 = new f(2L, var8);
      d var10 = new d(3L, var9);
      j var11 = new j(2L, var10, k.dSM);
      var11 = new j(2L, var11, k.dSN);
      var11 = new j(3L, var11, k.dSO);
      w var12 = new w(2002L, var11);
      var12 = new w(2003L, var12);
      d var13 = new d(4L, var12);
      e var14 = new e(5L, var13);
      i var15 = new i(4L, var14);
      a var16 = w.a(1000L, var15, 0);
      net.minecraft.world.gen.g var17 = null;
      int var18 = 4;
      int var19 = var18;
      if (var2 == ap.dHX && var3.length() > 0) {
         var17 = net.minecraft.world.gen.h.gK(var3).ayU();
         var18 = var17.dPJ;
         var19 = var17.dPK;
      }

      if (var2 == ap.dHV) {
         var18 = 6;
      }

      a var20 = w.a(1000L, var16, 0);
      r var21 = new r(100L, var20);
      g var22 = new g(200L, var16, var2, var3);
      a var23 = w.a(1000L, var22, 2);
      h var24 = new h(1000L, var23);
      a var25 = w.a(1000L, var21, 2);
      m var26 = new m(1000L, var24, var25);
      a var27 = w.a(1000L, var21, 2);
      var27 = w.a(1000L, var27, var19);
      q var28 = new q(1L, var27);
      u var29 = new u(1000L, var28);
      var26 = new o(1001L, var26);

      for (int var30 = 0; var30 < var18; var30++) {
         var26 = new w((long)(1000 + var30), var26);
         if (var30 == 0) {
            var26 = new d(3L, var26);
         }

         if (var30 == 1 || var18 == 1) {
            var26 = new t(1000L, var26);
         }
      }

      u var42 = new u(1000L, var26);
      s var31 = new s(100L, var42, var29);
      v var32 = new v(10L, var31);
      var31.O(var0);
      var32.O(var0);
      return new a[]{var31, var32, var31};
   }

   public a(long var1) {
      this.dSD = var1;
      this.dSD = this.dSD * (this.dSD * 6364136223846793005L + 1442695040888963407L);
      this.dSD += var1;
      this.dSD = this.dSD * (this.dSD * 6364136223846793005L + 1442695040888963407L);
      this.dSD += var1;
      this.dSD = this.dSD * (this.dSD * 6364136223846793005L + 1442695040888963407L);
      this.dSD += var1;
   }

   public void O(long var1) {
      this.dSA = var1;
      if (this.dSB != null) {
         this.dSB.O(var1);
      }

      this.dSA = this.dSA * (this.dSA * 6364136223846793005L + 1442695040888963407L);
      this.dSA = this.dSA + this.dSD;
      this.dSA = this.dSA * (this.dSA * 6364136223846793005L + 1442695040888963407L);
      this.dSA = this.dSA + this.dSD;
      this.dSA = this.dSA * (this.dSA * 6364136223846793005L + 1442695040888963407L);
      this.dSA = this.dSA + this.dSD;
   }

   public void b(long var1, long var3) {
      this.dSC = this.dSA;
      this.dSC = this.dSC * (this.dSC * 6364136223846793005L + 1442695040888963407L);
      this.dSC += var1;
      this.dSC = this.dSC * (this.dSC * 6364136223846793005L + 1442695040888963407L);
      this.dSC += var3;
      this.dSC = this.dSC * (this.dSC * 6364136223846793005L + 1442695040888963407L);
      this.dSC += var1;
      this.dSC = this.dSC * (this.dSC * 6364136223846793005L + 1442695040888963407L);
      this.dSC += var3;
   }

   protected int iB(int var1) {
      int var2 = (int)((this.dSC >> 24) % (long)var1);
      if (var2 < 0) {
         var2 += var1;
      }

      this.dSC = this.dSC * (this.dSC * 6364136223846793005L + 1442695040888963407L);
      this.dSC = this.dSC + this.dSA;
      return var2;
   }

   public abstract int[] B(int var1, int var2, int var3, int var4);

   protected static boolean bj(int var0, int var1) {
      if (var0 == var1) {
         return true;
      } else if (var0 != net.minecraft.world.biome.j.dKh.dKE && var0 != net.minecraft.world.biome.j.dKi.dKE) {
         net.minecraft.world.biome.j var2 = net.minecraft.world.biome.j.io(var0);
         net.minecraft.world.biome.j var3 = net.minecraft.world.biome.j.io(var1);

         try {
            return var2 != null && var3 != null && var2.b(var3);
         } catch (Throwable var7) {
            net.minecraft.crash.a var5 = net.minecraft.crash.a.a(var7, "Comparing biomes");
            net.minecraft.crash.i var6 = var5.eb("Biomes being compared");
            var6.b("Biome A ID", var0);
            var6.b("Biome B ID", var1);
            var6.a("Biome A", new b(var2));
            var6.a("Biome B", new c(var3));
            throw new cl(var5);
         }
      } else {
         return var1 == net.minecraft.world.biome.j.dKh.dKE || var1 == net.minecraft.world.biome.j.dKi.dKE;
      }
   }

   protected static boolean iC(int var0) {
      return var0 == net.minecraft.world.biome.j.dJv.dKE || var0 == net.minecraft.world.biome.j.dJT.dKE || var0 == net.minecraft.world.biome.j.dJF.dKE;
   }

   protected int o(int... var1) {
      return var1[this.iB(var1.length)];
   }

   protected int C(int var1, int var2, int var3, int var4) {
      return var2 == var3 && var3 == var4
         ? var2
         : (
            var1 == var2 && var1 == var3
               ? var1
               : (
                  var1 == var2 && var1 == var4
                     ? var1
                     : (
                        var1 == var3 && var1 == var4
                           ? var1
                           : (
                              var1 == var2 && var3 != var4
                                 ? var1
                                 : (
                                    var1 == var3 && var2 != var4
                                       ? var1
                                       : (
                                          var1 == var4 && var2 != var3
                                             ? var1
                                             : (
                                                var2 == var3 && var1 != var4
                                                   ? var2
                                                   : (
                                                      var2 == var4 && var1 != var3
                                                         ? var2
                                                         : (var3 == var4 && var1 != var2 ? var3 : this.o(var1, var2, var3, var4))
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               )
         );
   }
}
