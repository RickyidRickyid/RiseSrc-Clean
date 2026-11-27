package net.optifine;

import hackclient.rise.aeh;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Properties;
import javax.imageio.ImageIO;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.util.ResourceLocation;

public class bm implements aeh {
   private static bk[] eij = null;
   private static int cdt = 0;
   private static int cdu = 0;

   public static void aX() {
      eij = null;
   }

   public static void jR() {
      eij = null;
      cdt = 0;
      IResourcePack[] var0 = net.minecraft.src.a.aoA();
      eij = a(var0);
      Pf();
   }

   public static void Pf() {
      if (eij != null && net.minecraft.src.a.ape()) {
         int var0 = 0;

         for (bk var4 : eij) {
            var4.aCB();
            if (var4.bd()) {
               var0++;
            }
         }

         int var5 = net.minecraft.src.a.BL().bkr.avc;
         if (var5 != cdu) {
            cdt = var0;
            cdu = var5;
         }

         if (bi.bd()) {
            bi.aCx();
         }
      } else {
         cdt = 0;
      }
   }

   private static bk[] a(IResourcePack[] var0) {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < var0.length; var2++) {
         IResourcePack var3 = var0[var2];
         bk[] var4 = f(var3);
         if (var4 != null) {
            var1.addAll(Arrays.asList(var4));
         }
      }

