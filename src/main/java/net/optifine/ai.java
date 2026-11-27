package net.optifine;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Properties;
import java.util.Set;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

public class ai {
   private static ah[] eeI = null;
   private static int eeJ = 0;

   public static ah aBC() {
      if (eeI == null) {
         return null;
      } else {
         int var0 = net.minecraft.network.al.ddJ;
         int var1 = var0 - eeJ;
         ah var2 = null;
         if (var1 >= 0 && var1 < eeI.length) {
            var2 = eeI[var1];
         }

         return var2;
      }
   }

   public static void jR() {
      eeI = null;
      eeJ = 0;
      Pair var0 = aBD();
      eeI = (ah[])var0.getLeft();
      eeJ = (Integer)var0.getRight();
   }

   private static Pair<ah[], Integer> aBD() {
      String var0 = "optifine/gui/loading/background";
      String var1 = ".png";
      String[] var2 = net.optifine.util.ah.as("optifine/gui/loading/background", ".png");
      HashMap var3 = new HashMap();

      for (int var4 = 0; var4 < var2.length; var4++) {
         String var5 = var2[var4];
         String var6 = net.optifine.util.aj.j(var5, "optifine/gui/loading/background", ".png");
         int var7 = net.minecraft.src.a.x(var6, Integer.MIN_VALUE);
         if (var7 == Integer.MIN_VALUE) {
            warn("Invalid dimension ID: " + var6 + ", path: " + var5);
         } else {
            var3.put(var7, var5);
         }
      }

      Set var15 = var3.keySet();
      Integer[] var16 = var15.toArray(new Integer[var15.size()]);
      Arrays.sort((Object[])var16);
      if (var16.length <= 0) {
         return new ImmutablePair(null, 0);
      } else {
         String var17 = "optifine/gui/loading/loading.properties";
         Properties var18 = net.optifine.util.ah.at("optifine/gui/loading/loading.properties", "CustomLoadingScreens");
         int var8 = var16[0];
         int var9 = var16[var16.length - 1];
         int var10 = var9 - var8 + 1;
         ah[] var11 = new ah[var10];

         for (int var12 = 0; var12 < var16.length; var12++) {
            Integer var13 = var16[var12];
            String var14 = (String)var3.get(var13);
            var11[var13 - var8] = ah.a(var14, var13, var18);
         }

         return new ImmutablePair(var11, var8);
      }
   }

   public static void warn(String var0) {
      net.minecraft.src.a.warn("CustomLoadingScreen: " + var0);
   }

   public static void fQ(String var0) {
      net.minecraft.src.a.fQ("CustomLoadingScreen: " + var0);
   }
}
