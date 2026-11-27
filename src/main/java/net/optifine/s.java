package net.optifine;

import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import javax.imageio.ImageIO;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.BlockStem;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.bs;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

public class s {
   private static String ebD = "vanilla";
   static r ebE = null;
   static r ebF = null;
   static r ebG = null;
   static r ebH = null;
   static r ebI = null;
   private static r[] ebJ = null;
   private static r[][] ebK = null;
   private static r ebL = null;
   private static final q ebM = new q();
   private static r ebN = null;
   private static final q ebO = new q();
   private static r ebP = null;
   private static final q ebQ = new q();
   private static r ebR = null;
   private static final q ebS = new q();
   private static ay[] ebT = null;
   private static int ebU = 0;
   private static r ebV = null;
   private static r ebW = null;
   private static int ebX = -1;
   private static r ebY = null;
   private static r ebZ = null;
   private static r eca = null;
   private static r ecb = null;
   private static r ecc = null;
   private static boolean ecd = true;
   private static int ece = -1;
   private static int ecf = -1;
   private static int ecg = -1;
   private static int ech = -1;
   private static int eci = -1;
   private static int ecj = -1;
   private static Vec3 eck = null;
   private static Vec3 ecl = null;
   private static Vec3 ecm = null;
   private static int[] ecn = null;
   private static int[] eco = null;
   private static float[][] ecp = null;
   private static float[][] ecq = null;
   private static int[] ecr = null;
   private static int[] ecs = null;
   private static int[] ect = null;
   private static final IBlockState ecu = Blocks.cOv.yz();
   private static final IBlockState ecv = Blocks.cOB.yz();
   public static Random of = new Random();
   private static final y ecw = new t();
   private static final y ecx = new u();
   private static final y ecy = new v();
   private static final y ecz = new w();
   private static final y ecA = new x();

   public static void jR() {
      ebD = "vanilla";
      ebE = null;
      ebG = null;
      ebF = null;
      ebI = null;
      ebH = null;
      ebL = null;
      ebN = null;
      ebP = null;
      ebR = null;
      ebV = null;
      ebW = null;
      ebX = -1;
      ebY = null;
      ebZ = null;
      ecc = null;
      ebT = null;
      ece = -1;
      ecf = -1;
      ecg = -1;
      ech = -1;
      eci = -1;
      ecj = -1;
      eck = null;
      ecl = null;
      ecm = null;
      ebJ = null;
      ebK = null;
      ecd = true;
      ecn = null;
      eco = null;
      ecp = null;
      ecq = null;
      ecr = null;
      q(ecs);
      ect = null;
      ebD = a("mcpatcher/color.properties", "palette.format", r.ebw, "vanilla");
      String var0 = "mcpatcher/colormap/";
      String[] var1 = new String[]{"water.png", "watercolorX.png"};
      ebE = a("mcpatcher/colormap/", var1, 256, 256);
      aBm();
      if (net.minecraft.src.a.api()) {
         String[] var2 = new String[]{"pine.png", "pinecolor.png"};
         ebF = a("mcpatcher/colormap/", var2, 256, 256);
         String[] var3 = new String[]{"birch.png", "birchcolor.png"};
         ebG = a("mcpatcher/colormap/", var3, 256, 256);
         String[] var4 = new String[]{"swampgrass.png", "swampgrasscolor.png"};
         ebI = a("mcpatcher/colormap/", var4, 256, 256);
         String[] var5 = new String[]{"swampfoliage.png", "swampfoliagecolor.png"};
         ebH = a("mcpatcher/colormap/", var5, 256, 256);
         String[] var6 = new String[]{"sky0.png", "skycolor0.png"};
         ebL = a("mcpatcher/colormap/", var6, 256, 256);
         String[] var7 = new String[]{"fog0.png", "fogcolor0.png"};
         ebN = a("mcpatcher/colormap/", var7, 256, 256);
         String[] var8 = new String[]{"underwater.png", "underwatercolor.png"};
         ebP = a("mcpatcher/colormap/", var8, 256, 256);
         String[] var9 = new String[]{"underlava.png", "underlavacolor.png"};
         ebR = a("mcpatcher/colormap/", var9, 256, 256);
         String[] var10 = new String[]{"redstone.png", "redstonecolor.png"};
         ebV = a("mcpatcher/colormap/", var10, 16, 1);
         ebW = k("mcpatcher/colormap/xporb.png", -1, -1);
         ebY = k("mcpatcher/colormap/durability.png", -1, -1);
         String[] var11 = new String[]{"stem.png", "stemcolor.png"};
         ebZ = a("mcpatcher/colormap/", var11, 8, 1);
         ecb = k("mcpatcher/colormap/pumpkinstem.png", 8, 1);
         eca = k("mcpatcher/colormap/melonstem.png", 8, 1);
         String[] var12 = new String[]{"myceliumparticle.png", "myceliumparticlecolor.png"};
         ecc = a("mcpatcher/colormap/", var12, -1, -1);
         Pair var13 = aBl();
         ebT = (ay[])var13.getLeft();
         ebU = (Integer)var13.getRight();
         ht("mcpatcher/color.properties");
         ebK = a(new String[]{"mcpatcher/colormap/custom/", "mcpatcher/colormap/blocks/"}, ebJ, 256, 256);
         aBm();
      }
   }

   private static String a(String var0, String var1, String[] var2, String var3) {
      try {
         ResourceLocation var4 = new ResourceLocation(var0);
         InputStream var5 = net.minecraft.src.a.u(var4);
         if (var5 == null) {
            return var3;
         } else {
            net.optifine.util.af var6 = new net.optifine.util.af();
            var6.load(var5);
            var5.close();
            String var7 = var6.getProperty(var1);
            if (var7 == null) {
               return var3;
            } else {
               List var8 = Arrays.asList(var2);
               if (!var8.contains(var7)) {
                  warn("Invalid value: " + var1 + "=" + var7);
                  warn("Expected values: " + net.minecraft.src.a.c(var2));
                  return var3;
               } else {
                  fQ(var1 + "=" + var7);
                  return var7;
               }
            }
         }
      } catch (FileNotFoundException var9) {
         return var3;
      } catch (IOException var10) {
         var10.printStackTrace();
         return var3;
      }
   }

