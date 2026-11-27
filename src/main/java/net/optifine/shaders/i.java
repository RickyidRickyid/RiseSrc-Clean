package net.optifine.shaders;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public class i {
   private static int[] eye = null;
   private static boolean exN;

   public static int jH(int var0) {
      if (eye == null) {
         return -1;
      } else {
         return var0 >= 0 && var0 < eye.length ? eye[var0] : -1;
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
         if (net.optifine.reflect.g.etB.aEm() && net.minecraft.src.a.Cd() == null) {
            net.minecraft.src.a.fQ("[Shaders] Delayed loading of entity mappings after resources are loaded");
            exN = true;
         } else {
            ArrayList var1 = new ArrayList();
            String var2 = "/shaders/entity.properties";
            InputStream var3 = var0.iB("/shaders/entity.properties");
            if (var3 != null) {
               b(var3, "/shaders/entity.properties", var1);
            }

            U(var1);
            if (var1.size() > 0) {
               eye = V(var1);
            }
         }
      }
   }

   private static void U(List<Integer> var0) {
      String[] var1 = net.optifine.reflect.l.aEt();

      for (int var2 = 0; var2 < var1.length; var2++) {
         String var3 = var1[var2];

         try {
            ResourceLocation var4 = new ResourceLocation(var3, "shaders/entity.properties");
            InputStream var5 = net.minecraft.src.a.u(var4);
            b(var5, var4.toString(), var0);
         } catch (IOException var6) {
         }
      }
   }

   private static void b(InputStream var0, String var1, List<Integer> var2) {
      if (var0 != null) {
         try {
            var0 = net.optifine.shaders.config.d.b(var0, var1);
            net.optifine.util.af var3 = new net.optifine.util.af();
            var3.load(var0);
            var0.close();
            net.minecraft.src.a.fQ("[Shaders] Parsing entity mappings: " + var1);
            net.optifine.config.a var4 = new net.optifine.config.a("Shaders");

            for (Object var6 : var3.keySet()) {
               String var7 = (String)var6;
               String var8 = var3.getProperty(var7);
               String var9 = "entity.";
               if (!var7.startsWith("entity.")) {
                  net.minecraft.src.a.warn("[Shaders] Invalid entity ID: " + var7);
               } else {
                  String var10 = net.optifine.util.aj.ax(var7, "entity.");
                  int var11 = net.minecraft.src.a.x(var10, -1);
                  if (var11 < 0) {
                     net.minecraft.src.a.warn("[Shaders] Invalid entity alias ID: " + var11);
                  } else {
                     int[] var12 = var4.hX(var8);
                     if (var12 != null && var12.length >= 1) {
                        for (int var13 = 0; var13 < var12.length; var13++) {
                           int var14 = var12[var13];
                           a(var2, var14, var11);
                        }
                     } else {
                        net.minecraft.src.a.warn("[Shaders] Invalid entity ID mapping: " + var7 + "=" + var8);
                     }
                  }
               }
            }
         } catch (IOException var15) {
            net.minecraft.src.a.warn("[Shaders] Error reading: " + var1);
         }
      }
   }

   private static void a(List<Integer> var0, int var1, int var2) {
      while (var0.size() <= var1) {
         var0.add(-1);
      }

      var0.set(var1, var2);
   }

   private static int[] V(List<Integer> var0) {
      int[] var1 = new int[var0.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = (Integer)var0.get(var2);
      }

      return var1;
   }

   public static void aX() {
      eye = null;
   }
}
