package net.optifine.util;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import net.minecraft.util.ResourceLocation;

public class l {
   public static Properties Q(ResourceLocation var0) {
      String var1 = var0.aum();
      af var2 = new af();
      String var3 = ".png";
      if (!var1.endsWith(".png")) {
         return var2;
      } else {
         String var4 = var1.substring(0, var1.length() - ".png".length()) + ".properties";

         try {
            ResourceLocation var5 = new ResourceLocation(var0.aun(), var4);
            InputStream var6 = net.minecraft.src.a.d(net.minecraft.src.a.Cd(), var5);
            if (var6 == null) {
               return var2;
            }

            net.minecraft.src.a.co("Loading " + var4);
            var2.load(var6);
         } catch (FileNotFoundException var7) {
         } catch (IOException var8) {
            var8.printStackTrace();
         }

         return var2;
      }
   }

   public static void a(Properties var0, float[] var1) {
      for (Object var3 : var0.keySet()) {
         String var4 = (String)var3;
         String var5 = "width.";
         if (var4.startsWith("width.")) {
            String var6 = var4.substring("width.".length());
            int var7 = net.minecraft.src.a.x(var6, -1);
            if (var7 >= 0 && var7 < var1.length) {
               String var8 = var0.getProperty(var4);
               float var9 = net.minecraft.src.a.b(var8, -1.0F);
               if (var9 >= 0.0F) {
                  var1[var7] = var9;
               }
            }
         }
      }
   }

   public static float a(Properties var0, String var1, float var2) {
      String var3 = var0.getProperty(var1);
      if (var3 == null) {
         return var2;
      } else {
         float var4 = net.minecraft.src.a.b(var3, Float.MIN_VALUE);
         if (var4 == Float.MIN_VALUE) {
            net.minecraft.src.a.warn("Invalid value for " + var1 + ": " + var3);
            return var2;
         } else {
            return var4;
         }
      }
   }

   public static boolean b(Properties var0, String var1, boolean var2) {
      String var3 = var0.getProperty(var1);
      if (var3 == null) {
         return var2;
      } else {
         String var4 = var3.toLowerCase().trim();
         if (var4.equals("true") || var4.equals("on")) {
            return true;
         } else if (!var4.equals("false") && !var4.equals("off")) {
            net.minecraft.src.a.warn("Invalid value for " + var1 + ": " + var3);
            return var2;
         } else {
            return false;
         }
      }
   }

   public static ResourceLocation R(ResourceLocation var0) {
      if (!net.minecraft.src.a.apk()) {
         return var0;
      } else if (var0 == null) {
         return var0;
      } else if (!net.minecraft.src.a.anN()) {
         return var0;
      } else {
         String var1 = var0.aum();
         String var2 = "textures/";
         String var3 = "mcpatcher/";
         if (!var1.startsWith("textures/")) {
            return var0;
         } else {
            var1 = var1.substring("textures/".length());
            var1 = "mcpatcher/" + var1;
            ResourceLocation var4 = new ResourceLocation(var0.aun(), var1);
            return net.minecraft.src.a.e(net.minecraft.src.a.Cd(), var4) ? var4 : var0;
         }
      }
   }
}
