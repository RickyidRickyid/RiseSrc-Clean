package net.optifine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class am {
   public String ebk = null;
   private int eeW = -1;
   private int eeX = -1;
   private int eeY = -1;
   private int eeZ = -1;
   private int edP = 1;
   private boolean efa = false;
   private float cKe = 1.0F;
   private float[] efb;
   private net.optifine.config.o efc;
   private int efd;
   private boolean efe;
   private boolean eff;
   private boolean efg;
   public net.minecraft.world.biome.j[] dIl;
   public net.optifine.config.o dZf;
   private float efh;
   private net.optifine.util.ai efi;
   public int efj;
   private World efk;
   public static final float[] efl = new float[]{1.0F, 0.0F, 0.0F};
   private static final String efm = "clear";
   private static final String efn = "rain";
   private static final String efo = "thunder";

   public am(Properties var1, String var2) {
      this.efb = efl;
      this.efc = null;
      this.efd = 8;
      this.efe = true;
      this.eff = false;
      this.efg = false;
      this.dIl = null;
      this.dZf = null;
      this.efh = 1.0F;
      this.efi = null;
      this.efj = -1;
      this.efk = null;
      net.optifine.config.a var3 = new net.optifine.config.a("CustomSky");
      this.ebk = var1.getProperty("source", var2);
      this.eeW = this.hI(var1.getProperty("startFadeIn"));
      this.eeX = this.hI(var1.getProperty("endFadeIn"));
      this.eeY = this.hI(var1.getProperty("startFadeOut"));
      this.eeZ = this.hI(var1.getProperty("endFadeOut"));
      this.edP = net.optifine.render.b.iA(var1.getProperty("blend"));
      this.efa = this.p(var1.getProperty("rotate"), true);
      this.cKe = this.b(var1.getProperty("speed"), 1.0F);
      this.efb = this.a(var1.getProperty("axis"), efl);
      this.efc = var3.hz(var1.getProperty("days"));
      this.efd = var3.x(var1.getProperty("daysLoop"), 8);
      List var4 = this.hH(var1.getProperty("weather", "clear"));
      this.efe = var4.contains("clear");
      this.eff = var4.contains("rain");
      this.efg = var4.contains("thunder");
      this.dIl = var3.hO(var1.getProperty("biomes"));
      this.dZf = var3.hz(var1.getProperty("heights"));
      this.efh = this.b(var1.getProperty("transition"), 1.0F);
   }

   private List<String> hH(String var1) {
      List var2 = Arrays.asList("clear", "rain", "thunder");
      ArrayList var3 = new ArrayList();
      String[] var4 = net.minecraft.src.a.V(var1, " ");

      for (int var5 = 0; var5 < var4.length; var5++) {
         String var6 = var4[var5];
         if (!var2.contains(var6)) {
            net.minecraft.src.a.warn("Unknown weather: " + var6);
         } else {
            var3.add(var6);
         }
      }

      return var3;
   }

   private int hI(String var1) {
      if (var1 == null) {
         return -1;
      } else {
         String[] var2 = net.minecraft.src.a.V(var1, ":");
         if (var2.length != 2) {
            net.minecraft.src.a.warn("Invalid time: " + var1);
            return -1;
         } else {
            String var3 = var2[0];
            String var4 = var2[1];
            int var5 = net.minecraft.src.a.x(var3, -1);
            int var6 = net.minecraft.src.a.x(var4, -1);
            if (var5 >= 0 && var5 <= 23 && var6 >= 0 && var6 <= 59) {
               var5 -= 6;
               if (var5 < 0) {
                  var5 += 24;
               }

               return var5 * 1000 + (int)((double)var6 / 60.0 * 1000.0);
            } else {
               net.minecraft.src.a.warn("Invalid time: " + var1);
               return -1;
            }
         }
      }
   }

   private boolean p(String var1, boolean var2) {
      if (var1 == null) {
         return var2;
      } else if (var1.equalsIgnoreCase("true")) {
         return true;
      } else if (var1.equalsIgnoreCase("false")) {
         return false;
      } else {
         net.minecraft.src.a.warn("Unknown boolean: " + var1);
         return var2;
      }
   }

   private float b(String var1, float var2) {
      if (var1 == null) {
         return var2;
      } else {
         float var3 = net.minecraft.src.a.b(var1, Float.MIN_VALUE);
         if (var3 == Float.MIN_VALUE) {
            net.minecraft.src.a.warn("Invalid value: " + var1);
            return var2;
         } else {
            return var3;
         }
      }
   }

   private float[] a(String var1, float[] var2) {
      if (var1 == null) {
         return var2;
      } else {
         String[] var3 = net.minecraft.src.a.V(var1, " ");
         if (var3.length != 3) {
            net.minecraft.src.a.warn("Invalid axis: " + var1);
            return var2;
         } else {
            float[] var4 = new float[3];

            for (int var5 = 0; var5 < var3.length; var5++) {
               var4[var5] = net.minecraft.src.a.b(var3[var5], Float.MIN_VALUE);
               if (var4[var5] == Float.MIN_VALUE) {
                  net.minecraft.src.a.warn("Invalid axis: " + var1);
                  return var2;
               }

               if (var4[var5] < -1.0F || var4[var5] > 1.0F) {
                  net.minecraft.src.a.warn("Invalid axis values: " + var1);
                  return var2;
               }
            }

            float var9 = var4[0];
            float var6 = var4[1];
            float var7 = var4[2];
            if (var9 * var9 + var6 * var6 + var7 * var7 < 1.0E-5F) {
               net.minecraft.src.a.warn("Invalid axis values: " + var1);
               return var2;
            } else {
               return new float[]{var7, var6, -var9};
            }
         }
      }
   }

   public boolean ha(String var1) {
      if (this.ebk == null) {
         net.minecraft.src.a.warn("No source texture: " + var1);
         return false;
      } else {
         this.ebk = net.optifine.util.ak.M(this.ebk, net.optifine.util.ak.kh(var1));
         if (this.eeW >= 0 && this.eeX >= 0 && this.eeZ >= 0) {
            int var2 = this.jf(this.eeX - this.eeW);
            if (this.eeY < 0) {
               this.eeY = this.jf(this.eeZ - var2);
               if (this.aj(this.eeY, this.eeW, this.eeX)) {
                  this.eeY = this.eeX;
               }
            }

            int var3 = this.jf(this.eeY - this.eeX);
            int var4 = this.jf(this.eeZ - this.eeY);
            int var5 = this.jf(this.eeW - this.eeZ);
            int var6 = var2 + var3 + var4 + var5;
            if (var6 != 24000) {
               net.minecraft.src.a.warn("Invalid fadeIn/fadeOut times, sum is not 24h: " + var6);
               return false;
            } else if (this.cKe < 0.0F) {
               net.minecraft.src.a.warn("Invalid speed: " + this.cKe);
               return false;
            } else if (this.efd <= 0) {
               net.minecraft.src.a.warn("Invalid daysLoop: " + this.efd);
               return false;
            } else {
               return true;
            }
         } else {
            net.minecraft.src.a.warn("Invalid times, required are: startFadeIn, endFadeIn and endFadeOut.");
            return false;
         }
      }
   }

   private int jf(int var1) {
      while (var1 >= 24000) {
         var1 -= 24000;
      }

      while (var1 < 0) {
         var1 += 24000;
      }

      return var1;
   }

   public void a(World var1, int var2, float var3, float var4, float var5) {
      float var6 = this.s(var1);
      float var7 = this.D(var4, var5);
      float var8 = this.jg(var2);
      float var9 = var6 * var7 * var8;
      var9 = net.minecraft.src.a.F(var9, 0.0F, 1.0F);
      if (var9 >= 1.0E-4F) {
         GlStateManager.ap(this.efj);
         net.optifine.render.b.i(this.edP, var9);
         GlStateManager.KH();
         if (this.efa) {
            float var10 = 0.0F;
            if (this.cKe != (float)Math.round(this.cKe)) {
               long var11 = (var1.getWorldTime() + 18000L) / 24000L;
               double var13 = (double)(this.cKe % 1.0F);
               double var15 = (double)var11 * var13;
               var10 = (float)(var15 % 1.0);
            }

            GlStateManager.d(360.0F * (var10 + var3 * this.cKe), this.efb[0], this.efb[1], this.efb[2]);
         }

         Tessellator var18 = Tessellator.LU();
         GlStateManager.d(90.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.d(-90.0F, 0.0F, 0.0F, 1.0F);
         this.a(var18, 4);
         GlStateManager.KH();
         GlStateManager.d(90.0F, 1.0F, 0.0F, 0.0F);
         this.a(var18, 1);
         GlStateManager.KI();
         GlStateManager.KH();
         GlStateManager.d(-90.0F, 1.0F, 0.0F, 0.0F);
         this.a(var18, 0);
         GlStateManager.KI();
         GlStateManager.d(90.0F, 0.0F, 0.0F, 1.0F);
         this.a(var18, 5);
         GlStateManager.d(90.0F, 0.0F, 0.0F, 1.0F);
         this.a(var18, 2);
         GlStateManager.d(90.0F, 0.0F, 0.0F, 1.0F);
         this.a(var18, 3);
         GlStateManager.KI();
      }
   }

   private float s(World var1) {
      if (this.dIl == null && this.dZf == null) {
         return 1.0F;
      } else {
         float var2 = this.t(var1);
         if (this.efi == null) {
            this.efi = new net.optifine.util.ai(var2, this.efh);
         }

         return this.efi.cr(var2);
      }
   }

   private float t(World var1) {
      Entity var2 = net.minecraft.client.d.BL().Co();
      if (var2 == null) {
         return 0.0F;
      } else {
         net.minecraft.util.b var3 = var2.yY();
         if (this.dIl != null) {
            net.minecraft.world.biome.j var4 = var1.aF(var3);
            if (var4 == null) {
               return 0.0F;
            }

            if (!net.optifine.config.k.a(var4, this.dIl)) {
               return 0.0F;
            }
         }

         return this.dZf != null && !this.dZf.jt(var3.xg()) ? 0.0F : 1.0F;
      }
   }

   private float D(float var1, float var2) {
      float var3 = 1.0F - var1;
      float var4 = var1 - var2;
      float var5 = 0.0F;
      if (this.efe) {
         var5 += var3;
      }

      if (this.eff) {
         var5 += var4;
      }

      if (this.efg) {
         var5 += var2;
      }

      return net.optifine.util.ae.F(var5, 0.0F, 1.0F);
   }

   private float jg(int var1) {
      if (this.aj(var1, this.eeW, this.eeX)) {
         int var4 = this.jf(this.eeX - this.eeW);
         int var5 = this.jf(var1 - this.eeW);
         return (float)var5 / (float)var4;
      } else if (this.aj(var1, this.eeX, this.eeY)) {
         return 1.0F;
      } else if (this.aj(var1, this.eeY, this.eeZ)) {
         int var2 = this.jf(this.eeZ - this.eeY);
         int var3 = this.jf(var1 - this.eeY);
         return 1.0F - (float)var3 / (float)var2;
      } else {
         return 0.0F;
      }
   }

   private void a(Tessellator var1, int var2) {
      WorldRenderer var3 = var1.LV();
      double var4 = (double)(var2 % 3) / 3.0;
      double var6 = (double)(var2 / 3) / 2.0;
      var3.a(7, DefaultVertexFormats.cfe);
      var3.H(-100.0, -100.0, -100.0).s(var4, var6).Mj();
      var3.H(-100.0, -100.0, 100.0).s(var4, var6 + 0.5).Mj();
      var3.H(100.0, -100.0, 100.0).s(var4 + 0.3333333333333333, var6 + 0.5).Mj();
      var3.H(100.0, -100.0, -100.0).s(var4 + 0.3333333333333333, var6).Mj();
      var1.qu();
   }

   public boolean b(World var1, int var2) {
      if (var1 != this.efk) {
         this.efk = var1;
         this.efi = null;
      }

      if (this.aj(var2, this.eeZ, this.eeW)) {
         return false;
      } else if (this.efc == null) {
         return true;
      } else {
         long var3 = var1.getWorldTime();
         long var5 = var3 - (long)this.eeW;

         while (var5 < 0L) {
            var5 += (long)(24000 * this.efd);
         }

         int var7 = (int)(var5 / 24000L);
         int var8 = var7 % this.efd;
         return this.efc.jt(var8);
      }
   }

   private boolean aj(int var1, int var2, int var3) {
      return var2 <= var3 ? var1 >= var2 && var1 <= var3 : var1 >= var2 || var1 <= var3;
   }

   @Override
   public String toString() {
      return this.ebk + ", " + this.eeW + "-" + this.eeX + " " + this.eeY + "-" + this.eeZ;
   }
}
