package net.minecraft.world.gen;

import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.entity.aa;
import net.minecraft.init.Blocks;
import net.minecraft.util.be;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import net.minecraft.world.ap;
import net.minecraft.world.gen.feature.v;
import net.minecraft.world.gen.structure.bb;

public class d implements net.minecraft.world.chunk.h {
   private final Random dNW;
   private final s dNX;
   private final s dNY;
   private final s dNZ;
   private final t dOa;
   public s dNE;
   public s dOb;
   public s dOc;
   private final World dOd;
   private final boolean dOe;
   private final ap dOf;
   private final double[] dOg;
   private final float[] dOh;
   private g dOi;
   private Block dOj = Blocks.cOB;
   private double[] dOk = new double[256];
   private final m dOl = new n();
   private final net.minecraft.world.gen.structure.m dOm = new net.minecraft.world.gen.structure.m();
   private final net.minecraft.world.gen.structure.u dOn = new net.minecraft.world.gen.structure.u();
   private final net.minecraft.world.gen.structure.h dOo = new net.minecraft.world.gen.structure.h();
   private final net.minecraft.world.gen.structure.k dOp = new net.minecraft.world.gen.structure.k();
   private final m dOq = new p();
   private final bb dOr = new bb();
   private net.minecraft.world.biome.j[] dNH;
   double[] dOs;
   double[] dOt;
   double[] dOu;
   double[] dOv;

   public d(World var1, long var2, boolean var4, String var5) {
      this.dOd = var1;
      this.dOe = var4;
      this.dOf = var1.awt().axo();
      this.dNW = new Random(var2);
      this.dNX = new s(this.dNW, 16);
      this.dNY = new s(this.dNW, 16);
      this.dNZ = new s(this.dNW, 8);
      this.dOa = new t(this.dNW, 4);
      this.dNE = new s(this.dNW, 10);
      this.dOb = new s(this.dNW, 16);
      this.dOc = new s(this.dNW, 8);
      this.dOg = new double[825];
      this.dOh = new float[25];

      for (int var6 = -2; var6 <= 2; var6++) {
         for (int var7 = -2; var7 <= 2; var7++) {
            float var8 = 10.0F / bt.bK((float)(var6 * var6 + var7 * var7) + 0.2F);
            this.dOh[var6 + 2 + (var7 + 2) * 5] = var8;
         }
      }

      if (var5 != null) {
         this.dOi = h.gK(var5).ayU();
         this.dOj = this.dOi.dPH ? Blocks.cOD : Blocks.cOB;
         var1.id(this.dOi.dPt);
      }
   }

   public void b(int var1, int var2, net.minecraft.world.chunk.f var3) {
      this.dNH = this.dOd.awb().a(this.dNH, var1 * 4 - 2, var2 * 4 - 2, 10, 10);
      this.ac(var1 * 4, 0, var2 * 4);

      for (int var4 = 0; var4 < 4; var4++) {
         int var5 = var4 * 5;
         int var6 = (var4 + 1) * 5;

         for (int var7 = 0; var7 < 4; var7++) {
            int var8 = (var5 + var7) * 33;
            int var9 = (var5 + var7 + 1) * 33;
            int var10 = (var6 + var7) * 33;
            int var11 = (var6 + var7 + 1) * 33;

            for (int var12 = 0; var12 < 32; var12++) {
               double var13 = 0.125;
               double var15 = this.dOg[var8 + var12];
               double var17 = this.dOg[var9 + var12];
               double var19 = this.dOg[var10 + var12];
               double var21 = this.dOg[var11 + var12];
               double var23 = (this.dOg[var8 + var12 + 1] - var15) * 0.125;
               double var25 = (this.dOg[var9 + var12 + 1] - var17) * 0.125;
               double var27 = (this.dOg[var10 + var12 + 1] - var19) * 0.125;
               double var29 = (this.dOg[var11 + var12 + 1] - var21) * 0.125;

               for (int var31 = 0; var31 < 8; var31++) {
                  double var32 = 0.25;
                  double var34 = var15;
                  double var36 = var17;
                  double var38 = (var19 - var15) * 0.25;
                  double var40 = (var21 - var17) * 0.25;

                  for (int var42 = 0; var42 < 4; var42++) {
                     double var43 = 0.25;
                     double var45 = (var36 - var34) * 0.25;
                     double var47 = var34 - var45;

                     for (int var49 = 0; var49 < 4; var49++) {
                        if ((var47 += var45) > 0.0) {
                           var3.a(var4 * 4 + var42, var12 * 8 + var31, var7 * 4 + var49, Blocks.cOt.yz());
                        } else if (var12 * 8 + var31 < this.dOi.dPt) {
                           var3.a(var4 * 4 + var42, var12 * 8 + var31, var7 * 4 + var49, this.dOj.yz());
                        }
                     }

                     var34 += var38;
                     var36 += var40;
                  }

                  var15 += var23;
                  var17 += var25;
                  var19 += var27;
                  var21 += var29;
               }
            }
         }
      }
   }

