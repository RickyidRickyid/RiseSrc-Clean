package net.optifine.shaders;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public class b {
   private static a[][] exL = null;
   private static net.optifine.util.af exM = null;
   private static boolean exN;

   public static int bL(int var0, int var1) {
      if (exL == null) {
         return var0;
      } else if (var0 >= 0 && var0 < exL.length) {
         a[] var2 = exL[var0];
         if (var2 == null) {
            return var0;
         } else {
            for (int var3 = 0; var3 < var2.length; var3++) {
               a var4 = var2[var3];
               if (var4.bJ(var0, var1)) {
                  return var4.aEZ();
               }
            }

            return var0;
         }
      } else {
         return var0;
      }
   }

   public static void aCm() {
      if (exN) {
         exN = false;
         a(ah.aFM());
      }
   }

   public static void a(m var0) {
      aX();
      if (var0 != null) {
         if (net.optifine.reflect.g.etB.aEm() && net.minecraft.client.d.BL().Ce() == null) {
            net.minecraft.src.a.fQ("[Shaders] Delayed loading of block mappings after resources are loaded");
            exN = true;
         } else {
            ArrayList var1 = new ArrayList();
            String var2 = "/shaders/block.properties";
            InputStream var3 = var0.iB("/shaders/block.properties");
            if (var3 != null) {
               a(var3, "/shaders/block.properties", var1);
            }

            S(var1);
            if (var1.size() > 0) {
               exL = T(var1);
            }
         }
      }
   }

   private static void S(List<List<a>> var0) {
      String[] var1 = net.optifine.reflect.l.aEt();

      for (int var2 = 0; var2 < var1.length; var2++) {
         String var3 = var1[var2];

         try {
            ResourceLocation var4 = new ResourceLocation(var3, "shaders/block.properties");
            InputStream var5 = net.minecraft.src.a.u(var4);
            a(var5, var4.toString(), var0);
         } catch (IOException var6) {
         }
      }
   }

   private static void a(InputStream var0, String var1, List<List<a>> var2) {
      if (var0 != null) {
         try {
            var0 = net.optifine.shaders.config.d.b(var0, var1);
            net.optifine.util.af var3 = new net.optifine.util.af();
            var3.load(var0);
            var0.close();
            net.minecraft.src.a.fQ("[Shaders] Parsing block mappings: " + var1);
            net.optifine.config.a var4 = new net.optifine.config.a("Shaders");

            for (Object var6 : var3.keySet()) {
               String var7 = (String)var6;
               String var8 = var3.getProperty(var7);
               if (var7.startsWith("layer.")) {
                  if (exM == null) {
                     exM = new net.optifine.util.af();
                  }

                  exM.put(var7, var8);
               } else {
                  String var9 = "block.";
                  if (!var7.startsWith("block.")) {
                     net.minecraft.src.a.warn("[Shaders] Invalid block ID: " + var7);
                  } else {
                     String var10 = net.optifine.util.aj.ax(var7, "block.");
                     int var11 = net.minecraft.src.a.x(var10, -1);
                     if (var11 < 0) {
                        net.minecraft.src.a.warn("[Shaders] Invalid block ID: " + var7);
                     } else {
                        net.optifine.config.j[] var12 = var4.hL(var8);
                        if (var12 != null && var12.length >= 1) {
                           a var13 = new a(var11, var12);
                           a(var2, var13);
                        } else {
                           net.minecraft.src.a.warn("[Shaders] Invalid block ID mapping: " + var7 + "=" + var8);
                        }
                     }
                  }
               }
            }
         } catch (IOException var14) {
            net.minecraft.src.a.warn("[Shaders] Error reading: " + var1);
         }
      }
   }

   private static void a(List<List<a>> var0, a var1) {
      int[] var2 = var1.aBk();

      for (int var3 = 0; var3 < var2.length; var3++) {
         int var4 = var2[var3];

         while (var4 >= var0.size()) {
            var0.add(null);
         }

         Object var5 = (List)var0.get(var4);
         if (var5 == null) {
            var5 = new ArrayList();
            var0.set(var4, var5);
         }

         a var6 = new a(var1.aEZ(), var1.jG(var4));
         var5.add(var6);
      }
   }

   private static a[][] T(List<List<a>> var0) {
      a[][] var1 = new a[var0.size()][];

      for (int var2 = 0; var2 < var1.length; var2++) {
         List var3 = (List)var0.get(var2);
         if (var3 != null) {
            var1[var2] = var3.toArray(new a[var3.size()]);
         }
      }

      return var1;
   }

   public static net.optifine.util.af aFa() {
      return exM;
   }

   public static void aX() {
      exL = null;
      exM = null;
   }
}
