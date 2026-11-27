package net.optifine.util;

import java.lang.reflect.Field;
import java.util.ArrayList;

public class f {
   private static final net.optifine.reflect.h ePT = new net.optifine.reflect.h(net.minecraft.world.chunk.a.class);
   private static final net.optifine.reflect.j ePU = aJK();
   private static final net.optifine.reflect.j ePV = new net.optifine.reflect.j(ePT, int[].class, 0);

   public static boolean d(net.minecraft.world.chunk.a var0) {
      return net.optifine.reflect.g.a(var0, ePU, true);
   }

   public static int a(net.minecraft.world.chunk.a var0, net.minecraft.util.b var1) {
      int[] var2 = (int[])net.optifine.reflect.g.a(var0, ePV);
      if (var2 != null && var2.length == 256) {
         int var3 = var1.xf() & 15;
         int var4 = var1.xj() & 15;
         int var5 = var3 | var4 << 4;
         int var6 = var2[var5];
         if (var6 >= 0) {
            return var6;
         } else {
            net.minecraft.util.b var7 = var0.aS(var1);
            return var7.xg();
         }
      } else {
         return -1;
      }
   }

   private static net.optifine.reflect.j aJK() {
      try {
         net.minecraft.world.chunk.a var0 = new net.minecraft.world.chunk.a(null, 0, 0);
         ArrayList var1 = new ArrayList();
         ArrayList var2 = new ArrayList();
         Field[] var3 = net.minecraft.world.chunk.a.class.getDeclaredFields();

         for (int var4 = 0; var4 < var3.length; var4++) {
            Field var5 = var3[var4];
            if (var5.getType() == boolean.class) {
               var5.setAccessible(true);
               var1.add(var5);
               var2.add(var5.get(var0));
            }
         }

         var0.cE(false);
         ArrayList var13 = new ArrayList();

         for (Object var6 : var1) {
            Field var7 = (Field)var6;
            var13.add(var7.get(var0));
         }

         var0.cE(true);
         ArrayList var15 = new ArrayList();

         for (Object var18 : var1) {
            Field var8 = (Field)var18;
            var15.add(var8.get(var0));
         }

         ArrayList var17 = new ArrayList();

         for (int var19 = 0; var19 < var1.size(); var19++) {
            Field var21 = (Field)var1.get(var19);
            Boolean var9 = (Boolean)var13.get(var19);
            Boolean var10 = (Boolean)var15.get(var19);
            if (!var9 && var10) {
               var17.add(var21);
               Boolean var11 = (Boolean)var2.get(var19);
               var21.set(var0, var11);
            }
         }

         if (var17.size() == 1) {
            Field var20 = (Field)var17.get(0);
            return new net.optifine.reflect.j(var20);
         }
      } catch (Exception var12) {
         net.minecraft.src.a.warn(var12.getClass().getName() + " " + var12.getMessage());
      }

      net.minecraft.src.a.warn("Error finding Chunk.hasEntities");
      return new net.optifine.reflect.j(new net.optifine.reflect.h(net.minecraft.world.chunk.a.class), "hasEntities");
   }
}
