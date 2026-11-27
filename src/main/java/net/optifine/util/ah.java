package net.optifine.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.client.resources.AbstractResourcePack;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.util.ResourceLocation;

public class ah {
   public static String[] as(String var0, String var1) {
      return b(new String[]{var0}, new String[]{var1});
   }

   public static String[] b(String[] var0, String[] var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      IResourcePack[] var3 = net.minecraft.src.a.aoA();

      for (int var4 = 0; var4 < var3.length; var4++) {
         IResourcePack var5 = var3[var4];
         String[] var6 = a(var5, var0, var1, null);
         var2.addAll(Arrays.asList(var6));
      }

      return var2.toArray(new String[var2.size()]);
   }

   public static String[] a(IResourcePack var0, String var1, String var2, String[] var3) {
      return a(var0, new String[]{var1}, new String[]{var2}, var3);
   }

   public static String[] a(IResourcePack var0, String[] var1, String[] var2) {
      return a(var0, var1, var2, null);
   }

   public static String[] a(IResourcePack var0, String[] var1, String[] var2, String[] var3) {
      if (var0 instanceof DefaultResourcePack) {
         return a(var0, var3);
      } else if (!(var0 instanceof AbstractResourcePack var4)) {
         net.minecraft.src.a.warn("Unknown resource pack type: " + var0);
         return new String[0];
      } else {
         File var5 = var4.cgc;
         if (var5 == null) {
            return new String[0];
         } else if (var5.isDirectory()) {
            return a(var5, "", var1, var2);
         } else if (var5.isFile()) {
            return a(var5, var1, var2);
         } else {
            net.minecraft.src.a.warn("Unknown resource pack file: " + var5);
            return new String[0];
         }
      }
   }

   private static String[] a(IResourcePack var0, String[] var1) {
      if (var1 == null) {
         return new String[0];
      } else {
         ArrayList var2 = new ArrayList();

         for (int var3 = 0; var3 < var1.length; var3++) {
            String var4 = var1[var3];
            ResourceLocation var5 = new ResourceLocation(var4);
            if (var0.s(var5)) {
               var2.add(var4);
            }
         }

         return var2.toArray(new String[var2.size()]);
      }
   }

   private static String[] a(File var0, String var1, String[] var2, String[] var3) {
      ArrayList var4 = new ArrayList();
      String var5 = "assets/minecraft/";
      File[] var6 = var0.listFiles();
      if (var6 == null) {
         return new String[0];
      } else {
         for (int var7 = 0; var7 < var6.length; var7++) {
            File var8 = var6[var7];
            if (var8.isFile()) {
               String var9 = var1 + var8.getName();
               if (var9.startsWith("assets/minecraft/")) {
                  var9 = var9.substring("assets/minecraft/".length());
                  if (aj.c(var9, var2) && aj.d(var9, var3)) {
                     var4.add(var9);
                  }
               }
            } else if (var8.isDirectory()) {
               String var12 = var1 + var8.getName() + "/";
               String[] var10 = a(var8, var12, var2, var3);
               var4.addAll(Arrays.asList(var10));
            }
         }

         return var4.toArray(new String[var4.size()]);
      }
   }

   private static String[] a(File var0, String[] var1, String[] var2) {
      ArrayList var3 = new ArrayList();
      String var4 = "assets/minecraft/";

      try {
         ZipFile var5 = new ZipFile(var0);
         Enumeration var6 = var5.entries();

         while (var6.hasMoreElements()) {
            ZipEntry var7 = (ZipEntry)var6.nextElement();
            String var8 = var7.getName();
            if (var8.startsWith("assets/minecraft/")) {
               var8 = var8.substring("assets/minecraft/".length());
               if (aj.c(var8, var1) && aj.d(var8, var2)) {
                  var3.add(var8);
               }
            }
         }

         var5.close();
         return var3.toArray(new String[var3.size()]);
      } catch (IOException var9) {
         var9.printStackTrace();
         return new String[0];
      }
   }

   private static boolean ke(String var0) {
      return var0.equals(var0.toLowerCase(Locale.ROOT));
   }

   public static Properties at(String var0, String var1) {
      ResourceLocation var2 = new ResourceLocation(var0);

      try {
         InputStream var3 = net.minecraft.src.a.u(var2);
         if (var3 == null) {
            return null;
         } else {
            af var4 = new af();
            var4.load(var3);
            var3.close();
            net.minecraft.src.a.fQ(var1 + ": Loading " + var0);
            return var4;
         }
      } catch (FileNotFoundException var5) {
         return null;
      } catch (IOException var6) {
         net.minecraft.src.a.warn(var1 + ": Error reading " + var0);
         return null;
      }
   }

   public static Properties c(InputStream var0, String var1) {
      if (var0 == null) {
         return null;
      } else {
         try {
            af var2 = new af();
            var2.load(var0);
            var0.close();
            return var2;
         } catch (FileNotFoundException var3) {
            return null;
         } catch (IOException var4) {
            return null;
         }
      }
   }
}
