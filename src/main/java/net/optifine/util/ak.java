package net.optifine.util;

import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerMooshroomMushroom;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.ITickableTextureObject;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;
import net.optifine.aw;
import net.optifine.bb;
import net.optifine.bd;
import net.optifine.bj;
import net.optifine.bm;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;

public class ak {
   public static final String eQJ = "grass_top";
   public static final String eQK = "stone";
   public static final String eQL = "dirt";
   public static final String eQM = "coarse_dirt";
   public static final String eQN = "grass_side";
   public static final String eQO = "stone_slab_side";
   public static final String eQP = "stone_slab_top";
   public static final String eQQ = "bedrock";
   public static final String eQR = "sand";
   public static final String eQS = "gravel";
   public static final String eQT = "log_oak";
   public static final String eQU = "log_big_oak";
   public static final String eQV = "log_acacia";
   public static final String eQW = "log_spruce";
   public static final String eQX = "log_birch";
   public static final String eQY = "log_jungle";
   public static final String eQZ = "log_oak_top";
   public static final String eRa = "log_big_oak_top";
   public static final String eRb = "log_acacia_top";
   public static final String eRc = "log_spruce_top";
   public static final String eRd = "log_birch_top";
   public static final String eRe = "log_jungle_top";
   public static final String eRf = "leaves_oak";
   public static final String eRg = "leaves_big_oak";
   public static final String eRh = "leaves_acacia";
   public static final String eRi = "leaves_birch";
   public static final String eRj = "leaves_spruce";
   public static final String eRk = "leaves_jungle";
   public static final String eRl = "gold_ore";
   public static final String eRm = "iron_ore";
   public static final String eRn = "coal_ore";
   public static final String eRo = "obsidian";
   public static final String eRp = "grass_side_overlay";
   public static final String eRq = "snow";
   public static final String eRr = "grass_side_snowed";
   public static final String eRs = "mycelium_side";
   public static final String eRt = "mycelium_top";
   public static final String eRu = "diamond_ore";
   public static final String eRv = "redstone_ore";
   public static final String eRw = "lapis_ore";
   public static final String eRx = "cactus_side";
   public static final String eRy = "clay";
   public static final String eRz = "farmland_wet";
   public static final String eRA = "farmland_dry";
   public static final String eRB = "netherrack";
   public static final String eRC = "soul_sand";
   public static final String eRD = "glowstone";
   public static final String eRE = "leaves_spruce";
   public static final String eRF = "leaves_spruce_opaque";
   public static final String eRG = "end_stone";
   public static final String eRH = "sandstone_top";
   public static final String eRI = "sandstone_bottom";
   public static final String eRJ = "redstone_lamp_off";
   public static final String eRK = "redstone_lamp_on";
   public static final String eRL = "water_still";
   public static final String eRM = "water_flow";
   public static final String eRN = "lava_still";
   public static final String eRO = "lava_flow";
   public static final String eRP = "fire_layer_0";
   public static final String eRQ = "fire_layer_1";
   public static final String eRR = "portal";
   public static final String eRS = "glass";
   public static final String eRT = "glass_pane_top";
   public static final String eRU = "compass";
   public static final String eRV = "clock";
   public static TextureAtlasSprite eRW;
   public static TextureAtlasSprite eRX;
   public static TextureAtlasSprite eRY;
   public static TextureAtlasSprite eRZ;
   public static TextureAtlasSprite eSa;
   public static TextureAtlasSprite eSb;
   public static TextureAtlasSprite eSc;
   public static TextureAtlasSprite eSd;
   public static TextureAtlasSprite eSe;
   public static TextureAtlasSprite eSf;
   public static TextureAtlasSprite eSg;
   public static TextureAtlasSprite eSh;
   public static TextureAtlasSprite eSi;
   public static TextureAtlasSprite eSj;
   public static TextureAtlasSprite eSk;
   public static TextureAtlasSprite eSl;
   public static TextureAtlasSprite eSm;
   public static TextureAtlasSprite eSn;
   public static final String eSo = "minecraft:blocks/";
   public static final String eSp = "minecraft:items/";
   private static final IntBuffer eSq = GLAllocation.cF(256);

