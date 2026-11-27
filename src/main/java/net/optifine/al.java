package net.optifine;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class al {
   private static am[][] eeV = null;

   public static void aX() {
      eeV = null;
   }

   public static void jR() {
      aX();
      if (net.minecraft.src.a.apj()) {
         eeV = aBO();
      }
   }

   private static am[][] aBO() {
      am[][] var0 = new am[10][0];
      String var1 = "mcpatcher/sky/world";
      int var2 = -1;

      for (int var3 = 0; var3 < var0.length; var3++) {
         String var4 = "mcpatcher/sky/world" + var3 + "/sky";
         ArrayList var5 = new ArrayList();

         for (int var6 = 1; var6 < 1000; var6++) {
            String var7 = var4 + var6 + ".properties";

            try {
               ResourceLocation var8 = new ResourceLocation(var7);
               InputStream var9 = net.minecraft.src.a.u(var8);
               if (var9 == null) {
                  break;
               }

               net.optifine.util.af var10 = new net.optifine.util.af();
               var10.load(var9);
               var9.close();
               net.minecraft.src.a.fQ("CustomSky properties: " + var7);
               String var11 = var4 + var6 + ".png";
               am var12 = new am(var10, var11);
               if (var12.ha(var7)) {
                  ResourceLocation var13 = new ResourceLocation(var12.ebk);
                  ITextureObject var14 = net.optifine.util.ak.k(var13);
                  if (var14 == null) {
                     net.minecraft.src.a.co("CustomSky: Texture not found: " + var13);
                  } else {
                     var12.efj = var14.LX();
                     var5.add(var12);
                     var9.close();
                  }
               }
            } catch (FileNotFoundException var15) {
               break;
            } catch (IOException var16) {
               var16.printStackTrace();
            }
         }

         if (var5.size() > 0) {
            am[] var19 = var5.toArray(new am[var5.size()]);
            var0[var3] = var19;
            var2 = var3;
         }
      }

      if (var2 < 0) {
         return null;
      } else {
         int var17 = var2 + 1;
         am[][] var18 = new am[var17][0];
         System.arraycopy(var0, 0, var18, 0, var18.length);
         return var18;
      }
   }

   public static void a(World var0, TextureManager var1, float var2) {
      if (eeV != null) {
         int var3 = var0.dGB.getDimensionId();
         if (var3 >= 0 && var3 < eeV.length) {
            am[] var4 = eeV[var3];
            if (var4 != null) {
               long var5 = var0.getWorldTime();
               int var7 = (int)(var5 % 24000L);
               float var8 = var0.bT(var2);
               float var9 = var0.ca(var2);
               float var10 = var0.bY(var2);
               if (var9 > 0.0F) {
                  var10 /= var9;
               }

               for (int var11 = 0; var11 < var4.length; var11++) {
                  am var12 = var4[var11];
                  if (var12.b(var0, var7)) {
                     var12.a(var0, var7, var8, var9, var10);
                  }
               }

               float var13 = 1.0F - var9;
               net.optifine.render.b.ch(var13);
            }
         }
      }
   }

   public static boolean r(World var0) {
      if (eeV == null) {
         return false;
      } else {
         int var1 = var0.dGB.getDimensionId();
         if (var1 >= 0 && var1 < eeV.length) {
            am[] var2 = eeV[var1];
            return var2 != null && var2.length > 0;
         } else {
            return false;
         }
      }
   }
}