   private static Pair<ay[], Integer> aBl() {
      String var0 = "mcpatcher/lightmap/world";
      String var1 = ".png";
      String[] var2 = net.optifine.util.ah.as("mcpatcher/lightmap/world", ".png");
      HashMap var3 = new HashMap();

      for (int var4 = 0; var4 < var2.length; var4++) {
         String var5 = var2[var4];
         String var6 = net.optifine.util.aj.j(var5, "mcpatcher/lightmap/world", ".png");
         int var7 = net.minecraft.src.a.x(var6, Integer.MIN_VALUE);
         if (var7 == Integer.MIN_VALUE) {
            warn("Invalid dimension ID: " + var6 + ", path: " + var5);
         } else {
            var3.put(var7, var5);
         }
      }

      Set var21 = var3.keySet();
      Integer[] var22 = var21.toArray(new Integer[var21.size()]);
      Arrays.sort((Object[])var22);
      if (var22.length <= 0) {
         return new ImmutablePair(null, 0);
      } else {
         int var23 = var22[0];
         int var24 = var22[var22.length - 1];
         int var8 = var24 - var23 + 1;
         r[] var9 = new r[var8];

         for (int var10 = 0; var10 < var22.length; var10++) {
            Integer var11 = var22[var10];
            String var12 = (String)var3.get(var11);
            r var13 = k(var12, -1, -1);
            if (var13 != null) {
               if (var13.getWidth() < 16) {
                  warn("Invalid lightmap width: " + var13.getWidth() + ", path: " + var12);
               } else {
                  int var14 = var11 - var23;
                  var9[var14] = var13;
               }
            }
         }

         ay[] var25 = new ay[var9.length];

         for (int var26 = 0; var26 < var9.length; var26++) {
            r var27 = var9[var26];
            if (var27 != null) {
               String var28 = var27.gK;
               String var29 = var27.cdg;
               r var15 = k(var29 + "/" + var28 + "_rain.png", -1, -1);
               r var16 = k(var29 + "/" + var28 + "_thunder.png", -1, -1);
               ax var17 = new ax(var27);
               ax var18 = var15 != null ? new ax(var15) : null;
               ax var19 = var16 != null ? new ax(var16) : null;
               ay var20 = new ay(var17, var18, var19);
               var25[var26] = var20;
            }
         }

         return new ImmutablePair(var25, var23);
      }
   }

   private static int I(String var0, int var1) {
      try {
         InputStream var2 = net.minecraft.src.a.u(new ResourceLocation(var0));
         if (var2 == null) {
            return var1;
         } else {
            BufferedImage var3 = ImageIO.read(var2);
            var2.close();
            return var3 == null ? var1 : var3.getHeight();
         }
      } catch (IOException var4) {
         return var1;
      }
   }

   private static void ht(String var0) {
      try {
         ResourceLocation var1 = new ResourceLocation(var0);
         InputStream var2 = net.minecraft.src.a.u(var1);
         if (var2 == null) {
            return;
         }

         fQ("Loading " + var0);
         net.optifine.util.af var3 = new net.optifine.util.af();
         var3.load(var2);
         var2.close();
         ece = a(var3, new String[]{"particle.water", "drop.water"});
         ecf = b(var3, "particle.portal");
         ecg = b(var3, "lilypad");
         ech = b(var3, "text.xpbar");
         eci = b(var3, "text.boss");
         ecj = b(var3, "text.sign");
         eck = c(var3, "fog.nether");
         ecl = c(var3, "fog.end");
         ecm = c(var3, "sky.end");
         ebJ = a(var3, var0);
         ecn = a(var3, var0, "egg.shell.", "Spawn egg shell");
         eco = a(var3, var0, "egg.spots.", "Spawn egg spot");
         ecp = b(var3, var0, "collar.", "Wolf collar");
         ecq = b(var3, var0, "sheep.", "Sheep");
         ecr = c(var3, var0, "text.code.", "Text");
         int[] var4 = d(var3, var0, "map.", "Map");
         if (var4 != null) {
            if (ecs == null) {
               ecs = aBn();
            }

            q(var4);
         }

         ect = e(var3, var0, "potion.", "Potion");
         ebX = net.minecraft.src.a.x(var3.getProperty("xporb.time"), -1);
      } catch (FileNotFoundException var5) {
         return;
      } catch (IOException var6) {
         var6.printStackTrace();
      }
   }

   private static r[] a(Properties var0, String var1) {
      ArrayList var2 = new ArrayList();
      String var3 = "palette.block.";
      HashMap var4 = new HashMap();

      for (Object var6 : var0.keySet()) {
         String var7 = (String)var6;
         String var8 = var0.getProperty(var7);
         if (var7.startsWith("palette.block.")) {
            var4.put(var7, var8);
         }
      }

      String[] var16 = var4.keySet().toArray(new String[var4.size()]);

      for (int var17 = 0; var17 < var16.length; var17++) {
         String var18 = var16[var17];
         String var19 = var0.getProperty(var18);
         fQ("Block palette: " + var18 + " = " + var19);
         String var9 = var18.substring("palette.block.".length());
         String var10 = net.optifine.util.ak.kh(var1);
         var9 = net.optifine.util.ak.M(var9, var10);
         r var11 = k(var9, 256, 256);
         if (var11 == null) {
            warn("Colormap not found: " + var9);
         } else {
            net.optifine.config.a var12 = new net.optifine.config.a("CustomColors");
            net.optifine.config.j[] var13 = var12.hL(var19);
            if (var13 != null && var13.length > 0) {
               for (int var14 = 0; var14 < var13.length; var14++) {
                  net.optifine.config.j var15 = var13[var14];
                  var11.a(var15);
               }

               var2.add(var11);
            } else {
               warn("Invalid match blocks: " + var19);
            }
         }
      }

      return var2.size() <= 0 ? null : var2.toArray(new r[var2.size()]);
   }

