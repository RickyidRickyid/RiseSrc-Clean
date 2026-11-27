package net.optifine;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;

public class r implements y {
   public String gK = null;
   public String cdg = null;
   private int ebj = -1;
   private net.optifine.config.j[] dYY = null;
   private String ebk = null;
   private int lr = -1;
   private int ebl = 0;
   private int ebm = 0;
   private int width = 0;
   private int height = 0;
   private int[] ebn = null;
   private float[][] ebo = null;
   private static final int ebp = -1;
   private static final int ebq = 0;
   private static final int ebr = 1;
   private static final int ebs = 2;
   public static final String ebt = "vanilla";
   public static final String ebu = "grid";
   public static final String ebv = "fixed";
   public static final String[] ebw = new String[]{"vanilla", "grid", "fixed"};
   public static final String ebx = "format";
   public static final String eby = "blocks";
   public static final String ebz = "source";
   public static final String ebA = "color";
   public static final String ebB = "yVariance";
   public static final String ebC = "yOffset";

   public r(Properties var1, String var2, int var3, int var4, String var5) {
      net.optifine.config.a var6 = new net.optifine.config.a("Colormap");
      this.gK = var6.gS(var2);
      this.cdg = var6.gT(var2);
      this.ebj = this.hr(var1.getProperty("format", var5));
      this.dYY = var6.hL(var1.getProperty("blocks"));
      this.ebk = d(var1.getProperty("source"), var2, this.cdg);
      this.lr = net.optifine.config.a.N(var1.getProperty("color"), -1);
      this.ebl = var6.x(var1.getProperty("yVariance"), 0);
      this.ebm = var6.x(var1.getProperty("yOffset"), 0);
      this.width = var3;
      this.height = var4;
   }

   private int hr(String var1) {
      if (var1 == null) {
         return 0;
      } else {
         var1 = var1.trim();
         byte var3 = -1;
         label31:
         switch (var1.hashCode()) {
            case 3181382:
               if (var1.equals("grid")) {
                  boolean var6 = true;
                  return 1;
               }
               break;
            case 97445748:
               if (!var1.equals("fixed")) {
                  break;
               }

               var3 = 2;
            default:
               switch (var3) {
                  case 0:
                     return 0;
                  case 1:
                     return 1;
                  case 2:
                     return 2;
                  default:
                     break label31;
               }
            case 233102203:
               if (var1.equals("vanilla")) {
                  boolean var5 = false;
                  return 0;
               }
         }

         warn("Unknown format: " + var1);
         return -1;
      }
   }

   public boolean ha(String var1) {
      if (this.ebj != 0 && this.ebj != 1) {
         if (this.ebj != 2) {
            return false;
         }

         if (this.lr < 0) {
            this.lr = 16777215;
         }
      } else {
         if (this.ebk == null) {
            warn("Source not defined: " + var1);
            return false;
         }

         this.aBf();
         if (this.ebn == null) {
            return false;
         }

         if (this.lr < 0) {
            if (this.ebj == 0) {
               this.lr = this.bB(127, 127);
            }

            if (this.ebj == 1) {
               this.lr = this.d(net.minecraft.world.biome.j.dJw, new net.minecraft.util.b(0, 64, 0));
            }
         }
      }

      return true;
   }

   public boolean hs(String var1) {
      if (this.dYY == null) {
         this.dYY = this.aAX();
         if (this.dYY == null) {
            warn("Match blocks not defined: " + var1);
            return false;
         }
      }

      return true;
   }

   private net.optifine.config.j[] aAX() {
      Block var1 = Block.ct(this.gK);
      if (var1 != null) {
         return new net.optifine.config.j[]{new net.optifine.config.j(Block.i(var1))};
      } else {
         Pattern var2 = Pattern.compile("^block([0-9]+).*$");
         Matcher var3 = var2.matcher(this.gK);
         if (var3.matches()) {
            String var4 = var3.group(1);
            int var5 = net.minecraft.src.a.x(var4, -1);
            if (var5 >= 0) {
               return new net.optifine.config.j[]{new net.optifine.config.j(var5)};
            }
         }

         net.optifine.config.a var6 = new net.optifine.config.a("Colormap");
         return var6.hM(this.gK);
      }
   }