   public void a(int var1, int var2, net.minecraft.world.chunk.f var3, net.minecraft.world.biome.j[] var4) {
      double var5 = 0.03125;
      this.dOk = this.dOa.a(this.dOk, (double)(var1 * 16), (double)(var2 * 16), 16, 16, 0.0625, 0.0625, 1.0);

      for (int var7 = 0; var7 < 16; var7++) {
         for (int var8 = 0; var8 < 16; var8++) {
            net.minecraft.world.biome.j var9 = var4[var8 + var7 * 16];
            var9.a(this.dOd, this.dNW, var3, var1 * 16 + var7, var2 * 16 + var8, this.dOk[var8 + var7 * 16]);
         }
      }
   }

   @Override
   public net.minecraft.world.chunk.a J(int var1, int var2) {
      this.dNW.setSeed((long)var1 * 341873128712L + (long)var2 * 132897987541L);
      net.minecraft.world.chunk.f var3 = new net.minecraft.world.chunk.f();
      this.b(var1, var2, var3);
      this.dNH = this.dOd.awb().b(this.dNH, var1 * 16, var2 * 16, 16, 16);
      this.a(var1, var2, var3, this.dNH);
      if (this.dOi.dPu) {
         this.dOl.a(this, this.dOd, var1, var2, var3);
      }

      if (this.dOi.dPC) {
         this.dOq.a(this, this.dOd, var1, var2, var3);
      }

      if (this.dOi.dPz && this.dOe) {
         this.dOo.a(this, this.dOd, var1, var2, var3);
      }

      if (this.dOi.dPy && this.dOe) {
         this.dOn.a(this, this.dOd, var1, var2, var3);
      }

      if (this.dOi.dPx && this.dOe) {
         this.dOm.a(this, this.dOd, var1, var2, var3);
      }

      if (this.dOi.dPA && this.dOe) {
         this.dOp.a(this, this.dOd, var1, var2, var3);
      }

      if (this.dOi.dPB && this.dOe) {
         this.dOr.a(this, this.dOd, var1, var2, var3);
      }

      net.minecraft.world.chunk.a var4 = new net.minecraft.world.chunk.a(this.dOd, var3, var1, var2);
      byte[] var5 = var4.ayp();

      for (int var6 = 0; var6 < var5.length; var6++) {
         var5[var6] = (byte)this.dNH[var6].dKE;
      }

      var4.ayk();
      return var4;
   }