   public static void jR() {
      TextureMap var0 = Cg();
      if (var0 != null) {
         String var1 = "minecraft:blocks/";
         eRW = var0.dw("minecraft:blocks/grass_top");
         eRX = var0.dw("minecraft:blocks/grass_side");
         eRY = var0.dw("minecraft:blocks/grass_side_overlay");
         eRZ = var0.dw("minecraft:blocks/snow");
         eSa = var0.dw("minecraft:blocks/grass_side_snowed");
         eSb = var0.dw("minecraft:blocks/mycelium_side");
         eSc = var0.dw("minecraft:blocks/mycelium_top");
         eSd = var0.dw("minecraft:blocks/water_still");
         eSe = var0.dw("minecraft:blocks/water_flow");
         eSf = var0.dw("minecraft:blocks/lava_still");
         eSg = var0.dw("minecraft:blocks/lava_flow");
         eSi = var0.dw("minecraft:blocks/fire_layer_0");
         eSj = var0.dw("minecraft:blocks/fire_layer_1");
         eSh = var0.dw("minecraft:blocks/portal");
         eSk = var0.dw("minecraft:blocks/glass");
         eSl = var0.dw("minecraft:blocks/glass_pane_top");
         String var2 = "minecraft:items/";
         eSm = var0.dw("minecraft:items/compass");
         eSn = var0.dw("minecraft:items/clock");
      }
   }

   public static BufferedImage a(String var0, BufferedImage var1) {
      if (var0.startsWith("/mob/zombie") || var0.startsWith("/mob/pigzombie")) {
         int var2 = var1.getWidth();
         int var3 = var1.getHeight();
         if (var2 == var3 * 2) {
            BufferedImage var4 = new BufferedImage(var2, var3 * 2, 2);
            Graphics2D var5 = var4.createGraphics();
            var5.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            var5.drawImage(var1, 0, 0, var2, var3, null);
            return var4;
         }
      }

      return var1;
   }

   public static int kA(int var0) {
      int var1 = 1;

      while (var1 < var0 && var1 < 0x40000000) {
         var1 *= 2;
      }

      return var1;
   }

   public static int kB(int var0) {
      int var1 = 1;

      int var2;
      for (var2 = 0; var1 < var0 && var1 < 0x40000000; var2++) {
         var1 *= 2;
      }

      return var2;
   }

   public static int kC(int var0) {
      int var1 = 1;

      for (int var2 = 0; var2 < var0; var2++) {
         var1 *= 2;
      }

      return var1;
   }

   public static ITextureObject k(ResourceLocation var0) {
      ITextureObject var1 = net.minecraft.src.a.Cc().k(var0);
      if (var1 != null) {
         return var1;
      } else if (!net.minecraft.src.a.F(var0)) {
         return null;
      } else {
         SimpleTexture var2 = new SimpleTexture(var0);
         net.minecraft.src.a.Cc().a(var0, var2);
         return var2;
      }
   }

   public static void d(IResourceManager var0) {
      if (Cg() != null) {
         net.minecraft.src.a.fQ("*** Reloading custom textures ***");
         net.optifine.al.aX();
         bm.aX();
         jR();
         bb.jR();
         net.optifine.a.jR();
         net.optifine.b.jR();
         bm.jR();
         net.optifine.s.jR();
         net.optifine.al.jR();
         bd.jR();
         net.optifine.ae.aBy();
         net.optifine.entity.model.c.jR();
         net.optifine.shaders.ah.aCm();
         aw.aCm();
         net.minecraft.src.a.aoe();
         bj.aCy();
         net.optifine.aj.jR();
         net.optifine.ac.jR();
         LayerMooshroomMushroom.jR();
         net.optifine.ai.jR();
         net.optifine.p.jR();
         net.minecraft.src.a.Cc().tick();
      }
   }

   public static TextureMap Cg() {
      return net.minecraft.client.d.BL().Cg();
   }

