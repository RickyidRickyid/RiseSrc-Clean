package net.minecraft.client.particle;

import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public class aj extends ae {
   private int bJU;
   private final c bJV;
   private net.minecraft.nbt.v bJW;
   boolean bJO;

   public aj(World var1, double var2, double var4, double var6, double var8, double var10, double var12, c var14, net.minecraft.nbt.n var15) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      this.uf = var8;
      this.ug = var10;
      this.uh = var12;
      this.bJV = var14;
      this.bJB = 8;
      if (var15 != null) {
         this.bJW = var15.D("Explosions", 10);
         if (this.bJW.afE() == 0) {
            this.bJW = null;
         } else {
            this.bJB = this.bJW.afE() * 2 - 1;

            for (int var16 = 0; var16 < this.bJW.afE(); var16++) {
               net.minecraft.nbt.n var17 = this.bJW.gi(var16);
               if (var17.eR("Flicker")) {
                  this.bJO = true;
                  this.bJB += 15;
                  break;
               }
            }
         }
      }
   }

   @Override
   public void a(WorldRenderer var1, Entity var2, float var3, float var4, float var5, float var6, float var7, float var8) {
   }

   @Override
   public void DY() {
      if (this.bJU == 0 && this.bJW != null) {
         boolean var1 = this.Jr();
         boolean var2 = false;
         if (this.bJW.afE() >= 3) {
            var2 = true;
         } else {
            for (int var3 = 0; var3 < this.bJW.afE(); var3++) {
               net.minecraft.nbt.n var4 = this.bJW.gi(var3);
               if (var4.eH("Type") == 1) {
                  var2 = true;
                  break;
               }
            }
         }

         String var17 = "fireworks." + (var2 ? "largeBlast" : "blast") + (var1 ? "_far" : "");
         this.bes.a(this.gW, this.gX, this.gY, var17, 20.0F, 0.95F + this.tc.nextFloat() * 0.1F, true);
      }

      if (this.bJU % 2 == 0 && this.bJW != null && this.bJU / 2 < this.bJW.afE()) {
         int var13 = this.bJU / 2;
         net.minecraft.nbt.n var15 = this.bJW.gi(var13);
         byte var18 = var15.eH("Type");
         boolean var19 = var15.eR("Trail");
         boolean var5 = var15.eR("Flicker");
         int[] var6 = var15.eP("Colors");
         int[] var7 = var15.eP("FadeColors");
         if (var6.length == 0) {
            var6 = new int[]{net.minecraft.item.ar.cZs[0]};
         }

         if (var18 == 1) {
            this.a(0.5, 4, var6, var7, var19, var5);
         } else if (var18 == 2) {
            this.a(
               0.5,
               new double[][]{
                  {0.0, 1.0},
                  {0.3455, 0.309},
                  {0.9511, 0.309},
                  {0.3795918367346939, -0.12653061224489795},
                  {0.6122448979591837, -0.8040816326530612},
                  {0.0, -0.35918367346938773}
               },
               var6,
               var7,
               var19,
               var5,
               false
            );
         } else if (var18 == 3) {
            this.a(
               0.5,
               new double[][]{
                  {0.0, 0.2},
                  {0.2, 0.2},
                  {0.2, 0.6},
                  {0.6, 0.6},
                  {0.6, 0.2},
                  {0.2, 0.2},
                  {0.2, 0.0},
                  {0.4, 0.0},
                  {0.4, -0.6},
                  {0.2, -0.6},
                  {0.2, -0.4},
                  {0.0, -0.4}
               },
               var6,
               var7,
               var19,
               var5,
               true
            );
         } else if (var18 == 4) {
            this.a(var6, var7, var19, var5);
         } else {
            this.a(0.25, 2, var6, var7, var19, var5);
         }

         int var8 = var6[0];
         float var9 = (float)((var8 & 0xFF0000) >> 16) / 255.0F;
         float var10 = (float)((var8 & 0xFF00) >> 8) / 255.0F;
         float var11 = (float)((var8 & 0xFF) >> 0) / 255.0F;
         ah var12 = new ah(this.bes, this.gW, this.gX, this.gY);
         var12.h(var9, var10, var11);
         this.bJV.a(var12);
      }

      this.bJU++;
      if (this.bJU > this.bJB) {
         if (this.bJO) {
            boolean var14 = this.Jr();
            String var16 = "fireworks." + (var14 ? "twinkle_far" : "twinkle");
            this.bes.a(this.gW, this.gX, this.gY, var16, 20.0F, 0.9F + this.tc.nextFloat() * 0.15F, true);
         }

         this.Uf();
      }
   }

   private boolean Jr() {
      net.minecraft.client.d var1 = net.minecraft.client.d.BL();
      return var1 == null || var1.Co() == null || var1.Co().O(this.gW, this.gX, this.gY) >= 256.0;
   }

   private void a(double var1, double var3, double var5, double var7, double var9, double var11, int[] var13, int[] var14, boolean var15, boolean var16) {
      ai var17 = new ai(this.bes, var1, var3, var5, var7, var9, var11, this.bJV);
      var17.aj(0.99F);
      var17.am(var15);
      var17.an(var16);
      int var18 = this.tc.nextInt(var13.length);
      var17.cu(var13[var18]);
      if (var14 != null && var14.length > 0) {
         var17.cv(var14[this.tc.nextInt(var14.length)]);
      }

      this.bJV.a(var17);
   }

   private void a(double var1, int var3, int[] var4, int[] var5, boolean var6, boolean var7) {
      double var8 = this.gW;
      double var10 = this.gX;
      double var12 = this.gY;

      for (int var14 = -var3; var14 <= var3; var14++) {
         for (int var15 = -var3; var15 <= var3; var15++) {
            for (int var16 = -var3; var16 <= var3; var16++) {
               double var17 = (double)var15 + (this.tc.nextDouble() - this.tc.nextDouble()) * 0.5;
               double var19 = (double)var14 + (this.tc.nextDouble() - this.tc.nextDouble()) * 0.5;
               double var21 = (double)var16 + (this.tc.nextDouble() - this.tc.nextDouble()) * 0.5;
               double var23 = (double)net.minecraft.util.bt.aG(var17 * var17 + var19 * var19 + var21 * var21) / var1 + this.tc.nextGaussian() * 0.05;
               this.a(var8, var10, var12, var17 / var23, var19 / var23, var21 / var23, var4, var5, var6, var7);
               if (var14 != -var3 && var14 != var3 && var15 != -var3 && var15 != var3) {
                  var16 += var3 * 2 - 1;
               }
            }
         }
      }
   }

   private void a(double var1, double[][] var3, int[] var4, int[] var5, boolean var6, boolean var7, boolean var8) {
      double var9 = var3[0][0];
      double var11 = var3[0][1];
      this.a(this.gW, this.gX, this.gY, var9 * var1, var11 * var1, 0.0, var4, var5, var6, var7);
      float var13 = this.tc.nextFloat() * (float) Math.PI;
      double var14 = var8 ? 0.034 : 0.34;

      for (int var16 = 0; var16 < 3; var16++) {
         double var17 = (double)var13 + (double)((float)var16 * (float) Math.PI) * var14;
         double var19 = var9;
         double var21 = var11;

         for (int var23 = 1; var23 < var3.length; var23++) {
            double var24 = var3[var23][0];
            double var26 = var3[var23][1];

            for (double var28 = 0.25; var28 <= 1.0; var28 += 0.25) {
               double var30 = (var19 + (var24 - var19) * var28) * var1;
               double var32 = (var21 + (var26 - var21) * var28) * var1;
               double var34 = var30 * Math.sin(var17);
               var30 *= Math.cos(var17);

               for (double var36 = -1.0; var36 <= 1.0; var36 += 2.0) {
                  this.a(this.gW, this.gX, this.gY, var30 * var36, var32, var34 * var36, var4, var5, var6, var7);
               }
            }

            var19 = var24;
            var21 = var26;
         }
      }
   }

   private void a(int[] var1, int[] var2, boolean var3, boolean var4) {
      double var5 = this.tc.nextGaussian() * 0.05;
      double var7 = this.tc.nextGaussian() * 0.05;

      for (int var9 = 0; var9 < 70; var9++) {
         double var10 = this.uf * 0.5 + this.tc.nextGaussian() * 0.15 + var5;
         double var12 = this.uh * 0.5 + this.tc.nextGaussian() * 0.15 + var7;
         double var14 = this.ug * 0.5 + this.tc.nextDouble() * 0.5;
         this.a(this.gW, this.gX, this.gY, var10, var14, var12, var1, var2, var3, var4);
      }
   }

   @Override
   public int Jd() {
      return 0;
   }
}
