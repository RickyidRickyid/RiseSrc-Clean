package hackclient.rise;

import lombok.Generated;

public final class ain implements aeh {
   public static void ad(double var0) {
      a(aio.aRL, var0, true, true);
   }

   public static void a(aio var0, double var1, boolean var3, boolean var4) {
      if ((!var3 || aHu.bki.aO) && (!var4 || aHu.bki.cxN == 0)) {
         double var5 = aHu.bki.gW;
         double var7 = aHu.bki.gX;
         double var9 = aHu.bki.gY;
         double var11 = 3.1;
         if (aHu.bki.a(net.minecraft.potion.a.djT)) {
            int var13 = aHu.bki.b(net.minecraft.potion.a.djT).ajR();
            var11 += (double)((float)(var13 + 1));
         }

         int var15 = (int)Math.ceil(var11 / var1);

         for (int var14 = 0; var14 < var15; var14++) {
            switch (var0) {
               case aRK:
                  ahu.m(new net.minecraft.network.play.client.h(var5, var7 + var1, var9, aHu.bki.pn, aHu.bki.po, false));
                  ahu.m(new net.minecraft.network.play.client.h(var5, var7, var9, aHu.bki.pn, aHu.bki.po, false));
                  break;
               case aRL:
                  ahu.m(new net.minecraft.network.play.client.f(var5, var7 + var1, var9, false));
                  ahu.m(new net.minecraft.network.play.client.f(var5, var7, var9, false));
            }
         }

         ahu.m(new net.minecraft.network.play.client.e(true));
      }
   }

   public static void a(aio var0, double var1, int var3, boolean var4, boolean var5) {
      if ((!var4 || aHu.bki.aO) && (!var5 || aHu.bki.cxN == 0)) {
         double var6 = aHu.bki.gW;
         double var8 = aHu.bki.gX;
         double var10 = aHu.bki.gY;

         for (int var12 = 0; var12 < var3; var12++) {
            switch (var0) {
               case aRK:
                  ahu.m(new net.minecraft.network.play.client.h(var6, var8 + var1, var10, aHu.bki.pn, aHu.bki.po, false));
                  ahu.m(new net.minecraft.network.play.client.h(var6, var8, var10, aHu.bki.pn, aHu.bki.po, false));
                  break;
               case aRL:
                  ahu.m(new net.minecraft.network.play.client.f(var6, var8 + var1, var10, false));
                  ahu.m(new net.minecraft.network.play.client.f(var6, var8, var10, false));
            }
         }

         ahu.m(new net.minecraft.network.play.client.e(true));
      }
   }

   @Generated
   private ain() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