   public static void aKj() {
      if (net.minecraft.src.a.Cd() instanceof IReloadableResourceManager var1) {
         al var2 = new al();
         var1.a(var2);
      }

      am var3 = new am();
      ResourceLocation var4 = new ResourceLocation("optifine/TickableTextures");
      net.minecraft.src.a.Cc().a(var4, (ITickableTextureObject)var3);
   }

   public static ResourceLocation e(ResourceLocation var0, String var1) {
      if (!var0.aun().equals("minecraft")) {
         return var0;
      } else {
         String var2 = var0.aum();
         String var3 = M(var2, var1);
         if (var3 != var2) {
            var0 = new ResourceLocation(var0.aun(), var3);
         }

         return var0;
      }
   }

   public static String M(String var0, String var1) {
      String var2 = "assets/minecraft/";
      if (var0.startsWith("assets/minecraft/")) {
         return var0.substring("assets/minecraft/".length());
      } else if (var0.startsWith("./")) {
         var0 = var0.substring(2);
         if (!var1.endsWith("/")) {
            var1 = var1 + "/";
         }

         return var1 + var0;
      } else {
         if (var0.startsWith("/~")) {
            var0 = var0.substring(1);
         }

         String var3 = "mcpatcher/";
         if (var0.startsWith("~/")) {
            var0 = var0.substring(2);
            return "mcpatcher/" + var0;
         } else {
            return var0.startsWith("/") ? "mcpatcher/" + var0.substring(1) : var0;
         }
      }
   }

   public static String kh(String var0) {
      int var1 = var0.lastIndexOf(47);
      return var1 < 0 ? "" : var0.substring(0, var1);
   }

   public static void aKk() {
      if (GLContext.getCapabilities().GL_EXT_texture_filter_anisotropic) {
         float var0 = GL11.glGetFloat(34047);
         float var1 = (float)net.minecraft.src.a.aoR();
         var1 = Math.min(var1, var0);
         GL11.glTexParameterf(3553, 34046, var1);
      }
   }

   public static void ap(int var0) {
      GlStateManager.ap(var0);
   }

   public static boolean hP(int var0) {
      int var1 = bt.hO(var0);
      return var1 == var0;
   }

   public static BufferedImage a(BufferedImage var0, int var1) {
      int var2 = var0.getWidth();
      int var3 = var0.getHeight();
      int var4 = var3 * var1 / var2;
      BufferedImage var5 = new BufferedImage(var1, var4, 2);
      Graphics2D var6 = var5.createGraphics();
      Object var7 = RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
      if (var1 < var2 || var1 % var2 != 0) {
         var7 = RenderingHints.VALUE_INTERPOLATION_BILINEAR;
      }

      var6.setRenderingHint(RenderingHints.KEY_INTERPOLATION, var7);
      var6.drawImage(var0, 0, 0, var1, var4, null);
      return var5;
   }

   public static int cc(int var0, int var1) {
      if (var0 == var1) {
         return var0;
      } else {
         int var2 = var0 / var1 * var1;

         while (var2 < var0) {
            var2 += var1;
         }

         return var2;
      }
   }

   public static int cd(int var0, int var1) {
      if (var0 >= var1) {
         return var0;
      } else {
         int var2 = var1 / var0 * var0;

         while (var2 < var1) {
            var2 += var0;
         }

         return var2;
      }
   }

   public static Dimension d(InputStream var0, String var1) {
      Iterator var2 = ImageIO.getImageReadersBySuffix(var1);

      while (var2.hasNext()) {
         ImageReader var3 = (ImageReader)var2.next();

         Dimension var4;
         try {
            ImageInputStream var5 = ImageIO.createImageInputStream(var0);
            var3.setInput(var5);
            int var6 = var3.getWidth(var3.getMinIndex());
            int var7 = var3.getHeight(var3.getMinIndex());
            var4 = new Dimension(var6, var7);
         } catch (IOException var11) {
            continue;
         } finally {
            var3.dispose();
         }

         return var4;
      }

      return null;
   }

