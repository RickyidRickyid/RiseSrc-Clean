package net.optifine.shaders;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageIO;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.LayeredTexture;
import net.minecraft.client.renderer.texture.Stitcher;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class ak {
   public static final int eIG = 1048576;
   public static ByteBuffer bTn = BufferUtils.createByteBuffer(4194304);
   public static IntBuffer eIH = bTn.asIntBuffer();
   public static int[] dbN = new int[1048576];
   public static final int eII = 0;
   public static final int eIJ = -8421377;
   public static final int eIK = 0;
   public static Map<Integer, r> eIL = new HashMap<>();
   public static TextureMap eIM = null;
   public static TextureAtlasSprite eIN = null;
   public static r eIO = null;
   public static r eIP = null;
   public static int eIQ = 0;
   public static String cco = null;
   public static IResourceManager eIR = null;

   public static IntBuffer kh(int var0) {
      if (eIH.capacity() < var0) {
         int var1 = kj(var0);
         bTn = BufferUtils.createByteBuffer(var1 * 4);
         eIH = bTn.asIntBuffer();
      }

      return eIH;
   }

   public static int[] ki(int var0) {
      if (dbN == null) {
         dbN = new int[1048576];
      }

      if (dbN.length < var0) {
         dbN = new int[kj(var0)];
      }

      return dbN;
   }

   public static int kj(int var0) {
      int var1 = var0 - 1;
      var1 |= var1 >> 1;
      var1 |= var1 >> 2;
      var1 |= var1 >> 4;
      var1 |= var1 >> 8;
      var1 |= var1 >> 16;
      return var1 + 1;
   }

   public static int gN(int var0) {
      int var1 = 0;
      if ((var0 & -65536) != 0) {
         var1 += 16;
         var0 >>= 16;
      }

      if ((var0 & 0xFF00) != 0) {
         var1 += 8;
         var0 >>= 8;
      }

      if ((var0 & 240) != 0) {
         var1 += 4;
         var0 >>= 4;
      }

      if ((var0 & 6) != 0) {
         var1 += 2;
         var0 >>= 2;
      }

      if ((var0 & 2) != 0) {
         var1++;
      }

      return var1;
   }

   public static IntBuffer bQ(int var0, int var1) {
      int[] var2 = ki(var0);
      IntBuffer var3 = kh(var0);
      Arrays.fill(dbN, 0, var0, var1);
      eIH.put(dbN, 0, var0);
      return eIH;
   }

   public static int[] kk(int var0) {
      int[] var1 = new int[var0 * 3];
      Arrays.fill(var1, 0, var0, 0);
      Arrays.fill(var1, var0, var0 * 2, -8421377);
      Arrays.fill(var1, var0 * 2, var0 * 3, 0);
      return var1;
   }

   public static int[] bR(int var0, int var1) {
      int[] var2 = new int[var0 * 3];
      Arrays.fill(var2, 0, var0, var1);
      Arrays.fill(var2, var0, var0 * 2, -8421377);
      Arrays.fill(var2, var0 * 2, var0 * 3, 0);
      return var2;
   }

   public static r a(AbstractTexture var0) {
      r var1 = var0.cbG;
      if (var1 == null) {
         int var2 = var0.LX();
         var1 = eIL.get(var2);
         if (var1 == null) {
            var1 = new r(var2, GL11.glGenTextures(), GL11.glGenTextures());
            eIL.put(var2, var1);
         }

         var0.cbG = var1;
      }

      return var1;
   }

   public static void a(AbstractTexture var0, int var1) {
      r var2 = var0.cbG;
      if (var2 != null) {
         var0.cbG = null;
         eIL.remove(var2.qP);
         GlStateManager.cO(var2.eyM);
         GlStateManager.cO(var2.eyN);
         if (var2.qP != var1) {
            w.iJ("Error : MultiTexID.base mismatch: " + var2.qP + ", texid: " + var1);
            GlStateManager.cO(var2.qP);
         }
      }
   }

   public static void bS(int var0, int var1) {
      if (ah.eBq && GlStateManager.KM() == 33984) {
         GlStateManager.cN(33986);
         GlStateManager.ap(var0);
         GlStateManager.cN(33987);
         GlStateManager.ap(var1);
         GlStateManager.cN(33984);
      }
   }

   public static void a(r var0) {
      bS(var0.eyM, var0.eyN);
   }

   public static void am(int var0, int var1, int var2) {
      if (ah.eBq && GlStateManager.KM() == 33984) {
         GlStateManager.cN(33986);
         GlStateManager.ap(var1);
         GlStateManager.cN(33987);
         GlStateManager.ap(var2);
         GlStateManager.cN(33984);
      }

      GlStateManager.ap(var0);
   }

   public static void b(r var0) {
      eIP = var0;
      if (ah.eBq && GlStateManager.KM() == 33984) {
         if (ah.eGu) {
            GlStateManager.cN(33986);
            GlStateManager.ap(var0.eyM);
         }

         if (ah.eGv) {
            GlStateManager.cN(33987);
            GlStateManager.ap(var0.eyN);
         }

         GlStateManager.cN(33984);
      }

      GlStateManager.ap(var0.qP);
   }

   public static void b(ITextureObject var0) {
      int var1 = var0.LX();
      b(var0.Ow());
      if (GlStateManager.KM() == 33984) {
         int var2 = ah.eCK;
         int var3 = ah.eCL;
         if (var0 instanceof TextureMap) {
            ah.eCK = ((TextureMap)var0).cdr;
            ah.eCL = ((TextureMap)var0).cds;
         } else {
            ah.eCK = 0;
            ah.eCL = 0;
         }

         if (ah.eCK != var2 || ah.eCL != var3) {
            ah.eEv.bU(ah.eCK, ah.eCL);
         }
      }
   }

   public static void b(TextureManager var0, ResourceLocation var1) {
      TextureMap var2 = (TextureMap)var0.k(var1);
      ah.eCK = var2.cdr;
      ah.eCL = var2.cds;
      b(eIO = var2.Ow());
   }

   public static void kl(int var0) {
      r var1 = eIL.get(var0);
      b(var1);
   }

   public static void a(int var0, int var1, int var2, DynamicTexture var3) {
      r var4 = var3.Ow();
      int[] var5 = var3.Oy();
      int var6 = var1 * var2;
      Arrays.fill(var5, var6, var6 * 2, -8421377);
      Arrays.fill(var5, var6 * 2, var6 * 3, 0);
      TextureUtil.x(var4.qP, var1, var2);
      TextureUtil.g(false, false);
      TextureUtil.aw(false);
      TextureUtil.x(var4.eyM, var1, var2);
      TextureUtil.g(false, false);
      TextureUtil.aw(false);
      TextureUtil.x(var4.eyN, var1, var2);
      TextureUtil.g(false, false);
      TextureUtil.aw(false);
      GlStateManager.ap(var4.qP);
   }

   public static void a(int var0, int[] var1, int var2, int var3, DynamicTexture var4) {
      r var5 = var4.Ow();
      GlStateManager.ap(var5.qP);
      a(var1, var2, var3, 0, 0, 0);
      GlStateManager.ap(var5.eyM);
      a(var1, var2, var3, 0, 0, 1);
      GlStateManager.ap(var5.eyN);
      a(var1, var2, var3, 0, 0, 2);
      GlStateManager.ap(var5.qP);
   }

   public static void a(int[] var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = var1 * var2;
      IntBuffer var7 = kh(var6);
      var7.clear();
      int var8 = var5 * var6;
      if (var0.length >= var8 + var6) {
         var7.put(var0, var8, var6).position(0).limit(var6);
         GL11.glTexSubImage2D(3553, 0, var3, var4, var1, var2, 32993, 33639, var7);
         var7.clear();
      }
   }

   public static ITextureObject aHW() {
      DynamicTexture var0 = new DynamicTexture(1, 1);
      var0.Oy()[0] = -1;
      var0.Ox();
      return var0;
   }

   public static void a(int var0, int var1, int var2, int var3, Stitcher var4, TextureMap var5) {
      w.info("allocateTextureMap " + var1 + " " + var2 + " " + var3 + " ");
      eIM = var5;
      var5.cdr = var2;
      var5.cds = var3;
      r var6 = a(var5);
      eIO = var6;
      TextureUtil.t(var6.qP, var1, var2, var3);
      if (ah.eGu) {
         TextureUtil.t(var6.eyM, var1, var2, var3);
      }

      if (ah.eGv) {
         TextureUtil.t(var6.eyN, var1, var2, var3);
      }

      GlStateManager.ap(var0);
   }

   public static TextureAtlasSprite l(TextureAtlasSprite var0) {
      eIN = var0;
      return var0;
   }

   public static String ja(String var0) {
      cco = var0;
      return var0;
   }

   public static void b(int[][] var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      TextureUtil.a(var0, var1, var2, var3, var4, var5, var6);
      boolean var7 = false;
      if (ah.eGu) {
         int[][] var8 = a(cco + "_n", var1, var2, var0.length, false, -8421377);
         GlStateManager.ap(eIO.eyM);
         TextureUtil.a(var8, var1, var2, var3, var4, var5, var6);
      }

      if (ah.eGv) {
         int[][] var9 = a(cco + "_s", var1, var2, var0.length, false, 0);
         GlStateManager.ap(eIO.eyN);
         TextureUtil.a(var9, var1, var2, var3, var4, var5, var6);
      }

      GlStateManager.ap(eIO.qP);
   }

   public static int[][] a(String var0, int var1, int var2, int var3, boolean var4, int var5) {
      int[][] var6 = new int[var3][];
      int[] var7;
      var6[0] = var7 = new int[var1 * var2];
      boolean var8 = false;
      BufferedImage var9 = P(eIM.m(new ResourceLocation(var0)));
      if (var9 != null) {
         int var10 = var9.getWidth();
         int var11 = var9.getHeight();
         if (var10 + (var4 ? 16 : 0) == var1) {
            var8 = true;
            var9.getRGB(0, 0, var10, var10, var7, 0, var10);
         }
      }

      if (!var8) {
         Arrays.fill(var7, var5);
      }

      GlStateManager.ap(eIO.eyN);
      return b(var6.length - 1, var1, var6);
   }

   public static BufferedImage P(ResourceLocation var0) {
      try {
         if (!net.minecraft.src.a.F(var0)) {
            return null;
         } else {
            InputStream var1 = net.minecraft.src.a.u(var0);
            if (var1 == null) {
               return null;
            } else {
               BufferedImage var2 = ImageIO.read(var1);
               var1.close();
               return var2;
            }
         }
      } catch (IOException var3) {
         return null;
      }
   }

   public static int[][] b(int var0, int var1, int[][] var2) {
      for (int var3 = 1; var3 <= var0; var3++) {
         if (var2[var3] == null) {
            int var4 = var1 >> var3;
            int var5 = var4 * 2;
            int[] var6 = var2[var3 - 1];
            int[] var7 = var2[var3] = new int[var4 * var4];

            for (int var8 = 0; var8 < var4; var8++) {
               for (int var9 = 0; var9 < var4; var9++) {
                  int var10 = var8 * 2 * var5 + var9 * 2;
                  var7[var8 * var4 + var9] = M(var6[var10], var6[var10 + 1], var6[var10 + var5], var6[var10 + var5 + 1]);
               }
            }
         }
      }

      return var2;
   }

   public static void c(int[][] var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      TextureUtil.a(var0, var1, var2, var3, var4, var5, var6);
      if (ah.eGu || ah.eGv) {
         if (ah.eGu) {
            GlStateManager.ap(eIO.eyM);
            a(var0, var1, var2, var3, var4, 1);
         }

         if (ah.eGv) {
            GlStateManager.ap(eIO.eyN);
            a(var0, var1, var2, var3, var4, 2);
         }

         GlStateManager.ap(eIO.qP);
      }
   }

   public static void a(int[][] var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = var1 * var2;
      IntBuffer var7 = kh(var6);
      int var8 = var0.length;
      int var9 = 0;
      int var10 = var1;
      int var11 = var2;
      int var12 = var3;

      for (int var13 = var4; var10 > 0 && var11 > 0 && var9 < var8; var9++) {
         int var14 = var10 * var11;
         int[] var15 = var0[var9];
         var7.clear();
         if (var15.length >= var14 * (var5 + 1)) {
            var7.put(var15, var14 * var5, var14).position(0).limit(var14);
            GL11.glTexSubImage2D(3553, var9, var12, var13, var10, var11, 32993, 33639, var7);
         }

         var10 >>= 1;
         var11 >>= 1;
         var12 >>= 1;
         var13 >>= 1;
      }

      var7.clear();
   }

   public static int L(int var0, int var1, int var2, int var3) {
      int var4 = var0 >>> 24 & 0xFF;
      int var5 = var1 >>> 24 & 0xFF;
      int var6 = var2 >>> 24 & 0xFF;
      int var7 = var3 >>> 24 & 0xFF;
      int var8 = var4 + var5 + var6 + var7;
      int var9 = (var8 + 2) / 4;
      int var10;
      if (var8 != 0) {
         var10 = var8;
      } else {
         var10 = 4;
         var4 = 1;
         var5 = 1;
         var6 = 1;
         var7 = 1;
      }

      int var11 = (var10 + 1) / 2;
      return var9 << 24
         | ((var0 >>> 16 & 0xFF) * var4 + (var1 >>> 16 & 0xFF) * var5 + (var2 >>> 16 & 0xFF) * var6 + (var3 >>> 16 & 0xFF) * var7 + var11) / var10 << 16
         | ((var0 >>> 8 & 0xFF) * var4 + (var1 >>> 8 & 0xFF) * var5 + (var2 >>> 8 & 0xFF) * var6 + (var3 >>> 8 & 0xFF) * var7 + var11) / var10 << 8
         | ((var0 >>> 0 & 0xFF) * var4 + (var1 >>> 0 & 0xFF) * var5 + (var2 >>> 0 & 0xFF) * var6 + (var3 >>> 0 & 0xFF) * var7 + var11) / var10 << 0;
   }

   public static int M(int var0, int var1, int var2, int var3) {
      return ((var0 >>> 24 & 0xFF) + (var1 >>> 24 & 0xFF) + (var2 >>> 24 & 0xFF) + (var3 >>> 24 & 0xFF) + 2) / 4 << 24
         | ((var0 >>> 16 & 0xFF) + (var1 >>> 16 & 0xFF) + (var2 >>> 16 & 0xFF) + (var3 >>> 16 & 0xFF) + 2) / 4 << 16
         | ((var0 >>> 8 & 0xFF) + (var1 >>> 8 & 0xFF) + (var2 >>> 8 & 0xFF) + (var3 >>> 8 & 0xFF) + 2) / 4 << 8
         | ((var0 >>> 0 & 0xFF) + (var1 >>> 0 & 0xFF) + (var2 >>> 0 & 0xFF) + (var3 >>> 0 & 0xFF) + 2) / 4 << 0;
   }

   public static void a(int[] var0, int var1, int var2, int var3) {
      Math.min(var2, var3);
      int var4 = var1;
      int var5 = var2;
      int var6 = var3;
      int var7 = 0;
      int var8 = 0;
      int var9 = 0;

      int var10;
      for (var10 = 0; var5 > 1 && var6 > 1; var4 = var7) {
         var7 = var4 + var5 * var6;
         var8 = var5 / 2;
         var9 = var6 / 2;

         for (int var11 = 0; var11 < var9; var11++) {
            int var12 = var7 + var11 * var8;
            int var13 = var4 + var11 * 2 * var5;

            for (int var14 = 0; var14 < var8; var14++) {
               var0[var12 + var14] = L(var0[var13 + var14 * 2], var0[var13 + var14 * 2 + 1], var0[var13 + var5 + var14 * 2], var0[var13 + var5 + var14 * 2 + 1]);
            }
         }

         var10++;
         var5 = var8;
         var6 = var9;
      }

      while (var10 > 0) {
         var5 = var2 >> --var10;
         var6 = var3 >> var10;
         var4 = var7 - var5 * var6;
         int var19 = var4;

         for (int var20 = 0; var20 < var6; var20++) {
            for (int var21 = 0; var21 < var5; var21++) {
               if (var0[var19] == 0) {
                  var0[var19] = var0[var7 + var20 / 2 * var8 + var21 / 2] & 16777215;
               }

               var19++;
            }
         }

         var7 = var4;
         var8 = var5;
      }
   }

   public static void b(int[] var0, int var1, int var2, int var3) {
      Math.min(var2, var3);
      int var4 = var1;
      int var5 = var2;
      int var6 = var3;
      int var7 = 0;
      int var8 = 0;
      int var9 = 0;

      int var10;
      for (var10 = 0; var5 > 1 && var6 > 1; var4 = var7) {
         var7 = var4 + var5 * var6;
         var8 = var5 / 2;
         var9 = var6 / 2;

         for (int var11 = 0; var11 < var9; var11++) {
            int var12 = var7 + var11 * var8;
            int var13 = var4 + var11 * 2 * var5;

            for (int var14 = 0; var14 < var8; var14++) {
               var0[var12 + var14] = M(var0[var13 + var14 * 2], var0[var13 + var14 * 2 + 1], var0[var13 + var5 + var14 * 2], var0[var13 + var5 + var14 * 2 + 1]);
            }
         }

         var10++;
         var5 = var8;
         var6 = var9;
      }

      while (var10 > 0) {
         var5 = var2 >> --var10;
         var6 = var3 >> var10;
         var4 = var7 - var5 * var6;
         int var19 = var4;

         for (int var20 = 0; var20 < var6; var20++) {
            for (int var21 = 0; var21 < var5; var21++) {
               if (var0[var19] == 0) {
                  var0[var19] = var0[var7 + var20 / 2 * var8 + var21 / 2] & 16777215;
               }

               var19++;
            }
         }

         var7 = var4;
         var8 = var5;
      }
   }

   public static boolean c(int[] var0, int var1, int var2) {
      int var3 = var1 * var2;
      if (var0[0] >>> 24 == 255 && var0[var3 - 1] == 0) {
         return true;
      } else {
         for (int var4 = 0; var4 < var3; var4++) {
            int var5 = var0[var4] >>> 24;
            if (var5 != 0 && var5 != 255) {
               return true;
            }
         }

         return false;
      }
   }

   public static void b(int[] var0, int var1, int var2, int var3, int var4) {
      int var5 = 0;
      int var6 = var1;
      int var7 = var2;
      int var8 = var3;

      for (int var9 = var4; var6 > 0 && var7 > 0; var9 /= 2) {
         GL11.glCopyTexSubImage2D(3553, var5, var8, var9, 0, 0, var6, var7);
         var5++;
         var6 /= 2;
         var7 /= 2;
         var8 /= 2;
      }
   }

   public static void a(r var0, int[] var1, int var2, int var3, boolean var4, boolean var5) {
      int var6 = var4 ? 9729 : 9728;
      int var7 = var5 ? '脯' : 10497;
      int var8 = var2 * var3;
      IntBuffer var9 = kh(var8);
      var9.clear();
      var9.put(var1, 0, var8).position(0).limit(var8);
      GlStateManager.ap(var0.qP);
      GL11.glTexImage2D(3553, 0, 6408, var2, var3, 0, 32993, 33639, var9);
      GL11.glTexParameteri(3553, 10241, var6);
      GL11.glTexParameteri(3553, 10240, var6);
      GL11.glTexParameteri(3553, 10242, var7);
      GL11.glTexParameteri(3553, 10243, var7);
      var9.put(var1, var8, var8).position(0).limit(var8);
      GlStateManager.ap(var0.eyM);
      GL11.glTexImage2D(3553, 0, 6408, var2, var3, 0, 32993, 33639, var9);
      GL11.glTexParameteri(3553, 10241, var6);
      GL11.glTexParameteri(3553, 10240, var6);
      GL11.glTexParameteri(3553, 10242, var7);
      GL11.glTexParameteri(3553, 10243, var7);
      var9.put(var1, var8 * 2, var8).position(0).limit(var8);
      GlStateManager.ap(var0.eyN);
      GL11.glTexImage2D(3553, 0, 6408, var2, var3, 0, 32993, 33639, var9);
      GL11.glTexParameteri(3553, 10241, var6);
      GL11.glTexParameteri(3553, 10240, var6);
      GL11.glTexParameteri(3553, 10242, var7);
      GL11.glTexParameteri(3553, 10243, var7);
      GlStateManager.ap(var0.qP);
   }

   public static void a(r var0, int[] var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7) {
      int var8 = var2 * var3;
      IntBuffer var9 = kh(var8);
      var9.clear();
      var9.put(var1, 0, var8);
      var9.position(0).limit(var8);
      GlStateManager.ap(var0.qP);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      GL11.glTexSubImage2D(3553, 0, var4, var5, var2, var3, 32993, 33639, var9);
      if (var1.length == var8 * 3) {
         var9.clear();
         var9.put(var1, var8, var8).position(0);
         var9.position(0).limit(var8);
      }

      GlStateManager.ap(var0.eyM);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      GL11.glTexSubImage2D(3553, 0, var4, var5, var2, var3, 32993, 33639, var9);
      if (var1.length == var8 * 3) {
         var9.clear();
         var9.put(var1, var8 * 2, var8);
         var9.position(0).limit(var8);
      }

      GlStateManager.ap(var0.eyN);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      GL11.glTexSubImage2D(3553, 0, var4, var5, var2, var3, 32993, 33639, var9);
      GlStateManager.cN(33984);
   }

   public static ResourceLocation d(ResourceLocation var0, String var1) {
      if (var0 == null) {
         return null;
      } else {
         String var2 = var0.aum();
         String[] var3 = var2.split(".png");
         String var4 = var3[0];
         return new ResourceLocation(var0.aun(), var4 + "_" + var1 + ".png");
      }
   }

   public static void a(IResourceManager var0, ResourceLocation var1, int var2, int var3, int[] var4) {
      if (ah.eGu) {
         a(var0, d(var1, "n"), var2, var3, var4, var2 * var3, -8421377);
      }

      if (ah.eGv) {
         a(var0, d(var1, "s"), var2, var3, var4, var2 * var3 * 2, 0);
      }
   }

   private static void a(IResourceManager var0, ResourceLocation var1, int var2, int var3, int[] var4, int var5, int var6) {
      if (!a(var0, var1, var2, var3, var4, var5)) {
         Arrays.fill(var4, var5, var5 + var2 * var3, var6);
      }
   }

   private static boolean a(IResourceManager var0, ResourceLocation var1, int var2, int var3, int[] var4, int var5) {
      if (var1 == null) {
         return false;
      } else {
         try {
            IResource var6 = var0.v(var1);
            BufferedImage var7 = ImageIO.read(var6.getInputStream());
            if (var7 == null) {
               return false;
            } else if (var7.getWidth() == var2 && var7.getHeight() == var3) {
               var7.getRGB(0, 0, var2, var3, var4, var5, var2);
               return true;
            } else {
               return false;
            }
         } catch (IOException var8) {
            return false;
         }
      }
   }

   public static int a(int var0, BufferedImage var1, boolean var2, boolean var3, IResourceManager var4, ResourceLocation var5, r var6) {
      int var7 = var1.getWidth();
      int var8 = var1.getHeight();
      int var9 = var7 * var8;
      int[] var10 = ki(var9 * 3);
      var1.getRGB(0, 0, var7, var8, var10, 0, var7);
      a(var4, var5, var7, var8, var10);
      a(var6, var10, var7, var8, var2, var3);
      return var0;
   }

   public static void c(int[] var0, int var1, int var2, int var3) {
   }

   public static int an(int var0, int var1, int var2) {
      int var3 = 255 - var2;
      return ((var0 >>> 24 & 0xFF) * var2 + (var1 >>> 24 & 0xFF) * var3) / 255 << 24
         | ((var0 >>> 16 & 0xFF) * var2 + (var1 >>> 16 & 0xFF) * var3) / 255 << 16
         | ((var0 >>> 8 & 0xFF) * var2 + (var1 >>> 8 & 0xFF) * var3) / 255 << 8
         | ((var0 >>> 0 & 0xFF) * var2 + (var1 >>> 0 & 0xFF) * var3) / 255 << 0;
   }

   public static void a(LayeredTexture var0, IResourceManager var1, List var2) {
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;
      int[] var6 = null;

      for (Object var8 : var2) {
         String var9 = (String)var8;
         if (var9 != null) {
            try {
               ResourceLocation var10 = new ResourceLocation(var9);
               InputStream var11 = var1.v(var10).getInputStream();
               BufferedImage var12 = ImageIO.read(var11);
               if (var5 == 0) {
                  var3 = var12.getWidth();
                  var4 = var12.getHeight();
                  var5 = var3 * var4;
                  var6 = bR(var5, 0);
               }

               int[] var13 = ki(var5 * 3);
               var12.getRGB(0, 0, var3, var4, var13, 0, var3);
               a(var1, var10, var3, var4, var13);

               for (int var14 = 0; var14 < var5; var14++) {
                  int var15 = var13[var14] >>> 24 & 0xFF;
                  var6[var5 * 0 + var14] = an(var13[var5 * 0 + var14], var6[var5 * 0 + var14], var15);
                  var6[var5 * 1 + var14] = an(var13[var5 * 1 + var14], var6[var5 * 1 + var14], var15);
                  var6[var5 * 2 + var14] = an(var13[var5 * 2 + var14], var6[var5 * 2 + var14], var15);
               }
            } catch (IOException var16) {
               var16.printStackTrace();
            }
         }
      }

      a(var0.Ow(), var6, var3, var4, false, false);
   }

   public static void aHX() {
      TextureManager var0 = net.minecraft.client.d.BL().Cc();
      ITextureObject var1 = var0.k(TextureMap.cdc);
      if (var1 != null) {
         r var2 = var1.Ow();
         GlStateManager.ap(var2.qP);
         GL11.glTexParameteri(3553, 10241, ah.eGD[ah.eGn]);
         GL11.glTexParameteri(3553, 10240, ah.eGE[ah.eGq]);
         GlStateManager.ap(var2.eyM);
         GL11.glTexParameteri(3553, 10241, ah.eGD[ah.eGo]);
         GL11.glTexParameteri(3553, 10240, ah.eGE[ah.eGr]);
         GlStateManager.ap(var2.eyN);
         GL11.glTexParameteri(3553, 10241, ah.eGD[ah.eGp]);
         GL11.glTexParameteri(3553, 10240, ah.eGE[ah.eGs]);
         GlStateManager.ap(0);
      }
   }

   public static int[][] b(int[][] var0, int var1, int var2, int var3) {
      int var4 = var0.length;
      int[][] var5 = new int[var4][];

      for (int var6 = 0; var6 < var4; var6++) {
         int[] var7 = var0[var6];
         if (var7 != null) {
            int var8 = (var1 >> var6) * (var2 >> var6);
            int[] var9 = new int[var8 * 3];
            var5[var6] = var9;
            int var10 = var7.length / 3;
            int var11 = var8 * var3;
            int var12 = 0;
            System.arraycopy(var7, var11, var9, var12, var8);
            var11 += var10;
            var12 += var8;
            System.arraycopy(var7, var11, var9, var12, var8);
            var11 += var10;
            var12 += var8;
            System.arraycopy(var7, var11, var9, var12, var8);
         }
      }

      return var5;
   }

   public static int[][] a(TextureAtlasSprite var0, int[][] var1, int var2, int var3) {
      boolean var4 = true;
      return var1;
   }

   public static void a(TextureAtlasSprite var0, int[] var1) {
   }
}