      return var1.toArray(new bk[var1.size()]);
   }

   private static bk[] f(IResourcePack var0) {
      String[] var1 = net.optifine.util.ah.a(var0, "mcpatcher/anim/", ".properties", null);
      if (var1.length <= 0) {
         return null;
      } else {
         ArrayList var2 = new ArrayList();

         for (int var3 = 0; var3 < var1.length; var3++) {
            String var4 = var1[var3];
            net.minecraft.src.a.fQ("Texture animation: " + var4);

            try {
               ResourceLocation var5 = new ResourceLocation(var4);
               InputStream var6 = var0.r(var5);
               net.optifine.util.af var7 = new net.optifine.util.af();
               var7.load(var6);
               bk var8 = a(var7, var5);
               if (var8 != null) {
                  ResourceLocation var9 = new ResourceLocation(var8.aCD());
                  if (net.minecraft.src.a.H(var9) != var0) {
                     net.minecraft.src.a.fQ("Skipped: " + var4 + ", target texture not loaded from same resource pack");
                  } else {
                     var2.add(var8);
                  }
               }
            } catch (FileNotFoundException var10) {
               net.minecraft.src.a.warn("File not found: " + var10.getMessage());
            } catch (IOException var11) {
               var11.printStackTrace();
            }
         }

         return var2.toArray(new bk[var2.size()]);
      }
   }

   private static bk a(Properties var0, ResourceLocation var1) {
      String var2 = var0.getProperty("from");
      String var3 = var0.getProperty("to");
      int var4 = net.minecraft.src.a.x(var0.getProperty("x"), -1);
      int var5 = net.minecraft.src.a.x(var0.getProperty("y"), -1);
      int var6 = net.minecraft.src.a.x(var0.getProperty("w"), -1);
      int var7 = net.minecraft.src.a.x(var0.getProperty("h"), -1);
      if (var2 == null || var3 == null) {
         net.minecraft.src.a.warn("TextureAnimation: Source or target texture not specified");
         return null;
      } else if (var4 >= 0 && var5 >= 0 && var6 >= 0 && var7 >= 0) {
         var2 = var2.trim();
         var3 = var3.trim();
         String var8 = net.optifine.util.ak.kh(var1.aum());
         var2 = net.optifine.util.ak.M(var2, var8);
         var3 = net.optifine.util.ak.M(var3, var8);
         byte[] var9 = L(var2, var6);
         if (var9 == null) {
            net.minecraft.src.a.warn("TextureAnimation: Source texture not found: " + var3);
            return null;
         } else {
            int var10 = var9.length / 4;
            int var11 = var10 / (var6 * var7);
            int var12 = var11 * var6 * var7;
            if (var10 != var12) {
               net.minecraft.src.a.warn(
                  "TextureAnimation: Source texture has invalid number of frames: " + var2 + ", frames: " + (float)var10 / (float)(var6 * var7)
               );
               return null;
            } else {
               ResourceLocation var13 = new ResourceLocation(var3);

               try {
                  InputStream var14 = net.minecraft.src.a.u(var13);
                  if (var14 == null) {
                     net.minecraft.src.a.warn("TextureAnimation: Target texture not found: " + var3);
                     return null;
                  } else {
                     BufferedImage var15 = k(var14);
                     if (var4 + var6 <= var15.getWidth() && var5 + var7 <= var15.getHeight()) {
                        return new bk(var2, var9, var3, var13, var4, var5, var6, var7, var0);
                     } else {
                        net.minecraft.src.a.warn("TextureAnimation: Animation coordinates are outside the target texture: " + var3);
                        return null;
                     }
                  }
               } catch (IOException var17) {
                  net.minecraft.src.a.warn("TextureAnimation: Target texture not found: " + var3);
                  return null;
               }
            }
         }
      } else {
         net.minecraft.src.a.warn("TextureAnimation: Invalid coordinates");
         return null;
      }
   }

   private static byte[] L(String var0, int var1) {
      byte[] var2 = M(var0, var1);
      if (var2 == null) {
         var2 = M("/anim" + var0, var1);
      }

      return var2;
   }

   private static byte[] M(String var0, int var1) {
      net.minecraft.client.settings.a var2 = net.minecraft.src.a.apt();

      try {
         ResourceLocation var3 = new ResourceLocation(var0);
         InputStream var4 = net.minecraft.src.a.u(var3);
         if (var4 == null) {
            return null;
         } else {
            BufferedImage var5 = k(var4);
            var4.close();
            if (var5 == null) {
               return null;
            } else {
               if (var1 > 0 && var5.getWidth() != var1) {
                  double var6 = (double)(var5.getHeight() / var5.getWidth());
                  int var8 = (int)((double)var1 * var6);
                  var5 = a(var5, var1, var8);
               }

               int var20 = var5.getWidth();
               int var7 = var5.getHeight();
               int[] var21 = new int[var20 * var7];
               byte[] var9 = new byte[var20 * var7 * 4];
               var5.getRGB(0, 0, var20, var7, var21, 0, var20);

               for (int var10 = 0; var10 < var21.length; var10++) {
                  int var11 = var21[var10] >> 24 & 0xFF;
                  int var12 = var21[var10] >> 16 & 0xFF;
                  int var13 = var21[var10] >> 8 & 0xFF;
                  int var14 = var21[var10] & 0xFF;
                  if (var2 != null && var2.cjR) {
                     int var15 = (var12 * 30 + var13 * 59 + var14 * 11) / 100;
                     int var16 = (var12 * 30 + var13 * 70) / 100;
                     int var17 = (var12 * 30 + var14 * 70) / 100;
                     var12 = var15;
                     var13 = var16;
                     var14 = var17;
                  }

                  var9[var10 * 4 + 0] = (byte)var12;
                  var9[var10 * 4 + 1] = (byte)var13;
                  var9[var10 * 4 + 2] = (byte)var14;
                  var9[var10 * 4 + 3] = (byte)var11;
               }

               return var9;
            }
         }
      } catch (FileNotFoundException var18) {
         return null;
      } catch (Exception var19) {
         var19.printStackTrace();
         return null;
      }
   }

   private static BufferedImage k(InputStream var0) {
      BufferedImage var1 = ImageIO.read(var0);
      var0.close();
      return var1;
   }

   private static BufferedImage a(BufferedImage var0, int var1, int var2) {
      BufferedImage var3 = new BufferedImage(var1, var2, 2);
      Graphics2D var4 = var3.createGraphics();
      var4.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
      var4.drawImage(var0, 0, 0, var1, var2, null);
      return var3;
   }

   public static int Pm() {
      return eij == null ? 0 : eij.length;
   }

   public static int Pn() {
      return cdt;
   }
}