   public static void m(TextureAtlasSprite var0) {
      int[][] var1 = var0.dD(0);

      for (int var2 = 0; var2 < var1.length; var2++) {
         int[] var3 = var1[var2];
         if (var3 == null) {
            net.minecraft.src.a.fQ(var2 + ": " + var3);
         } else {
            net.minecraft.src.a.fQ(var2 + ": " + var3.length);
         }
      }
   }

   public static void b(String var0, int var1, int var2, int var3, int var4) {
      ap(var1);
      GL11.glPixelStorei(3333, 1);
      GL11.glPixelStorei(3317, 1);
      File var5 = new File(var0);
      File var6 = var5.getParentFile();
      if (var6 != null) {
         var6.mkdirs();
      }

      for (int var7 = 0; var7 < 16; var7++) {
         File var8 = new File(var0 + "_" + var7 + ".png");
         var8.delete();
      }

      for (int var17 = 0; var17 <= var2; var17++) {
         File var18 = new File(var0 + "_" + var17 + ".png");
         int var9 = var3 >> var17;
         int var10 = var4 >> var17;
         int var11 = var9 * var10;
         IntBuffer var12 = BufferUtils.createIntBuffer(var11);
         int[] var13 = new int[var11];
         GL11.glGetTexImage(3553, var17, 32993, 33639, var12);
         var12.get(var13);
         BufferedImage var14 = new BufferedImage(var9, var10, 2);
         var14.setRGB(0, 0, var9, var10, var13, 0, var9);

         try {
            ImageIO.write(var14, "png", var18);
            net.minecraft.src.a.fQ("Exported: " + var18);
         } catch (Exception var16) {
            net.minecraft.src.a.warn("Error writing: " + var18);
            net.minecraft.src.a.warn(var16.getClass().getName() + ": " + var16.getMessage());
         }
      }
   }

   public static void c(TextureAtlasSprite var0, int var1) {
      int var2 = var0.OI();
      int var3 = var0.OJ();
      if (var0.OR() < 1) {
         ArrayList var4 = new ArrayList();
         int[][] var5 = new int[var1 + 1][];
         int[] var6 = new int[var2 * var3];
         var5[0] = var6;
         var4.add(var5);
         var0.u(var4);
      }

      ArrayList var12 = new ArrayList();
      int var13 = var0.OR();

      for (int var14 = 0; var14 < var13; var14++) {
         int[] var7 = a(var0, var14, 0);
         if (var7 == null || var7.length < 1) {
            var7 = new int[var2 * var3];
         }

         if (var7.length != var2 * var3) {
            int var8 = (int)Math.round(Math.sqrt((double)var7.length));
            if (var8 * var8 != var7.length) {
               var7 = new int[1];
               var8 = 1;
            }

            BufferedImage var9 = new BufferedImage(var8, var8, 2);
            var9.setRGB(0, 0, var8, var8, var7, 0, var8);
            BufferedImage var10 = a(var9, var2);
            int[] var11 = new int[var2 * var3];
            var10.getRGB(0, 0, var2, var3, var11, 0, var2);
            var7 = var11;
         }

         int[][] var15 = new int[var1 + 1][];
         var15[0] = var7;
         var12.add(var15);
      }

      var0.u(var12);
      var0.dG(var1);
   }

   public static int[] a(TextureAtlasSprite var0, int var1, int var2) {
      List var3 = var0.Pa();
      if (var3.size() <= var1) {
         return null;
      } else {
         int[][] var4 = (int[][])var3.get(var1);
         return var4 != null && var4.length > var2 ? var4[var2] : null;
      }
   }

   public static int BO() {
      for (int var0 = 65536; var0 > 0; var0 >>= 1) {
         GlStateManager.a(32868, 0, 6408, var0, var0, 0, 6408, 5121, null);
         int var1 = GL11.glGetError();
         int var2 = GlStateManager.t(32868, 0, 4096);
         if (var2 != 0) {
            return var0;
         }
      }

      return -1;
   }
}
