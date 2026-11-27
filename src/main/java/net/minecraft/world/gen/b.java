package net.minecraft.world.gen;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.aa;
import net.minecraft.init.Blocks;
import net.minecraft.util.be;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class b implements net.minecraft.world.chunk.h {
   private final Random dNz;
   private final s dNA;
   private final s dNB;
   private final s dNC;
   public s dND;
   public s dNE;
   private final World dNF;
   private double[] dNG;
   private net.minecraft.world.biome.j[] dNH;
   double[] dNI;
   double[] dNJ;
   double[] dNK;
   double[] dNL;
   double[] dNM;

   public b(World var1, long var2) {
      this.dNF = var1;
      this.dNz = new Random(var2);
      this.dNA = new s(this.dNz, 16);
      this.dNB = new s(this.dNz, 16);
      this.dNC = new s(this.dNz, 8);
      this.dND = new s(this.dNz, 10);
      this.dNE = new s(this.dNz, 16);
   }

   public void a(int var1, int var2, net.minecraft.world.chunk.f var3) {
      byte var4 = 2;
      byte var5 = 3;
      byte var6 = 33;
      byte var7 = 3;
      this.dNG = this.a(this.dNG, var1 * 2, 0, var2 * 2, 3, 33, 3);

      for (int var8 = 0; var8 < 2; var8++) {
         for (int var9 = 0; var9 < 2; var9++) {
            for (int var10 = 0; var10 < 32; var10++) {
               double var11 = 0.25;
               double var13 = this.dNG[((var8 + 0) * 3 + var9 + 0) * 33 + var10 + 0];
               double var15 = this.dNG[((var8 + 0) * 3 + var9 + 1) * 33 + var10 + 0];
               double var17 = this.dNG[((var8 + 1) * 3 + var9 + 0) * 33 + var10 + 0];
               double var19 = this.dNG[((var8 + 1) * 3 + var9 + 1) * 33 + var10 + 0];
               double var21 = (this.dNG[((var8 + 0) * 3 + var9 + 0) * 33 + var10 + 1] - var13) * 0.25;
               double var23 = (this.dNG[((var8 + 0) * 3 + var9 + 1) * 33 + var10 + 1] - var15) * 0.25;
               double var25 = (this.dNG[((var8 + 1) * 3 + var9 + 0) * 33 + var10 + 1] - var17) * 0.25;
               double var27 = (this.dNG[((var8 + 1) * 3 + var9 + 1) * 33 + var10 + 1] - var19) * 0.25;

               for (int var29 = 0; var29 < 4; var29++) {
                  double var30 = 0.125;
                  double var32 = var13;
                  double var34 = var15;
                  double var36 = (var17 - var13) * 0.125;
                  double var38 = (var19 - var15) * 0.125;

                  for (int var40 = 0; var40 < 8; var40++) {
                     double var41 = 0.125;
                     double var43 = var32;
                     double var45 = (var34 - var32) * 0.125;

                     for (int var47 = 0; var47 < 8; var47++) {
                        IBlockState var48 = null;
                        if (var43 > 0.0) {
                           var48 = Blocks.cQZ.yz();
                        }

                        int var49 = var40 + var8 * 8;
                        int var50 = var29 + var10 * 4;
                        int var51 = var47 + var9 * 8;
                        var3.a(var49, var50, var51, var48);
                        var43 += var45;
                     }

                     var32 += var36;
                     var34 += var38;
                  }

                  var13 += var21;
                  var15 += var23;
                  var17 += var25;
                  var19 += var27;
               }
            }
         }
      }
   }

   public void a(net.minecraft.world.chunk.f var1) {
      for (int var2 = 0; var2 < 16; var2++) {
         for (int var3 = 0; var3 < 16; var3++) {
            boolean var4 = true;
            int var5 = -1;
            IBlockState var6 = Blocks.cQZ.yz();
            IBlockState var7 = Blocks.cQZ.yz();

            for (int var8 = 127; var8 >= 0; var8--) {
               IBlockState var9 = var1.S(var2, var8, var3);
               if (var9.dg().xO() == Material.bhM) {
                  var5 = -1;
               } else if (var9.dg() == Blocks.cOt) {
                  if (var5 == -1) {
                     var5 = 1;
                     if (var8 >= 0) {
                        var1.a(var2, var8, var3, var6);
                     } else {
                        var1.a(var2, var8, var3, var7);
                     }
                  } else if (var5 > 0) {
                     var5--;
                     var1.a(var2, var8, var3, var7);
                  }
               }
            }
         }
      }
   }

   @Override
   public net.minecraft.world.chunk.a J(int var1, int var2) {
      this.dNz.setSeed((long)var1 * 341873128712L + (long)var2 * 132897987541L);
      net.minecraft.world.chunk.f var3 = new net.minecraft.world.chunk.f();
      this.dNH = this.dNF.awb().b(this.dNH, var1 * 16, var2 * 16, 16, 16);
      this.a(var1, var2, var3);
      this.a(var3);
      net.minecraft.world.chunk.a var4 = new net.minecraft.world.chunk.a(this.dNF, var3, var1, var2);
      byte[] var5 = var4.ayp();

      for (int var6 = 0; var6 < var5.length; var6++) {
         var5[var6] = (byte)this.dNH[var6].dKE;
      }

      var4.ayk();
      return var4;
   }

   private double[] a(double[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (var1 == null) {
         var1 = new double[var5 * var6 * var7];
      }

      double var8 = 684.412;
      double var10 = 684.412;
      this.dNL = this.dND.a(this.dNL, var2, var4, var5, var7, 1.121, 1.121, 0.5);
      this.dNM = this.dNE.a(this.dNM, var2, var4, var5, var7, 200.0, 200.0, 0.5);
      var8 *= 2.0;
      this.dNI = this.dNC.a(this.dNI, var2, var3, var4, var5, var6, var7, var8 / 80.0, 4.277575000000001, var8 / 80.0);
      this.dNJ = this.dNA.a(this.dNJ, var2, var3, var4, var5, var6, var7, var8, 684.412, var8);
      this.dNK = this.dNB.a(this.dNK, var2, var3, var4, var5, var6, var7, var8, 684.412, var8);
      int var12 = 0;

      for (int var13 = 0; var13 < var5; var13++) {
         for (int var14 = 0; var14 < var7; var14++) {
            float var15 = (float)(var13 + var2) / 1.0F;
            float var16 = (float)(var14 + var4) / 1.0F;
            float var17 = 100.0F - bt.bK(var15 * var15 + var16 * var16) * 8.0F;
            if (var17 > 80.0F) {
               var17 = 80.0F;
            }

            if (var17 < -100.0F) {
               var17 = -100.0F;
            }

            for (int var18 = 0; var18 < var6; var18++) {
               double var19 = 0.0;
               double var21 = this.dNJ[var12] / 512.0;
               double var23 = this.dNK[var12] / 512.0;
               double var25 = (this.dNI[var12] / 10.0 + 1.0) / 2.0;
               if (var25 < 0.0) {
                  var19 = var21;
               } else if (var25 > 1.0) {
                  var19 = var23;
               } else {
                  var19 = var21 + (var23 - var21) * var25;
               }

               var19 -= 8.0;
               var19 += (double)var17;
               byte var27 = 2;
               if (var18 > var6 / 2 - var27) {
                  double var28 = (double)((float)(var18 - (var6 / 2 - var27)) / 64.0F);
                  var28 = bt.aj(var28, 0.0, 1.0);
                  var19 = var19 * (1.0 - var28) + -3000.0 * var28;
               }

               var27 = 8;
               if (var18 < var27) {
                  double var36 = (double)((float)(var27 - var18) / ((float)var27 - 1.0F));
                  var19 = var19 * (1.0 - var36) + -30.0 * var36;
               }

               var1[var12] = var19;
               var12++;
            }
         }
      }

      return var1;
   }

   @Override
   public boolean G(int var1, int var2) {
      return true;
   }

   @Override
   public void a(net.minecraft.world.chunk.h var1, int var2, int var3) {
      BlockFalling.aXZ = true;
      net.minecraft.util.b var4 = new net.minecraft.util.b(var2 * 16, 0, var3 * 16);
      this.dNF.aF(var4.C(16, 0, 16)).a(this.dNF, this.dNF.dGA, var4);
      BlockFalling.aXZ = false;
   }

   @Override
   public boolean a(net.minecraft.world.chunk.h var1, net.minecraft.world.chunk.a var2, int var3, int var4) {
      return false;
   }

   @Override
   public boolean a(boolean var1, be var2) {
      return true;
   }

   @Override
   public void HV() {
   }

   @Override
   public boolean HW() {
      return false;
   }

   @Override
   public boolean HX() {
      return true;
   }

   @Override
   public String HY() {
      return "RandomLevelSource";
   }

   @Override
   public List<net.minecraft.world.biome.m> a(aa var1, net.minecraft.util.b var2) {
      return this.dNF.aF(var2).a(var1);
   }

   @Override
   public net.minecraft.util.b a(World var1, String var2, net.minecraft.util.b var3) {
      return null;
   }

   @Override
   public int HZ() {
      return 0;
   }

   @Override
   public void a(net.minecraft.world.chunk.a var1, int var2, int var3) {
   }

   @Override
   public net.minecraft.world.chunk.a H(net.minecraft.util.b var1) {
      return this.J(var1.xf() >> 4, var1.xj() >> 4);
   }
}
