package net.minecraft.world.gen.layer;

import com.google.common.collect.Lists;
import java.util.List;

public class x {
   private static int dSU = 256;
   private static final List<int[]> dSV = Lists.newArrayList();
   private static final List<int[]> dSW = Lists.newArrayList();
   private static final List<int[]> dSX = Lists.newArrayList();
   private static final List<int[]> dSY = Lists.newArrayList();

   public static synchronized int[] iG(int var0) {
      if (var0 <= 256) {
         if (dSV.isEmpty()) {
            int[] var5 = new int[256];
            dSW.add(var5);
            return var5;
         } else {
            int[] var4 = dSV.remove(dSV.size() - 1);
            dSW.add(var4);
            return var4;
         }
      } else if (var0 > dSU) {
         dSU = var0;
         dSX.clear();
         dSY.clear();
         int[] var3 = new int[dSU];
         dSY.add(var3);
         return var3;
      } else if (dSX.isEmpty()) {
         int[] var2 = new int[dSU];
         dSY.add(var2);
         return var2;
      } else {
         int[] var1 = dSX.remove(dSX.size() - 1);
         dSY.add(var1);
         return var1;
      }
   }

   public static synchronized void azn() {
      if (!dSX.isEmpty()) {
         dSX.remove(dSX.size() - 1);
      }

      if (!dSV.isEmpty()) {
         dSV.remove(dSV.size() - 1);
      }

      dSX.addAll(dSY);
      dSV.addAll(dSW);
      dSY.clear();
      dSW.clear();
   }

   public static synchronized String azo() {
      return "cache: " + dSX.size() + ", tcache: " + dSV.size() + ", allocated: " + dSY.size() + ", tallocated: " + dSW.size();
   }
}