   private static r[][] a(String[] var0, r[] var1, int var2, int var3) {
      String[] var4 = net.optifine.util.ah.b(var0, new String[]{".properties"});
      Arrays.sort((Object[])var4);
      ArrayList var5 = new ArrayList();

      for (int var6 = 0; var6 < var4.length; var6++) {
         String var7 = var4[var6];
         fQ("Block colormap: " + var7);

         try {
            ResourceLocation var8 = new ResourceLocation("minecraft", var7);
            InputStream var9 = net.minecraft.src.a.u(var8);
            if (var9 == null) {
               warn("File not found: " + var7);
            } else {
               net.optifine.util.af var10 = new net.optifine.util.af();
               var10.load(var9);
               r var11 = new r(var10, var7, var2, var3, ebD);
               if (var11.ha(var7) && var11.hs(var7)) {
                  a(var11, var5);
               }
            }
         } catch (FileNotFoundException var12) {
            warn("File not found: " + var7);
         } catch (Exception var13) {
            var13.printStackTrace();
         }
      }

      if (var1 != null) {
         for (int var14 = 0; var14 < var1.length; var14++) {
            r var15 = var1[var14];
            a(var15, var5);
         }
      }

      return var5.size() <= 0 ? null : N(var5);
   }

   private static void a(r var0, List var1) {
      int[] var2 = var0.aBk();
      if (var2 != null && var2.length > 0) {
         for (int var3 = 0; var3 < var2.length; var3++) {
            int var4 = var2[var3];
            if (var4 < 0) {
               warn("Invalid block ID: " + var4);
            } else {
               a(var0, var1, var4);
            }
         }
      } else {
         warn("No match blocks: " + net.minecraft.src.a.k(var2));
      }
   }

   private static void a(r var0, List var1, int var2) {
      while (var2 >= var1.size()) {
         var1.add(null);
      }

      Object var3 = (List)var1.get(var2);
      if (var3 == null) {
         var3 = new ArrayList();
         var3.set(var2, var3);
      }

      var3.add(var0);
   }

   private static r[][] N(List var0) {
      r[][] var1 = new r[var0.size()][];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         List var3 = (List)var0.get(var2);
         if (var3 != null) {
            r[] var4 = var3.toArray(new r[var3.size()]);
            var1[var2] = var4;
         }
      }