   private void aBf() {
      try {
         this.ebn = null;
         if (this.ebk == null) {
            return;
         }

         String var1 = this.ebk + ".png";
         ResourceLocation var2 = new ResourceLocation(var1);
         InputStream var3 = net.minecraft.src.a.u(var2);
         if (var3 == null) {
            return;
         }

         BufferedImage var4 = TextureUtil.d(var3);
         if (var4 == null) {
            return;
         }

         int var5 = var4.getWidth();
         int var6 = var4.getHeight();
         boolean var7 = this.width < 0 || this.width == var5;
         boolean var8 = this.height < 0 || this.height == var6;
         if (!var7 || !var8) {
            fQ("Non-standard palette size: " + var5 + "x" + var6 + ", should be: " + this.width + "x" + this.height + ", path: " + var1);
         }

         this.width = var5;
         this.height = var6;
         if (this.width <= 0 || this.height <= 0) {
            warn("Invalid palette size: " + var5 + "x" + var6 + ", path: " + var1);
            return;
         }

         this.ebn = new int[var5 * var6];
         var4.getRGB(0, 0, var5, var6, this.ebn, 0, var5);
      } catch (IOException var9) {
         var9.printStackTrace();
      }
   }

   private static void fQ(String var0) {
      net.minecraft.src.a.fQ("CustomColors: " + var0);
   }

   private static void warn(String var0) {
      net.minecraft.src.a.warn("CustomColors: " + var0);
   }

   private static String d(String var0, String var1, String var2) {
      if (var0 != null) {
         var0 = var0.trim();
         String var7 = ".png";
         if (var0.endsWith(".png")) {
            var0 = var0.substring(0, var0.length() - ".png".length());
         }

         return aa(var0, var2);
      } else {
         String var3 = var1;
         int var4 = var1.lastIndexOf(47);
         if (var4 >= 0) {
            var3 = var1.substring(var4 + 1);
         }

         int var5 = var3.lastIndexOf(46);
         if (var5 >= 0) {
            var3 = var3.substring(0, var5);
         }

         return aa(var3, var2);
      }
   }

   private static String aa(String var0, String var1) {
      var0 = net.optifine.util.ak.M(var0, var1);
      if (!var0.startsWith(var1) && !var0.startsWith("textures/") && !var0.startsWith("mcpatcher/")) {
         var0 = var1 + "/" + var0;
      }

      if (var0.endsWith(".png")) {
         var0 = var0.substring(0, var0.length() - 4);
      }

      String var2 = "textures/blocks/";
      if (var0.startsWith("textures/blocks/")) {
         var0 = var0.substring("textures/blocks/".length());
      }

      if (var0.startsWith("/")) {
         var0 = var0.substring(1);
      }

      return var0;
   }

   public boolean a(BlockStateBase var1) {
      return net.optifine.config.k.a(var1, this.dYY);
   }

   public int aBg() {
      if (this.ebj == 2) {
         return this.lr;
      } else {
         int var1 = s.of.nextInt(this.ebn.length);
         return this.ebn[var1];
      }
   }

   public int iY(int var1) {
      var1 = net.minecraft.src.a.A(var1, 0, this.ebn.length - 1);
      return this.ebn[var1] & 16777215;
   }

   public int bB(int var1, int var2) {
      var1 = net.minecraft.src.a.A(var1, 0, this.width - 1);
      var2 = net.minecraft.src.a.A(var2, 0, this.height - 1);
      return this.ebn[var2 * this.width + var1] & 16777215;
   }

   public float[][] aBh() {
      if (this.ebo == null) {
         this.ebo = p(this.ebn);
      }

      return this.ebo;
   }

   @Override
   public int c(IBlockState var1, net.minecraft.world.l var2, net.minecraft.util.b var3) {
      return this.A(var2, var3);
   }

   public int A(net.minecraft.world.l var1, net.minecraft.util.b var2) {
      net.minecraft.world.biome.j var3 = s.B(var1, var2);
      return this.b(var3, var2);
   }

   @Override
   public boolean aBi() {
      return this.ebj == 2;
   }

   public int b(net.minecraft.world.biome.j var1, net.minecraft.util.b var2) {
      return this.ebj == 0 ? this.c(var1, var2) : (this.ebj == 1 ? this.d(var1, var2) : this.lr);
   }