   private void ac(int var1, int var2, int var3) {
      this.dOv = this.dOb.a(this.dOv, var1, var3, 5, 5, (double)this.dOi.dPh, (double)this.dOi.dPi, (double)this.dOi.dPj);
      float var4 = this.dOi.dPd;
      float var5 = this.dOi.dPe;
      this.dOs = this.dNZ.a(this.dOs, var1, var2, var3, 5, 33, 5, (double)(var4 / this.dOi.dPk), (double)(var5 / this.dOi.dPl), (double)(var4 / this.dOi.dPm));
      this.dOt = this.dNX.a(this.dOt, var1, var2, var3, 5, 33, 5, (double)var4, (double)var5, (double)var4);
      this.dOu = this.dNY.a(this.dOu, var1, var2, var3, 5, 33, 5, (double)var4, (double)var5, (double)var4);
      boolean var37 = false;
      boolean var36 = false;
      int var6 = 0;
      int var7 = 0;

      for (int var8 = 0; var8 < 5; var8++) {
         for (int var9 = 0; var9 < 5; var9++) {
            float var10 = 0.0F;
            float var11 = 0.0F;
            float var12 = 0.0F;
            byte var13 = 2;
            net.minecraft.world.biome.j var14 = this.dNH[var8 + 2 + (var9 + 2) * 10];

            for (int var15 = -2; var15 <= 2; var15++) {
               for (int var16 = -2; var16 <= 2; var16++) {
                  net.minecraft.world.biome.j var17 = this.dNH[var8 + var15 + 2 + (var9 + var16 + 2) * 10];
                  float var18 = this.dOi.dPq + var17.dKs * this.dOi.dPp;
                  float var19 = this.dOi.dPs + var17.dKt * this.dOi.dPr;
                  if (this.dOf == ap.dHW && var18 > 0.0F) {
                     var18 = 1.0F + var18 * 2.0F;
                     var19 = 1.0F + var19 * 4.0F;
                  }

                  float var20 = this.dOh[var15 + 2 + (var16 + 2) * 5] / (var18 + 2.0F);
                  if (var17.dKs > var14.dKs) {
                     var20 /= 2.0F;
                  }

                  var10 += var19 * var20;
                  var11 += var18 * var20;
                  var12 += var20;
               }
            }

            var10 /= var12;
            var11 /= var12;
            var10 = var10 * 0.9F + 0.1F;
            var11 = (var11 * 4.0F - 1.0F) / 8.0F;
            double var42 = this.dOv[var7] / 8000.0;
            if (var42 < 0.0) {
               var42 = -var42 * 0.3;
            }

            var42 = var42 * 3.0 - 2.0;
            if (var42 < 0.0) {
               var42 /= 2.0;
               if (var42 < -1.0) {
                  var42 = -1.0;
               }

               var42 /= 1.4;
               var42 /= 2.0;
            } else {
               if (var42 > 1.0) {
                  var42 = 1.0;
               }

               var42 /= 8.0;
            }

            var7++;
            double var47 = (double)var11;
            double var50 = (double)var10;
            var47 += var42 * 0.2;
            var47 = var47 * (double)this.dOi.dPn / 8.0;
            double var21 = (double)this.dOi.dPn + var47 * 4.0;

            for (int var23 = 0; var23 < 33; var23++) {
               double var24 = ((double)var23 - var21) * (double)this.dOi.dPo * 128.0 / 256.0 / var50;
               if (var24 < 0.0) {
                  var24 *= 4.0;
               }

               double var26 = this.dOt[var6] / (double)this.dOi.dPg;
               double var28 = this.dOu[var6] / (double)this.dOi.dPf;
               double var30 = (this.dOs[var6] / 10.0 + 1.0) / 2.0;
               double var32 = bt.ak(var26, var28, var30) - var24;
               if (var23 > 29) {
                  double var34 = (double)((float)(var23 - 29) / 3.0F);
                  var32 = var32 * (1.0 - var34) + -10.0 * var34;
               }

               this.dOg[var6] = var32;
               var6++;
            }
         }
      }
   }

   @Override
   public boolean G(int var1, int var2) {
      return true;
   }

