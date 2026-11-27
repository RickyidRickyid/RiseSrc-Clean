package net.minecraft.command;

public class ab {
   private static final int cry = ad.values().length;
   private static final String[] crz = new String[cry];
   private String[] crA = crz;
   private String[] crB = crz;

   public void a(aw var1, ad var2, int var3) {
      String var4 = this.crA[var2.SY()];
      if (var4 != null) {
         ac var5 = new ac(this, var1);

         String var6;
         try {
            var6 = a.e(var5, var4);
         } catch (as var11) {
            return;
         }

         String var7 = this.crB[var2.SY()];
         if (var7 != null) {
            net.minecraft.scoreboard.i var8 = var1.SQ().Tp();
            net.minecraft.scoreboard.g var9 = var8.fr(var7);
            if (var9 != null && var8.a(var6, var9)) {
               net.minecraft.scoreboard.d var10 = var8.b(var6, var9);
               var10.gW(var3);
            }
         }
      }
   }

   public void f(net.minecraft.nbt.n var1) {
      if (var1.C("CommandStats", 10)) {
         net.minecraft.nbt.n var2 = var1.eQ("CommandStats");

         for (ad var6 : ad.values()) {
            String var7 = var6.SZ() + "Name";
            String var8 = var6.SZ() + "Objective";
            if (var2.C(var7, 8) && var2.C(var8, 8)) {
               String var9 = var2.eN(var7);
               String var10 = var2.eN(var8);
               a(this, var6, var9, var10);
            }
         }
      }
   }

   public void g(net.minecraft.nbt.n var1) {
      net.minecraft.nbt.n var2 = new net.minecraft.nbt.n();

      for (ad var6 : ad.values()) {
         String var7 = this.crA[var6.SY()];
         String var8 = this.crB[var6.SY()];
         if (var7 != null && var8 != null) {
            var2.R(var6.SZ() + "Name", var7);
            var2.R(var6.SZ() + "Objective", var8);
         }
      }

      if (!var2.aft()) {
         var1.b("CommandStats", var2);
      }
   }

   public static void a(ab var0, ad var1, String var2, String var3) {
      if (var2 != null && var2.length() != 0 && var3 != null && var3.length() != 0) {
         if (var0.crA == crz || var0.crB == crz) {
            var0.crA = new String[cry];
            var0.crB = new String[cry];
         }

         var0.crA[var1.SY()] = var2;
         var0.crB[var1.SY()] = var3;
      } else {
         a(var0, var1);
      }
   }

   private static void a(ab var0, ad var1) {
      if (var0.crA != crz && var0.crB != crz) {
         var0.crA[var1.SY()] = null;
         var0.crB[var1.SY()] = null;
         boolean var2 = true;

         for (ad var6 : ad.values()) {
            if (var0.crA[var6.SY()] != null && var0.crB[var6.SY()] != null) {
               var2 = false;
               break;
            }
         }

         if (var2) {
            var0.crA = crz;
            var0.crB = crz;
         }
      }
   }

   public void a(ab var1) {
      for (ad var5 : ad.values()) {
         a(this, var5, var1.crA[var5.SY()], var1.crB[var5.SY()]);
      }
   }
}