      return var1;
   }

   private static int a(Properties var0, String[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         String var3 = var1[var2];
         int var4 = b(var0, var3);
         if (var4 >= 0) {
            return var4;
         }
      }

      return -1;
   }

   private static int b(Properties var0, String var1) {
      String var2 = var0.getProperty(var1);
      if (var2 == null) {
         return -1;
      } else {
         var2 = var2.trim();
         int var3 = hu(var2);
         if (var3 < 0) {
            warn("Invalid color: " + var1 + " = " + var2);
            return var3;
         } else {
            fQ(var1 + " = " + var2);
            return var3;
         }
      }
   }

   private static int hu(String var0) {
      if (var0 == null) {
         return -1;
      } else {
         var0 = var0.trim();

         try {
            return Integer.parseInt(var0, 16) & 16777215;
         } catch (NumberFormatException var2) {
            return -1;
         }
      }
   }

   private static Vec3 c(Properties var0, String var1) {
      int var2 = b(var0, var1);
      if (var2 < 0) {
         return null;
      } else {
         int var3 = var2 >> 16 & 0xFF;
         int var4 = var2 >> 8 & 0xFF;
         int var5 = var2 & 0xFF;
         float var6 = (float)var3 / 255.0F;
         float var7 = (float)var4 / 255.0F;
         float var8 = (float)var5 / 255.0F;
         return new Vec3((double)var6, (double)var7, (double)var8);
      }
   }

   private static r a(String var0, String[] var1, int var2, int var3) {
      for (int var4 = 0; var4 < var1.length; var4++) {
         String var5 = var1[var4];
         var5 = var0 + var5;
         r var6 = k(var5, var2, var3);
         if (var6 != null) {
            return var6;
         }
      }

      return null;
   }

   public static r k(String var0, int var1, int var2) {
      try {
         ResourceLocation var3 = new ResourceLocation(var0);
         if (!net.minecraft.src.a.F(var3)) {
            return null;
         } else {
            fQ("Colormap " + var0);
            net.optifine.util.af var4 = new net.optifine.util.af();
            String var5 = net.optifine.util.aj.h(var0, ".png", ".properties");
            ResourceLocation var6 = new ResourceLocation(var5);
            if (net.minecraft.src.a.F(var6)) {
               InputStream var7 = net.minecraft.src.a.u(var6);
               var4.load(var7);
               var7.close();
               fQ("Colormap properties: " + var5);
            } else {
               var4.put("format", ebD);
               var4.put("source", var0);
               var5 = var0;
            }

            r var9 = new r(var4, var5, var1, var2, ebD);
            return !var9.ha(var5) ? null : var9;
         }
      } catch (Exception var8) {
         var8.printStackTrace();
         return null;
      }
   }

   public static void aBm() {
      ecd = ebG == null && ebF == null && ebI == null && ebH == null && net.minecraft.src.a.apf() && net.minecraft.src.a.aph();
   }

   public static int a(BakedQuad var0, IBlockState var1, net.minecraft.world.l var2, net.minecraft.util.b var3, net.optifine.render.g var4) {
      Block var5 = var1.dg();
      IBlockState var6 = var4.zG();
      if (ebK != null) {
         if (!var0.MC()) {
            if (var5 == Blocks.cOu) {
               var6 = ecu;
            }

            if (var5 == Blocks.cPx) {
               return -1;
            }
         }

         if (var5 == Blocks.cRX && var4.yP() >= 8) {
            var3 = var3.arK();
            var6 = var2.L(var3);
         }

         r var7 = I(var6);
         if (var7 != null) {
            if (net.minecraft.src.a.aph() && !var7.aBi()) {
               return a(var1, var2, var3, var7, var4.aEL());
            }

            return var7.A(var2, var3);
         }
      }

      if (!var0.MC()) {
         return -1;
      } else if (var5 == Blocks.cQP) {
         return C(var2, var3);
      } else if (var5 == Blocks.cPx) {
         return J(var4.zG());
      } else if (var5 instanceof BlockStem) {
         return a(var5, var2, var3, var4);
      } else if (ecd) {
         return -1;
      } else {
         int var9 = var4.yP();
         y var8;
         if (var5 == Blocks.cOu || var5 == Blocks.cOZ || var5 == Blocks.cRX) {
            var8 = ecw;
         } else if (var5 == Blocks.cRX) {
            var8 = ecw;
            if (var9 >= 8) {
               var3 = var3.arK();
            }
         } else if (var5 == Blocks.cOL) {
            switch (var9 & 3) {
               case 0:
                  var8 = ecx;
                  break;
               case 1:
                  var8 = ecy;
                  break;
               case 2:
                  var8 = ecz;
                  break;
               default:
                  var8 = ecx;
            }
         } else if (var5 == Blocks.cOM) {
            var8 = ecx;
         } else {
            if (var5 != Blocks.cQF) {
               return -1;
            }

            var8 = ecx;
         }

         return net.minecraft.src.a.aph() && !var8.aBi() ? a(var1, var2, var3, var8, var4.aEL()) : var8.c(var6, var2, var3);
      }
   }

   protected static net.minecraft.world.biome.j B(net.minecraft.world.l var0, net.minecraft.util.b var1) {
      net.minecraft.world.biome.j var2 = var0.aF(var1);
      if (var2 == net.minecraft.world.biome.j.dJB && !net.minecraft.src.a.apf()) {
         var2 = net.minecraft.world.biome.j.dJw;
      }

      return var2;
   }

   private static r I(IBlockState var0) {
      if (ebK == null) {
         return null;
      } else if (!(var0 instanceof BlockStateBase var1)) {
         return null;
      } else {
         int var2 = var1.AI();
         if (var2 >= 0 && var2 < ebK.length) {
            r[] var3 = ebK[var2];
            if (var3 == null) {
               return null;
            } else {
               for (int var4 = 0; var4 < var3.length; var4++) {
                  r var5 = var3[var4];
                  if (var5.a(var1)) {
                     return var5;
                  }
               }

               return null;
            }
         } else {
            return null;
         }
      }
   }

   private static int a(IBlockState var0, net.minecraft.world.l var1, net.minecraft.util.b var2, y var3, d var4) {
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;
      int var8 = var2.xf();
      int var9 = var2.xg();
      int var10 = var2.xj();
      d var11 = var4;

      for (int var12 = var8 - 1; var12 <= var8 + 1; var12++) {
         for (int var13 = var10 - 1; var13 <= var10 + 1; var13++) {
            var11.ah(var12, var9, var13);
            int var14 = var3.c(var0, var1, var11);
            var5 += var14 >> 16 & 0xFF;
            var6 += var14 >> 8 & 0xFF;
            var7 += var14 & 0xFF;
         }
      }

      int var15 = var5 / 9;
      int var16 = var6 / 9;
      int var17 = var7 / 9;
      return var15 << 16 | var16 << 8 | var17;
   }

   public static int a(net.minecraft.world.l var0, IBlockState var1, net.minecraft.util.b var2, net.optifine.render.g var3) {
      Block var4 = var1.dg();
      Object var5 = I(var1);
      if (var5 == null && var1.dg().xO() == Material.bhT) {
         var5 = ecA;
      }

      return var5 == null
         ? var4.a(var0, var2, 0)
         : (net.minecraft.src.a.aph() && !((y)var5).aBi() ? a(var1, var0, var2, (y)var5, var3.aEL()) : ((y)var5).c(var1, var0, var2));
   }

   public static void e(net.minecraft.client.particle.ae var0) {
      if (ecf >= 0) {
         int var1 = ecf;
         int var2 = var1 >> 16 & 0xFF;
         int var3 = var1 >> 8 & 0xFF;
         int var4 = var1 & 0xFF;
         float var5 = (float)var2 / 255.0F;
         float var6 = (float)var3 / 255.0F;
         float var7 = (float)var4 / 255.0F;
         var0.h(var5, var6, var7);
      }
   }

   public static void f(net.minecraft.client.particle.ae var0) {
      if (ecc != null) {
         int var1 = ecc.aBg();
         int var2 = var1 >> 16 & 0xFF;
         int var3 = var1 >> 8 & 0xFF;
         int var4 = var1 & 0xFF;
         float var5 = (float)var2 / 255.0F;
         float var6 = (float)var3 / 255.0F;
         float var7 = (float)var4 / 255.0F;
         var0.h(var5, var6, var7);
      }
   }

   private static int J(IBlockState var0) {
      if (ebV == null) {
         return -1;
      } else {
         int var1 = b(var0, 15);
         return ebV.iY(var1);
      }
   }

   public static void a(net.minecraft.client.particle.ae var0, net.minecraft.world.l var1, double var2, double var4, double var6) {
      if (ebV != null) {
         IBlockState var8 = var1.L(new net.minecraft.util.b(var2, var4, var6));
         int var9 = b(var8, 15);
         int var10 = ebV.iY(var9);
         int var11 = var10 >> 16 & 0xFF;
         int var12 = var10 >> 8 & 0xFF;
         int var13 = var10 & 0xFF;
         float var14 = (float)var11 / 255.0F;
         float var15 = (float)var12 / 255.0F;
         float var16 = (float)var13 / 255.0F;
         var0.h(var14, var15, var16);
      }
   }

   private static int b(IBlockState var0, int var1) {
      Block var2 = var0.dg();
      if (!(var2 instanceof BlockRedstoneWire)) {
         return var1;
      } else {
         return !(var0.b(BlockRedstoneWire.bdp) instanceof Integer var4) ? var1 : var4;
      }
   }

   public static float cd(float var0) {
      if (ebX <= 0) {
         return var0;
      } else {
         float var1 = 628.0F / (float)ebX;
         return var0 * var1;
      }
   }

   public static int ce(float var0) {
      if (ebW == null) {
         return -1;
      } else {
         int var1 = (int)Math.round((double)((bt.bx(var0) + 1.0F) * (float)(ebW.aBj() - 1)) / 2.0);
         return ebW.iY(var1);
      }
   }

   public static int ja(int var0) {
      if (ebY == null) {
         return -1;
      } else {
         int var1 = var0 * ebY.aBj() / 255;
         return ebY.iY(var1);
      }
   }

   public static void a(net.minecraft.client.particle.ae var0, net.minecraft.world.l var1, double var2, double var4, double var6, net.optifine.render.g var8) {
      if (ebE != null || ebK != null || ece >= 0) {
         net.minecraft.util.b var9 = new net.minecraft.util.b(var2, var4, var6);
         var8.c(ecv, var9);
         int var10 = a(var1, ecv, var9, var8);
         int var11 = var10 >> 16 & 0xFF;
         int var12 = var10 >> 8 & 0xFF;
         int var13 = var10 & 0xFF;
         float var14 = (float)var11 / 255.0F;
         float var15 = (float)var12 / 255.0F;
         float var16 = (float)var13 / 255.0F;
         if (ece >= 0) {
            int var17 = ece >> 16 & 0xFF;
            int var18 = ece >> 8 & 0xFF;
            int var19 = ece & 0xFF;
            var14 *= (float)var17 / 255.0F;
            var15 *= (float)var18 / 255.0F;
            var16 *= (float)var19 / 255.0F;
         }

         var0.h(var14, var15, var16);
      }
   }

   private static int C(net.minecraft.world.l var0, net.minecraft.util.b var1) {
      return ecg < 0 ? Blocks.cQP.d(var0, var1) : ecg;
   }

   private static Vec3 z(Vec3 var0) {
      return eck == null ? var0 : eck;
   }

   private static Vec3 A(Vec3 var0) {
      return ecl == null ? var0 : ecl;
   }

   static Vec3 B(Vec3 var0) {
      return ecm == null ? var0 : ecm;
   }

   public static Vec3 a(Vec3 var0, net.minecraft.world.l var1, double var2, double var4, double var6) {
      if (ebL == null) {
         return var0;
      } else {
         int var8 = ebL.a(var1, var2, var4, var6, 3);
         int var9 = var8 >> 16 & 0xFF;
         int var10 = var8 >> 8 & 0xFF;
         int var11 = var8 & 0xFF;
         float var12 = (float)var9 / 255.0F;
         float var13 = (float)var10 / 255.0F;
         float var14 = (float)var11 / 255.0F;
         float var15 = (float)var0.dDW / 0.5F;
         float var16 = (float)var0.dDX / 0.66275F;
         float var17 = (float)var0.dDY;
         var12 *= var15;
         var13 *= var16;
         var14 *= var17;
         return ebM.at((double)var12, (double)var13, (double)var14);
      }
   }

   private static Vec3 b(Vec3 var0, net.minecraft.world.l var1, double var2, double var4, double var6) {
      if (ebN == null) {
         return var0;
      } else {
         int var8 = ebN.a(var1, var2, var4, var6, 3);
         int var9 = var8 >> 16 & 0xFF;
         int var10 = var8 >> 8 & 0xFF;
         int var11 = var8 & 0xFF;
         float var12 = (float)var9 / 255.0F;
         float var13 = (float)var10 / 255.0F;
         float var14 = (float)var11 / 255.0F;
         float var15 = (float)var0.dDW / 0.753F;
         float var16 = (float)var0.dDX / 0.8471F;
         float var17 = (float)var0.dDY;
         var12 *= var15;
         var13 *= var16;
         var14 *= var17;
         return ebO.at((double)var12, (double)var13, (double)var14);
      }
   }

   public static Vec3 a(net.minecraft.world.l var0, double var1, double var3, double var5) {
      return a(var0, var1, var3, var5, ebP, ebQ);
   }

   public static Vec3 b(net.minecraft.world.l var0, double var1, double var3, double var5) {
      return a(var0, var1, var3, var5, ebR, ebS);
   }

   public static Vec3 a(net.minecraft.world.l var0, double var1, double var3, double var5, r var7, q var8) {
      if (var7 == null) {
         return null;
      } else {
         int var9 = var7.a(var0, var1, var3, var5, 3);
         int var10 = var9 >> 16 & 0xFF;
         int var11 = var9 >> 8 & 0xFF;
         int var12 = var9 & 0xFF;
         float var13 = (float)var10 / 255.0F;
         float var14 = (float)var11 / 255.0F;
         float var15 = (float)var12 / 255.0F;
         return var8.at((double)var13, (double)var14, (double)var15);
      }
   }

   private static int a(Block var0, net.minecraft.world.l var1, net.minecraft.util.b var2, net.optifine.render.g var3) {
      r var4 = ebZ;
      if (var0 == Blocks.cQD && ecb != null) {
         var4 = ecb;
      }

      if (var0 == Blocks.cQE && eca != null) {
         var4 = eca;
      }

      if (var4 == null) {
         return -1;
      } else {
         int var5 = var3.yP();
         return var4.iY(var5);
      }
   }

   public static boolean a(World var0, float var1, int[] var2, boolean var3, float var4) {
      if (var0 == null) {
         return false;
      } else if (ebT == null) {
         return false;
      } else {
         int var5 = var0.dGB.getDimensionId();
         int var6 = var5 - ebU;
         if (var6 >= 0 && var6 < ebT.length) {
            ay var7 = ebT[var6];
            return var7 != null && var7.a(var0, var1, var2, var3, var4);
         } else {
            return false;
         }
      }
   }

   public static Vec3 a(Vec3 var0, World var1, Entity var2, float var3) {
      int var4 = var1.dGB.getDimensionId();
      switch (var4) {
         case -1:
            var0 = z(var0);
            break;
         case 0:
            net.minecraft.client.d var5 = net.minecraft.client.d.BL();
            var0 = b(var0, var5.bkd, var2.gW, var2.gX + 1.0, var2.gY);
            break;
         case 1:
            var0 = A(var0);
      }

      return var0;
   }

   public static Vec3 b(Vec3 var0, World var1, Entity var2, float var3) {
      int var4 = var1.dGB.getDimensionId();
      switch (var4) {
         case 0:
            net.minecraft.client.d var5 = net.minecraft.client.d.BL();
            var0 = a(var0, var5.bkd, var2.gW, var2.gX + 1.0, var2.gY);
            break;
         case 1:
            var0 = B(var0);
      }

      return var0;
   }

   private static int[] a(Properties var0, String var1, String var2, String var3) {
      ArrayList var4 = new ArrayList();
      Set var5 = var0.keySet();
      int var6 = 0;

      for (Object var8 : var5) {
         String var9 = (String)var8;
         String var10 = var0.getProperty(var9);
         if (var9.startsWith(var2)) {
            String var11 = net.optifine.util.aj.ax(var9, var2);
            int var12 = net.optifine.util.k.kc(var11);
            if (var12 < 0) {
               warn("Invalid spawn egg name: " + var9);
            } else {
               int var13 = hu(var10);
               if (var13 < 0) {
                  warn("Invalid spawn egg color: " + var9 + " = " + var10);
               } else {
                  while (var4.size() <= var12) {
                     var4.add(-1);
                  }

                  var4.set(var12, var13);
                  var6++;
               }
            }
         }
      }

      if (var6 <= 0) {
         return null;
      } else {
         fQ(var3 + " colors: " + var6);
         int[] var14 = new int[var4.size()];

         for (int var15 = 0; var15 < var14.length; var15++) {
            var14[var15] = (Integer)var4.get(var15);
         }

         return var14;
      }
   }

   private static int a(bs var0, ItemStack var1, int var2, int var3) {
      int var4 = var1.yP();
      int[] var5 = var2 == 0 ? ecn : eco;
      if (var5 == null) {
         return var3;
      } else if (var4 >= 0 && var4 < var5.length) {
         int var6 = var5[var4];
         return var6 < 0 ? var3 : var6;
      } else {
         return var3;
      }
   }

   public static int b(ItemStack var0, int var1, int var2) {
      if (var0 == null) {
         return var2;
      } else {
         Item var3 = var0.bP();
         return var3 == null ? var2 : (var3 instanceof bs ? a((bs)var3, var0, var1, var2) : var2);
      }
   }

   private static float[][] b(Properties var0, String var1, String var2, String var3) {
      net.minecraft.item.b[] var4 = net.minecraft.item.b.values();
      HashMap var5 = new HashMap();

      for (int var6 = 0; var6 < var4.length; var6++) {
         net.minecraft.item.b var7 = var4[var6];
         var5.put(var7.getName(), var7);
      }

      float[][] var16 = new float[var4.length][];
      int var17 = 0;

      for (Object var9 : var0.keySet()) {
         String var10 = (String)var9;
         String var11 = var0.getProperty(var10);
         if (var10.startsWith(var2)) {
            String var12 = net.optifine.util.aj.ax(var10, var2);
            if (var12.equals("lightBlue")) {
               var12 = "light_blue";
            }

            net.minecraft.item.b var13 = (net.minecraft.item.b)var5.get(var12);
            int var14 = hu(var11);
            if (var13 != null && var14 >= 0) {
               float[] var15 = new float[]{(float)(var14 >> 16 & 0xFF) / 255.0F, (float)(var14 >> 8 & 0xFF) / 255.0F, (float)(var14 & 0xFF) / 255.0F};
               var16[var13.ordinal()] = var15;
               var17++;
            } else {
               warn("Invalid color: " + var10 + " = " + var11);
            }
         }
      }

      if (var17 <= 0) {
         return null;
      } else {
         fQ(var3 + " colors: " + var17);
         return var16;
      }
   }

   private static float[] a(net.minecraft.item.b var0, float[][] var1, float[] var2) {
      if (var1 == null) {
         return var2;
      } else if (var0 == null) {
         return var2;
      } else {
         float[] var3 = var1[var0.ordinal()];
         return var3 == null ? var2 : var3;
      }
   }

   public static float[] a(net.minecraft.item.b var0, float[] var1) {
      return a(var0, ecp, var1);
   }

   public static float[] b(net.minecraft.item.b var0, float[] var1) {
      return a(var0, ecq, var1);
   }

   private static int[] c(Properties var0, String var1, String var2, String var3) {
      int[] var4 = new int[32];
      Arrays.fill(var4, -1);
      int var5 = 0;

      for (Object var7 : var0.keySet()) {
         String var8 = (String)var7;
         String var9 = var0.getProperty(var8);
         if (var8.startsWith(var2)) {
            String var10 = net.optifine.util.aj.ax(var8, var2);
            int var11 = net.minecraft.src.a.x(var10, -1);
            int var12 = hu(var9);
            if (var11 >= 0 && var11 < var4.length && var12 >= 0) {
               var4[var11] = var12;
               var5++;
            } else {
               warn("Invalid color: " + var8 + " = " + var9);
            }
         }
      }

      if (var5 <= 0) {
         return null;
      } else {
         fQ(var3 + " colors: " + var5);
         return var4;
      }
   }

   public static int bD(int var0, int var1) {
      if (ecr == null) {
         return var1;
      } else if (var0 >= 0 && var0 < ecr.length) {
         int var2 = ecr[var0];
         return var2 < 0 ? var1 : var2;
      } else {
         return var1;
      }
   }

   private static int[] d(Properties var0, String var1, String var2, String var3) {
      int[] var4 = new int[MapColor.bgZ.length];
      Arrays.fill(var4, -1);
      int var5 = 0;

      for (Object var7 : var0.keySet()) {
         String var8 = (String)var7;
         String var9 = var0.getProperty(var8);
         if (var8.startsWith(var2)) {
            String var10 = net.optifine.util.aj.ax(var8, var2);
            int var11 = hw(var10);
            int var12 = hu(var9);
            if (var11 >= 0 && var11 < var4.length && var12 >= 0) {
               var4[var11] = var12;
               var5++;
            } else {
               warn("Invalid color: " + var8 + " = " + var9);
            }
         }
      }

      if (var5 <= 0) {
         return null;
      } else {
         fQ(var3 + " colors: " + var5);
         return var4;
      }
   }

   private static int[] e(Properties var0, String var1, String var2, String var3) {
      int[] var4 = new int[net.minecraft.potion.a.djJ.length];
      Arrays.fill(var4, -1);
      int var5 = 0;

      for (Object var7 : var0.keySet()) {
         String var8 = (String)var7;
         String var9 = var0.getProperty(var8);
         if (var8.startsWith(var2)) {
            int var10 = hv(var8);
            int var11 = hu(var9);
            if (var10 >= 0 && var10 < var4.length && var11 >= 0) {
               var4[var10] = var11;
               var5++;
            } else {
               warn("Invalid color: " + var8 + " = " + var9);
            }
         }
      }

      if (var5 <= 0) {
         return null;
      } else {
         fQ(var3 + " colors: " + var5);
         return var4;
      }
   }

   private static int hv(String var0) {
      if (var0.equals("potion.water")) {
         return 0;
      } else {
         net.minecraft.potion.a[] var1 = net.minecraft.potion.a.djJ;

         for (int var2 = 0; var2 < var1.length; var2++) {
            net.minecraft.potion.a var3 = var1[var2];
            if (var3 != null && var3.getName().equals(var0)) {
               return var3.getId();
            }
         }

         return -1;
      }
   }

   public static int bE(int var0, int var1) {
      if (ect == null) {
         return var1;
      } else if (var0 >= 0 && var0 < ect.length) {
         int var2 = ect[var0];
         return var2 < 0 ? var1 : var2;
      } else {
         return var1;
      }
   }

   private static int hw(String var0) {
      return var0 == null
         ? -1
         : (
            var0.equals("air")
               ? MapColor.bha.bhL
               : (
                  var0.equals("grass")
                     ? MapColor.bhb.bhL
                     : (
                        var0.equals("sand")
                           ? MapColor.bhc.bhL
                           : (
                              var0.equals("cloth")
                                 ? MapColor.bhd.bhL
                                 : (
                                    var0.equals("tnt")
                                       ? MapColor.bhe.bhL
                                       : (
                                          var0.equals("ice")
                                             ? MapColor.bhf.bhL
                                             : (
                                                var0.equals("iron")
                                                   ? MapColor.bhg.bhL
                                                   : (
                                                      var0.equals("foliage")
                                                         ? MapColor.bhh.bhL
                                                         : (
                                                            var0.equals("clay")
                                                               ? MapColor.bhj.bhL
                                                               : (
                                                                  var0.equals("dirt")
                                                                     ? MapColor.bhk.bhL
                                                                     : (
                                                                        var0.equals("stone")
                                                                           ? MapColor.bhl.bhL
                                                                           : (
                                                                              var0.equals("water")
                                                                                 ? MapColor.bhm.bhL
                                                                                 : (
                                                                                    var0.equals("wood")
                                                                                       ? MapColor.bhn.bhL
                                                                                       : (
                                                                                          var0.equals("quartz")
                                                                                             ? MapColor.bho.bhL
                                                                                             : (
                                                                                                var0.equals("gold")
                                                                                                   ? MapColor.bhE.bhL
                                                                                                   : (
                                                                                                      var0.equals("diamond")
                                                                                                         ? MapColor.bhF.bhL
                                                                                                         : (
                                                                                                            var0.equals("lapis")
                                                                                                               ? MapColor.bhG.bhL
                                                                                                               : (
                                                                                                                  var0.equals("emerald")
                                                                                                                     ? MapColor.bhH.bhL
                                                                                                                     : (
                                                                                                                        var0.equals("podzol")
                                                                                                                           ? MapColor.bhI.bhL
                                                                                                                           : (
                                                                                                                              var0.equals("netherrack")
                                                                                                                                 ? MapColor.bhJ.bhL
                                                                                                                                 : (
                                                                                                                                    var0.equals("snow")
                                                                                                                                          || var0.equals(
                                                                                                                                             "white"
                                                                                                                                          )
                                                                                                                                       ? MapColor.bhi.bhL
                                                                                                                                       : (
                                                                                                                                          var0.equals("adobe")
                                                                                                                                                || var0.equals(
                                                                                                                                                   "orange"
                                                                                                                                                )
                                                                                                                                             ? MapColor.bhp.bhL
                                                                                                                                             : (
                                                                                                                                                var0.equals(
                                                                                                                                                      "magenta"
                                                                                                                                                   )
                                                                                                                                                   ? MapColor.bhq
                                                                                                                                                      .bhL
                                                                                                                                                   : (
                                                                                                                                                      !var0.equals(
                                                                                                                                                               "light_blue"
                                                                                                                                                            )
                                                                                                                                                            && !var0.equals(
                                                                                                                                                               "lightBlue"
                                                                                                                                                            )
                                                                                                                                                         ? (
                                                                                                                                                            var0.equals(
                                                                                                                                                                  "yellow"
                                                                                                                                                               )
                                                                                                                                                               ? MapColor.bhs
                                                                                                                                                                  .bhL
                                                                                                                                                               : (
                                                                                                                                                                  var0.equals(
                                                                                                                                                                        "lime"
                                                                                                                                                                     )
                                                                                                                                                                     ? MapColor.bht
                                                                                                                                                                        .bhL
                                                                                                                                                                     : (
                                                                                                                                                                        var0.equals(
                                                                                                                                                                              "pink"
                                                                                                                                                                           )
                                                                                                                                                                           ? MapColor.bhu
                                                                                                                                                                              .bhL
                                                                                                                                                                           : (
                                                                                                                                                                              var0.equals(
                                                                                                                                                                                    "gray"
                                                                                                                                                                                 )
                                                                                                                                                                                 ? MapColor.bhv
                                                                                                                                                                                    .bhL
                                                                                                                                                                                 : (
                                                                                                                                                                                    var0.equals(
                                                                                                                                                                                          "silver"
                                                                                                                                                                                       )
                                                                                                                                                                                       ? MapColor.bhw
                                                                                                                                                                                          .bhL
                                                                                                                                                                                       : (
                                                                                                                                                                                          var0.equals(
                                                                                                                                                                                                "cyan"
                                                                                                                                                                                             )
                                                                                                                                                                                             ? MapColor.bhx
                                                                                                                                                                                                .bhL
                                                                                                                                                                                             : (
                                                                                                                                                                                                var0.equals(
                                                                                                                                                                                                      "purple"
                                                                                                                                                                                                   )
                                                                                                                                                                                                   ? MapColor.bhy
                                                                                                                                                                                                      .bhL
                                                                                                                                                                                                   : (
                                                                                                                                                                                                      var0.equals(
                                                                                                                                                                                                            "blue"
                                                                                                                                                                                                         )
                                                                                                                                                                                                         ? MapColor.bhz
                                                                                                                                                                                                            .bhL
                                                                                                                                                                                                         : (
                                                                                                                                                                                                            var0.equals(
                                                                                                                                                                                                                  "brown"
                                                                                                                                                                                                               )
                                                                                                                                                                                                               ? MapColor.bhA
                                                                                                                                                                                                                  .bhL
                                                                                                                                                                                                               : (
                                                                                                                                                                                                                  var0.equals(
                                                                                                                                                                                                                        "green"
                                                                                                                                                                                                                     )
                                                                                                                                                                                                                     ? MapColor.bhB
                                                                                                                                                                                                                        .bhL
                                                                                                                                                                                                                     : (
                                                                                                                                                                                                                        var0.equals(
                                                                                                                                                                                                                              "red"
                                                                                                                                                                                                                           )
                                                                                                                                                                                                                           ? MapColor.bhC
                                                                                                                                                                                                                              .bhL
                                                                                                                                                                                                                           : (
                                                                                                                                                                                                                              var0.equals(
                                                                                                                                                                                                                                    "black"
                                                                                                                                                                                                                                 )
                                                                                                                                                                                                                                 ? MapColor.bhD
                                                                                                                                                                                                                                    .bhL
                                                                                                                                                                                                                                 : -1
                                                                                                                                                                                                                           )
                                                                                                                                                                                                                     )
                                                                                                                                                                                                               )
                                                                                                                                                                                                         )
                                                                                                                                                                                                   )
                                                                                                                                                                                             )
                                                                                                                                                                                       )
                                                                                                                                                                                 )
                                                                                                                                                                           )
                                                                                                                                                                     )
                                                                                                                                                               )
                                                                                                                                                         )
                                                                                                                                                         : MapColor.bhr
                                                                                                                                                            .bhL
                                                                                                                                                   )
                                                                                                                                             )
                                                                                                                                       )
                                                                                                                                 )
                                                                                                                           )
                                                                                                                     )
                                                                                                               )
                                                                                                         )
                                                                                                   )
                                                                                             )
                                                                                       )
                                                                                 )
                                                                           )
                                                                     )
                                                               )
                                                         )
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               )
         );
   }

   private static int[] aBn() {
      MapColor[] var0 = MapColor.bgZ;
      int[] var1 = new int[var0.length];
      Arrays.fill(var1, -1);

      for (int var2 = 0; var2 < var0.length && var2 < var1.length; var2++) {
         MapColor var3 = var0[var2];
         if (var3 != null) {
            var1[var2] = var3.bhK;
         }
      }

      return var1;
   }

   private static void q(int[] var0) {
      if (var0 != null) {
         MapColor[] var1 = MapColor.bgZ;
         boolean var2 = false;

         for (int var3 = 0; var3 < var1.length && var3 < var0.length; var3++) {
            MapColor var4 = var1[var3];
            if (var4 != null) {
               int var5 = var0[var3];
               if (var5 >= 0 && var4.bhK != var5) {
                  var4.bhK = var5;
                  var2 = true;
               }
            }
         }

         if (var2) {
            net.minecraft.client.d.BL().Cc().Pd();
         }
      }
   }

   private static void fQ(String var0) {
      net.minecraft.src.a.fQ("CustomColors: " + var0);
   }

   private static void warn(String var0) {
      net.minecraft.src.a.warn("CustomColors: " + var0);
   }

   public static int jb(int var0) {
      return ech < 0 ? var0 : ech;
   }

   public static int jc(int var0) {
      return eci < 0 ? var0 : eci;
   }

   public static int jd(int var0) {
      return ecj < 0 ? var0 : ecj;
   }
}