   @Override
   public void a(net.minecraft.world.chunk.h var1, int var2, int var3) {
      BlockFalling.aXZ = true;
      int var4 = var2 * 16;
      int var5 = var3 * 16;
      net.minecraft.util.b var6 = new net.minecraft.util.b(var4, 0, var5);
      net.minecraft.world.biome.j var7 = this.dOd.aF(var6.C(16, 0, 16));
      this.dNW.setSeed(this.dOd.awp());
      long var8 = this.dNW.nextLong() / 2L * 2L + 1L;
      long var10 = this.dNW.nextLong() / 2L * 2L + 1L;
      this.dNW.setSeed((long)var2 * var8 + (long)var3 * var10 ^ this.dOd.awp());
      boolean var12 = false;
      net.minecraft.world.b var13 = new net.minecraft.world.b(var2, var3);
      if (this.dOi.dPz && this.dOe) {
         this.dOo.a(this.dOd, this.dNW, var13);
      }

      if (this.dOi.dPy && this.dOe) {
         var12 = this.dOn.a(this.dOd, this.dNW, var13);
      }

      if (this.dOi.dPx && this.dOe) {
         this.dOm.a(this.dOd, this.dNW, var13);
      }

      if (this.dOi.dPA && this.dOe) {
         this.dOp.a(this.dOd, this.dNW, var13);
      }

      if (this.dOi.dPB && this.dOe) {
         this.dOr.a(this.dOd, this.dNW, var13);
      }

      if (var7 != net.minecraft.world.biome.j.dJx && var7 != net.minecraft.world.biome.j.dJM && this.dOi.dPD && !var12 && this.dNW.nextInt(this.dOi.dPE) == 0) {
         int var14 = this.dNW.nextInt(16) + 8;
         int var15 = this.dNW.nextInt(256);
         int var16 = this.dNW.nextInt(16) + 8;
         new v(Blocks.cOB).b(this.dOd, this.dNW, var6.C(var14, var15, var16));
      }

      if (!var12 && this.dNW.nextInt(this.dOi.dPG / 10) == 0 && this.dOi.dPF) {
         int var19 = this.dNW.nextInt(16) + 8;
         int var22 = this.dNW.nextInt(this.dNW.nextInt(248) + 8);
         int var25 = this.dNW.nextInt(16) + 8;
         if (var22 < this.dOd.awn() || this.dNW.nextInt(this.dOi.dPG / 8) == 0) {
            new v(Blocks.cOD).b(this.dOd, this.dNW, var6.C(var19, var22, var25));
         }
      }

      if (this.dOi.dPv) {
         for (int var20 = 0; var20 < this.dOi.dPw; var20++) {
            int var23 = this.dNW.nextInt(16) + 8;
            int var26 = this.dNW.nextInt(256);
            int var17 = this.dNW.nextInt(16) + 8;
            new net.minecraft.world.gen.feature.l().b(this.dOd, this.dNW, var6.C(var23, var26, var17));
         }
      }

      var7.a(this.dOd, this.dNW, new net.minecraft.util.b(var4, 0, var5));
      net.minecraft.world.t.a(this.dOd, var7, var4 + 8, var5 + 8, 16, 16, this.dNW);
      var6 = var6.C(8, 0, 8);

      for (int var21 = 0; var21 < 16; var21++) {
         for (int var24 = 0; var24 < 16; var24++) {
            net.minecraft.util.b var27 = this.dOd.aS(var6.C(var21, 0, var24));
            net.minecraft.util.b var28 = var27.arK();
            if (this.dOd.aW(var28)) {
               this.dOd.a(var28, Blocks.cQa.yz(), 2);
            }

            if (this.dOd.g(var27, true)) {
               this.dOd.a(var27, Blocks.cPZ.yz(), 2);
            }
         }
      }

      BlockFalling.aXZ = false;
   }

   @Override
   public boolean a(net.minecraft.world.chunk.h var1, net.minecraft.world.chunk.a var2, int var3, int var4) {
      boolean var5 = false;
      if (this.dOi.dPB && this.dOe && var2.ayA() < 3600L) {
         var5 |= this.dOr.a(this.dOd, this.dNW, new net.minecraft.world.b(var3, var4));
      }

      return var5;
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
      net.minecraft.world.biome.j var3 = this.dOd.aF(var2);
      if (this.dOe) {
         if (var1 == aa.czq && this.dOp.bu(var2)) {
            return this.dOp.azs();
         }

         if (var1 == aa.czq && this.dOi.dPB && this.dOr.al(this.dOd, var2)) {
            return this.dOr.azJ();
         }
      }

      return var3.a(var1);
   }

   @Override
   public net.minecraft.util.b a(World var1, String var2, net.minecraft.util.b var3) {
      return "Stronghold".equals(var2) && this.dOm != null ? this.dOm.am(var1, var3) : null;
   }

   @Override
   public int HZ() {
      return 0;
   }

   @Override
   public void a(net.minecraft.world.chunk.a var1, int var2, int var3) {
      if (this.dOi.dPz && this.dOe) {
         this.dOo.a(this, this.dOd, var2, var3, null);
      }

      if (this.dOi.dPy && this.dOe) {
         this.dOn.a(this, this.dOd, var2, var3, null);
      }

      if (this.dOi.dPx && this.dOe) {
         this.dOm.a(this, this.dOd, var2, var3, null);
      }

      if (this.dOi.dPA && this.dOe) {
         this.dOp.a(this, this.dOd, var2, var3, null);
      }

      if (this.dOi.dPB && this.dOe) {
         this.dOr.a(this, this.dOd, var2, var3, null);
      }
   }

   @Override
   public net.minecraft.world.chunk.a H(net.minecraft.util.b var1) {
      return this.J(var1.xf() >> 4, var1.xj() >> 4);
   }
}