   public int a(net.minecraft.world.l var1, double var2, double var4, double var6, int var8) {
      if (this.ebj == 2) {
         return this.lr;
      } else {
         int var9 = bt.aI(var2);
         int var10 = bt.aI(var4);
         int var11 = bt.aI(var6);
         int var12 = 0;
         int var13 = 0;
         int var14 = 0;
         int var15 = 0;
         d var16 = new d(0, 0, 0);

         for (int var17 = var9 - var8; var17 <= var9 + var8; var17++) {
            for (int var18 = var11 - var8; var18 <= var11 + var8; var18++) {
               var16.ah(var17, var10, var18);
               int var19 = this.A(var1, var16);
               var12 += var19 >> 16 & 0xFF;
               var13 += var19 >> 8 & 0xFF;
               var14 += var19 & 0xFF;
               var15++;
            }
         }

         int var20 = var12 / var15;
         int var21 = var13 / var15;
         int var22 = var14 / var15;
         return var20 << 16 | var21 << 8 | var22;
      }
   }

   private int c(net.minecraft.world.biome.j var1, net.minecraft.util.b var2) {
      double var3 = (double)bt.I(var1.bi(var2), 0.0F, 1.0F);
      double var5 = (double)bt.I(var1.axN(), 0.0F, 1.0F);
      var5 *= var3;
      int var7 = (int)((1.0 - var3) * (double)(this.width - 1));
      int var8 = (int)((1.0 - var5) * (double)(this.height - 1));
      return this.bB(var7, var8);
   }

   private int d(net.minecraft.world.biome.j var1, net.minecraft.util.b var2) {
      int var3 = var1.dKE;
      int var4 = var2.xg() - this.ebm;
      if (this.ebl > 0) {
         int var5 = var2.xf() << 16 + var2.xj();
         int var6 = net.minecraft.src.a.hh(var5);
         int var7 = this.ebl * 2 + 1;
         int var8 = (var6 & 0xFF) % var7 - this.ebl;
         var4 += var8;
      }

      return this.bB(var3, var4);
   }

   public int aBj() {
      return this.ebj == 2 ? 1 : this.ebn.length;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   private static float[][] p(int[] var0) {
      float[][] var1 = new float[var0.length][3];

      for (int var2 = 0; var2 < var0.length; var2++) {
         int var3 = var0[var2];
         float var4 = (float)(var3 >> 16 & 0xFF) / 255.0F;
         float var5 = (float)(var3 >> 8 & 0xFF) / 255.0F;
         float var6 = (float)(var3 & 0xFF) / 255.0F;
         float[] var7 = var1[var2];
         var7[0] = var4;
         var7[1] = var5;
         var7[2] = var6;
      }

      return var1;
   }

   public void a(net.optifine.config.j var1) {
      if (this.dYY == null) {
         this.dYY = new net.optifine.config.j[0];
      }

      this.dYY = (net.optifine.config.j[])net.minecraft.src.a.a(this.dYY, var1);
   }

   public void bC(int var1, int var2) {
      net.optifine.config.j var3 = this.iZ(var1);
      if (var3 != null) {
         if (var2 >= 0) {
            var3.js(var2);
         }
      } else {
         this.a(new net.optifine.config.j(var1, var2));
      }
   }

   private net.optifine.config.j iZ(int var1) {
      if (this.dYY != null) {
         for (net.optifine.config.j var5 : this.dYY) {
            if (var5.AI() == var1) {
               return var5;
            }
         }
      }

      return null;
   }

   public int[] aBk() {
      if (this.dYY == null) {
         return null;
      } else {
         HashSet var1 = new HashSet();

         for (net.optifine.config.j var5 : this.dYY) {
            if (var5.AI() >= 0) {
               var1.add(var5.AI());
            }
         }

         Integer[] var6 = var1.toArray(new Integer[var1.size()]);
         int[] var7 = new int[var6.length];

         for (int var8 = 0; var8 < var6.length; var8++) {
            var7[var8] = var6[var8];
         }

         return var7;
      }
   }

   @Override
   public String toString() {
      return this.cdg + "/" + this.gK + ", blocks: " + net.minecraft.src.a.c(this.dYY) + ", source: " + this.ebk;
   }
}
