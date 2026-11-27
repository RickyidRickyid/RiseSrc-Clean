package net.optifine.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class w {
   public static void main(String[] var0) {
      t var1 = new t();
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      Random var4 = new Random();
      byte var5 = 100;

      for (int var6 = 0; var6 < 100; var6++) {
         net.optifine.render.h var7 = new net.optifine.render.h();
         var7.setPosition(var6);
         var2.add(var7);
      }

      for (int var11 = 0; var11 < 100000; var11++) {
         b(var2, var3, 100);
         a(var1, var3.size());
         if (var11 % 5 == 0) {
            b(var1);
         }

         if (var4.nextBoolean()) {
            if (!var2.isEmpty()) {
               net.optifine.render.h var12 = (net.optifine.render.h)var2.get(var4.nextInt(var2.size()));
               v var8 = var12.aEU();
               if (var4.nextBoolean()) {
                  var1.a(var8);
                  fQ("Add first: " + var12.getPosition());
               } else if (var4.nextBoolean()) {
                  var1.b(var8);
                  fQ("Add last: " + var12.getPosition());
               } else {
                  if (var3.isEmpty()) {
                     continue;
                  }

                  net.optifine.render.h var9 = (net.optifine.render.h)var3.get(var4.nextInt(var3.size()));
                  v var10 = var9.aEU();
                  var1.a(var10, var8);
                  fQ("Add after: " + var9.getPosition() + ", " + var12.getPosition());
               }

               var2.remove(var12);
               var3.add(var12);
            }
         } else if (!var3.isEmpty()) {
            net.optifine.render.h var13 = (net.optifine.render.h)var3.get(var4.nextInt(var3.size()));
            v var14 = var13.aEU();
            var1.c(var14);
            fQ("Remove: " + var13.getPosition());
            var3.remove(var13);
            var2.add(var13);
         }
      }
   }

   private static void b(t<net.optifine.render.h> var0) {
      StringBuffer var1 = new StringBuffer();
      var0.iterator().forEachRemaining(var1x -> {
         if (var1x.aJV() != null) {
            net.optifine.render.h var3 = (net.optifine.render.h)var1x.aJV();
            if (var1.length() > 0) {
               var1.append(", ");
            }

            var1.append(var3.getPosition());
         }
      });
      fQ("List: " + var1);
   }

   private static void a(t<net.optifine.render.h> var0, int var1) {
      if (var0.getSize() != var1) {
         throw new RuntimeException("Wrong size, linked: " + var0.getSize() + ", used: " + var1);
      } else {
         int var2 = 0;

         for (v var3 = var0.aJS(); var3 != null; var3 = var3.aJX()) {
            var2++;
         }

         if (var0.getSize() != var2) {
            throw new RuntimeException("Wrong count, linked: " + var0.getSize() + ", count: " + var2);
         } else {
            int var5 = 0;

            for (v var4 = var0.aJT(); var4 != null; var4 = var4.aJW()) {
               var5++;
            }

            if (var0.getSize() != var5) {
               throw new RuntimeException("Wrong count back, linked: " + var0.getSize() + ", count: " + var5);
            }
         }
      }
   }

   private static void b(List<net.optifine.render.h> var0, List<net.optifine.render.h> var1, int var2) {
      int var3 = var0.size() + var1.size();
      if (var3 != var2) {
         throw new RuntimeException("Total size: " + var3);
      }
   }

   private static void fQ(String var0) {
      System.out.println(var0);
   }
}
