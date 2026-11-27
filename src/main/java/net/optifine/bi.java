package net.optifine;

import java.util.BitSet;

public class bi {
   private static boolean dj;
   private static final BitSet ehD = new BitSet();
   private static final BitSet ehE = new BitSet();

   public static boolean bd() {
      return dj && !net.optifine.shaders.ah.eBu;
   }

   public static void jR() {
      dj = net.minecraft.src.a.apt().clI;
   }

   public static void jn(int var0) {
      ehD.set(var0);
   }

   public static void a(BitSet var0) {
      if (var0 != null) {
         ehD.or(var0);
      }
   }

   public static boolean jo(int var0) {
      return ehD.get(var0);
   }

   public static void aCw() {
      ehD.clear();
   }

   public static void jp(int var0) {
      if (var0 >= 0) {
         ehE.set(var0);
      }
   }

   public static boolean jq(int var0) {
      return var0 >= 0 && ehE.get(var0);
   }

   public static void aCx() {
      ehE.clear();
   }
}
