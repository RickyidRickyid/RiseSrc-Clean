package net.optifine;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Properties;
import java.util.Random;
import net.minecraft.util.ResourceLocation;

public class aj {
   private static ak eeK = null;
   private static final Random eeL = new Random();

   public static ak aBE() {
      return eeK;
   }

   public static void jR() {
      eeK = null;
      String[] var0 = aBF();
      if (var0.length > 1) {
         Properties[] var1 = m(var0);
         int[] var2 = a(var1);
         int var3 = r(var2);
         String var4 = var0[var3];
         Object var5 = var1[var3];
         if (var5 == null) {
            var5 = var1[0];
         }

         if (var5 == null) {
            var5 = new net.optifine.util.af();
         }

         ak var6 = new ak(var4, (Properties)var5);
         eeK = var6;
      }
   }

   private static String[] aBF() {
      ArrayList var0 = new ArrayList();
      var0.add("textures/gui/title/background");

      for (int var1 = 0; var1 < 100; var1++) {
         String var2 = "optifine/gui/background" + var1;
         String var3 = var2 + "/panorama_0.png";
         ResourceLocation var4 = new ResourceLocation(var3);
         if (net.minecraft.src.a.F(var4)) {
            var0.add(var2);
         }
      }

      return var0.toArray(new String[var0.size()]);
   }

   private static Properties[] m(String[] var0) {
      Properties[] var1 = new Properties[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         String var3 = var0[var2];
         if (var2 == 0) {
            var3 = "optifine/gui";
         } else {
            net.minecraft.src.a.fQ("CustomPanorama: " + var3);
         }

         ResourceLocation var4 = new ResourceLocation(var3 + "/background.properties");

         try {
            InputStream var5 = net.minecraft.src.a.u(var4);
            if (var5 != null) {
               net.optifine.util.af var6 = new net.optifine.util.af();
               var6.load(var5);
               net.minecraft.src.a.fQ("CustomPanorama: " + var4.aum());
               var1[var2] = var6;
               var5.close();
            }
         } catch (IOException var7) {
         }
      }

      return var1;
   }

   private static int[] a(Properties[] var0) {
      int[] var1 = new int[var0.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         Properties var3 = var0[var2];
         if (var3 == null) {
            var3 = var0[0];
         }

         if (var3 == null) {
            var1[var2] = 1;
         } else {
            String var4 = var3.getProperty("weight", null);
            var1[var2] = net.minecraft.src.a.x(var4, 1);
         }
      }

      return var1;
   }

   private static int r(int[] var0) {
      int var1 = net.optifine.util.z.v(var0);
      int var2 = eeL.nextInt(var1);
      int var3 = 0;

      for (int var4 = 0; var4 < var0.length; var4++) {
         var3 += var0[var4];
         if (var3 > var2) {
            return var4;
         }
      }

      return var0.length - 1;
   }
}
