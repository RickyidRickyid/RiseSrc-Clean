package net.optifine.util;

import java.lang.reflect.Array;
import java.util.ArrayDeque;
import net.minecraft.block.state.IBlockState;

public class e {
   private static final ArrayDeque<int[]> ePR = new ArrayDeque<>();
   private static final int ePS = 10;

   private static synchronized int[] kt(int var0) {
      int[] var1 = ePR.pollLast();
      if (var1 == null || var1.length < var0) {
         var1 = new int[var0];
      }

      return var1;
   }

   public static synchronized void s(int[] var0) {
      if (ePR.size() < 10) {
         ePR.add(var0);
      }
   }

   public static void main(String[] var0) {
      short var1 = 4096;
      int var2 = 500000;
      bX(4096, 500000);
      bW(4096, 500000);
      bZ(4096, 500000);
      bY(4096, 500000);
      a(IBlockState.class, 4096, 500000);
      long var3 = bX(4096, 500000);
      long var5 = bW(4096, 500000);
      long var7 = bZ(4096, 500000);
      long var9 = bY(4096, 500000);
      long var11 = a(IBlockState.class, 4096, 500000);
      net.minecraft.src.a.fQ("New: " + var3);
      net.minecraft.src.a.fQ("Clone: " + var5);
      net.minecraft.src.a.fQ("NewObj: " + var7);
      net.minecraft.src.a.fQ("CloneObj: " + var9);
      net.minecraft.src.a.fQ("NewObjDyn: " + var11);
   }

   private static long bW(int var0, int var1) {
      long var2 = System.currentTimeMillis();
      int[] var4 = new int[var0];

      for (int var5 = 0; var5 < var1; var5++) {
         int[] var6 = (int[])var4.clone();
      }

      long var7 = System.currentTimeMillis();
      return var7 - var2;
   }

   private static long bX(int var0, int var1) {
      long var2 = System.currentTimeMillis();

      for (int var4 = 0; var4 < var1; var4++) {
         int[] var5 = (int[])Array.newInstance(int.class, var0);
      }

      long var6 = System.currentTimeMillis();
      return var6 - var2;
   }

   private static long bY(int var0, int var1) {
      long var2 = System.currentTimeMillis();
      IBlockState[] var4 = new IBlockState[var0];

      for (int var5 = 0; var5 < var1; var5++) {
         IBlockState[] var6 = (IBlockState[])var4.clone();
      }

      long var7 = System.currentTimeMillis();
      return var7 - var2;
   }

   private static long bZ(int var0, int var1) {
      long var2 = System.currentTimeMillis();

      for (int var4 = 0; var4 < var1; var4++) {
         IBlockState[] var5 = new IBlockState[var0];
      }

      long var6 = System.currentTimeMillis();
      return var6 - var2;
   }

   private static long a(Class var0, int var1, int var2) {
      long var3 = System.currentTimeMillis();

      for (int var5 = 0; var5 < var2; var5++) {
         Object[] var6 = (Object[])Array.newInstance(var0, var1);
      }

      long var7 = System.currentTimeMillis();
      return var7 - var3;
   }
}
