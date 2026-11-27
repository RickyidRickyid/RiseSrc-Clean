package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.block.BlockStone;
import net.minecraft.block.BlockStone$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.an;
import net.minecraft.world.gen.feature.ao;

public class h {
   protected World dIr;
   protected Random dIs;
   protected net.minecraft.util.b dIt;
   protected net.minecraft.world.gen.g dIu;
   protected ao dIv = new net.minecraft.world.gen.feature.h(4);
   protected ao dIw = new net.minecraft.world.gen.feature.ad(Blocks.cOE, 7);
   protected ao dIx = new net.minecraft.world.gen.feature.ad(Blocks.cOF, 6);
   protected ao dIy;
   protected ao dIz;
   protected ao dIA;
   protected ao dIB;
   protected ao dIC;
   protected ao dID;
   protected ao dIE;
   protected ao dIF;
   protected ao dIG;
   protected ao dIH;
   protected ao dII;
   protected net.minecraft.world.gen.feature.n dIJ = new net.minecraft.world.gen.feature.n(Blocks.cPf, BlockFlower$EnumFlowerType.aYy);
   protected ao dIK = new net.minecraft.world.gen.l(Blocks.cPh);
   protected ao dIL = new net.minecraft.world.gen.l(Blocks.cPi);
   protected ao dIM = new net.minecraft.world.gen.feature.b();
   protected ao dIN = new net.minecraft.world.gen.feature.ac();
   protected ao dIO = new net.minecraft.world.gen.feature.f();
   protected ao dIP = new an();
   protected int dIQ;
   protected int dIR;
   protected int dIS = 2;
   protected int dIT = 1;
   protected int dIU;
   protected int dIV;
   protected int dIW;
   protected int dIX;
   protected int dIY = 1;
   protected int dIZ = 3;
   protected int dJa = 1;
   protected int dJb;
   public boolean dJc = true;

   public void a(World var1, Random var2, j var3, net.minecraft.util.b var4) {
      if (this.dIr != null) {
         throw new RuntimeException("Already decorating");
      } else {
         this.dIr = var1;
         String var5 = var1.awt().aAy();
         if (var5 != null) {
            this.dIu = net.minecraft.world.gen.h.gK(var5).ayU();
         } else {
            this.dIu = net.minecraft.world.gen.h.gK("").ayU();
         }

         this.dIs = var2;
         this.dIt = var4;
         this.dIy = new net.minecraft.world.gen.feature.aa(Blocks.cOv.yz(), this.dIu.dPL);
         this.dIz = new net.minecraft.world.gen.feature.aa(Blocks.cOF.yz(), this.dIu.dPP);
         this.dIA = new net.minecraft.world.gen.feature.aa(Blocks.cOt.yz().a(BlockStone.beU, BlockStone$EnumType.beW), this.dIu.dPT);
         this.dIB = new net.minecraft.world.gen.feature.aa(Blocks.cOt.yz().a(BlockStone.beU, BlockStone$EnumType.beY), this.dIu.dPX);
         this.dIC = new net.minecraft.world.gen.feature.aa(Blocks.cOt.yz().a(BlockStone.beU, BlockStone$EnumType.bfa), this.dIu.dQb);
         this.dID = new net.minecraft.world.gen.feature.aa(Blocks.cOI.yz(), this.dIu.dQf);
         this.dIE = new net.minecraft.world.gen.feature.aa(Blocks.cOH.yz(), this.dIu.dQj);
         this.dIF = new net.minecraft.world.gen.feature.aa(Blocks.cOG.yz(), this.dIu.dQn);
         this.dIG = new net.minecraft.world.gen.feature.aa(Blocks.cPU.yz(), this.dIu.dQr);
         this.dIH = new net.minecraft.world.gen.feature.aa(Blocks.cPy.yz(), this.dIu.dQv);
         this.dII = new net.minecraft.world.gen.feature.aa(Blocks.cOP.yz(), this.dIu.dQz);
         this.a(var3);
         this.dIr = null;
         this.dIs = null;
      }
   }

   protected void a(j var1) {
      this.axE();

      for (int var2 = 0; var2 < this.dIZ; var2++) {
         int var3 = this.dIs.nextInt(16) + 8;
         int var4 = this.dIs.nextInt(16) + 8;
         this.dIw.b(this.dIr, this.dIs, this.dIr.aT(this.dIt.C(var3, 0, var4)));
      }

      for (int var11 = 0; var11 < this.dJa; var11++) {
         int var14 = this.dIs.nextInt(16) + 8;
         int var31 = this.dIs.nextInt(16) + 8;
         this.dIv.b(this.dIr, this.dIs, this.dIr.aT(this.dIt.C(var14, 0, var31)));
      }

      for (int var12 = 0; var12 < this.dIY; var12++) {
         int var15 = this.dIs.nextInt(16) + 8;
         int var32 = this.dIs.nextInt(16) + 8;
         this.dIx.b(this.dIr, this.dIs, this.dIr.aT(this.dIt.C(var15, 0, var32)));
      }

      int var13 = this.dIR;
      if (this.dIs.nextInt(10) == 0) {
         var13++;
      }

      for (int var16 = 0; var16 < var13; var16++) {
         int var33 = this.dIs.nextInt(16) + 8;
         int var5 = this.dIs.nextInt(16) + 8;
         net.minecraft.world.gen.feature.a var6 = var1.j(this.dIs);
         var6.azj();
         net.minecraft.util.b var7 = this.dIr.aQ(this.dIt.C(var33, 0, var5));
         if (var6.b(this.dIr, this.dIs, var7)) {
            var6.c(this.dIr, this.dIs, var7);
         }
      }

      for (int var17 = 0; var17 < this.dJb; var17++) {
         int var34 = this.dIs.nextInt(16) + 8;
         int var49 = this.dIs.nextInt(16) + 8;
         this.dIM.b(this.dIr, this.dIs, this.dIr.aQ(this.dIt.C(var34, 0, var49)));
      }

      for (int var18 = 0; var18 < this.dIS; var18++) {
         int var35 = this.dIs.nextInt(16) + 8;
         int var50 = this.dIs.nextInt(16) + 8;
         int var64 = this.dIr.aQ(this.dIt.C(var35, 0, var50)).xg() + 32;
         if (var64 > 0) {
            int var78 = this.dIs.nextInt(var64);
            net.minecraft.util.b var8 = this.dIt.C(var35, var78, var50);
            BlockFlower$EnumFlowerType var9 = var1.a(this.dIs, var8);
            BlockFlower var10 = var9.zb().zd();
            if (var10.xO() != Material.bhM) {
               this.dIJ.a(var10, var9);
               this.dIJ.b(this.dIr, this.dIs, var8);
            }
         }
      }

      for (int var19 = 0; var19 < this.dIT; var19++) {
         int var36 = this.dIs.nextInt(16) + 8;
         int var51 = this.dIs.nextInt(16) + 8;
         int var65 = this.dIr.aQ(this.dIt.C(var36, 0, var51)).xg() * 2;
         if (var65 > 0) {
            int var79 = this.dIs.nextInt(var65);
            var1.k(this.dIs).b(this.dIr, this.dIs, this.dIt.C(var36, var79, var51));
         }
      }

      for (int var20 = 0; var20 < this.dIU; var20++) {
         int var37 = this.dIs.nextInt(16) + 8;
         int var52 = this.dIs.nextInt(16) + 8;
         int var66 = this.dIr.aQ(this.dIt.C(var37, 0, var52)).xg() * 2;
         if (var66 > 0) {
            int var80 = this.dIs.nextInt(var66);
            new net.minecraft.world.gen.feature.i().b(this.dIr, this.dIs, this.dIt.C(var37, var80, var52));
         }
      }

      for (int var21 = 0; var21 < this.dIQ; var21++) {
         int var38 = this.dIs.nextInt(16) + 8;
         int var53 = this.dIs.nextInt(16) + 8;
         int var67 = this.dIr.aQ(this.dIt.C(var38, 0, var53)).xg() * 2;
         if (var67 > 0) {
            int var81 = this.dIs.nextInt(var67);
            net.minecraft.util.b var88 = this.dIt.C(var38, var81, var53);

            while (var88.xg() > 0) {
               net.minecraft.util.b var91 = var88.arK();
               if (!this.dIr.aG(var91)) {
                  break;
               }

               var88 = var91;
            }

            this.dIP.b(this.dIr, this.dIs, var88);
         }
      }

      for (int var22 = 0; var22 < this.dIV; var22++) {
         if (this.dIs.nextInt(4) == 0) {
            int var39 = this.dIs.nextInt(16) + 8;
            int var54 = this.dIs.nextInt(16) + 8;
            net.minecraft.util.b var68 = this.dIr.aQ(this.dIt.C(var39, 0, var54));
            this.dIK.b(this.dIr, this.dIs, var68);
         }

         if (this.dIs.nextInt(8) == 0) {
            int var40 = this.dIs.nextInt(16) + 8;
            int var55 = this.dIs.nextInt(16) + 8;
            int var69 = this.dIr.aQ(this.dIt.C(var40, 0, var55)).xg() * 2;
            if (var69 > 0) {
               int var82 = this.dIs.nextInt(var69);
               net.minecraft.util.b var89 = this.dIt.C(var40, var82, var55);
               this.dIL.b(this.dIr, this.dIs, var89);
            }
         }
      }

      if (this.dIs.nextInt(4) == 0) {
         int var23 = this.dIs.nextInt(16) + 8;
         int var41 = this.dIs.nextInt(16) + 8;
         int var56 = this.dIr.aQ(this.dIt.C(var23, 0, var41)).xg() * 2;
         if (var56 > 0) {
            int var70 = this.dIs.nextInt(var56);
            this.dIK.b(this.dIr, this.dIs, this.dIt.C(var23, var70, var41));
         }
      }

      if (this.dIs.nextInt(8) == 0) {
         int var24 = this.dIs.nextInt(16) + 8;
         int var42 = this.dIs.nextInt(16) + 8;
         int var57 = this.dIr.aQ(this.dIt.C(var24, 0, var42)).xg() * 2;
         if (var57 > 0) {
            int var71 = this.dIs.nextInt(var57);
            this.dIL.b(this.dIr, this.dIs, this.dIt.C(var24, var71, var42));
         }
      }

      for (int var25 = 0; var25 < this.dIW; var25++) {
         int var43 = this.dIs.nextInt(16) + 8;
         int var58 = this.dIs.nextInt(16) + 8;
         int var72 = this.dIr.aQ(this.dIt.C(var43, 0, var58)).xg() * 2;
         if (var72 > 0) {
            int var83 = this.dIs.nextInt(var72);
            this.dIN.b(this.dIr, this.dIs, this.dIt.C(var43, var83, var58));
         }
      }

      for (int var26 = 0; var26 < 10; var26++) {
         int var44 = this.dIs.nextInt(16) + 8;
         int var59 = this.dIs.nextInt(16) + 8;
         int var73 = this.dIr.aQ(this.dIt.C(var44, 0, var59)).xg() * 2;
         if (var73 > 0) {
            int var84 = this.dIs.nextInt(var73);
            this.dIN.b(this.dIr, this.dIs, this.dIt.C(var44, var84, var59));
         }
      }

      if (this.dIs.nextInt(32) == 0) {
         int var27 = this.dIs.nextInt(16) + 8;
         int var45 = this.dIs.nextInt(16) + 8;
         int var60 = this.dIr.aQ(this.dIt.C(var27, 0, var45)).xg() * 2;
         if (var60 > 0) {
            int var74 = this.dIs.nextInt(var60);
            new net.minecraft.world.gen.feature.ab().b(this.dIr, this.dIs, this.dIt.C(var27, var74, var45));
         }
      }

      for (int var28 = 0; var28 < this.dIX; var28++) {
         int var46 = this.dIs.nextInt(16) + 8;
         int var61 = this.dIs.nextInt(16) + 8;
         int var75 = this.dIr.aQ(this.dIt.C(var46, 0, var61)).xg() * 2;
         if (var75 > 0) {
            int var85 = this.dIs.nextInt(var75);
            this.dIO.b(this.dIr, this.dIs, this.dIt.C(var46, var85, var61));
         }
      }

      if (this.dJc) {
         for (int var29 = 0; var29 < 50; var29++) {
            int var47 = this.dIs.nextInt(16) + 8;
            int var62 = this.dIs.nextInt(16) + 8;
            int var76 = this.dIs.nextInt(248) + 8;
            if (var76 > 0) {
               int var86 = this.dIs.nextInt(var76);
               net.minecraft.util.b var90 = this.dIt.C(var47, var86, var62);
               new net.minecraft.world.gen.feature.w(Blocks.cOA).b(this.dIr, this.dIs, var90);
            }
         }

         for (int var30 = 0; var30 < 20; var30++) {
            int var48 = this.dIs.nextInt(16) + 8;
            int var63 = this.dIs.nextInt(16) + 8;
            int var77 = this.dIs.nextInt(this.dIs.nextInt(this.dIs.nextInt(240) + 8) + 8);
            net.minecraft.util.b var87 = this.dIt.C(var48, var77, var63);
            new net.minecraft.world.gen.feature.w(Blocks.cOC).b(this.dIr, this.dIs, var87);
         }
      }
   }

   protected void a(int var1, ao var2, int var3, int var4) {
      if (var4 < var3) {
         int var5 = var3;
         var3 = var4;
         var4 = var5;
      } else if (var4 == var3) {
         if (var3 < 255) {
            var4++;
         } else {
            var3--;
         }
      }

      for (int var7 = 0; var7 < var1; var7++) {
         net.minecraft.util.b var6 = this.dIt.C(this.dIs.nextInt(16), this.dIs.nextInt(var4 - var3) + var3, this.dIs.nextInt(16));
         var2.b(this.dIr, this.dIs, var6);
      }
   }

   protected void b(int var1, ao var2, int var3, int var4) {
      for (int var5 = 0; var5 < var1; var5++) {
         net.minecraft.util.b var6 = this.dIt.C(this.dIs.nextInt(16), this.dIs.nextInt(var4) + this.dIs.nextInt(var4) + var3 - var4, this.dIs.nextInt(16));
         var2.b(this.dIr, this.dIs, var6);
      }
   }

   protected void axE() {
      this.a(this.dIu.dPM, this.dIy, this.dIu.dPN, this.dIu.dPO);
      this.a(this.dIu.dPQ, this.dIz, this.dIu.dPR, this.dIu.dPS);
      this.a(this.dIu.dPY, this.dIB, this.dIu.dPZ, this.dIu.dQa);
      this.a(this.dIu.dPU, this.dIA, this.dIu.dPV, this.dIu.dPW);
      this.a(this.dIu.dQc, this.dIC, this.dIu.dQd, this.dIu.dQe);
      this.a(this.dIu.dQg, this.dID, this.dIu.dQh, this.dIu.dQi);
      this.a(this.dIu.dQk, this.dIE, this.dIu.dQl, this.dIu.dQm);
      this.a(this.dIu.dQo, this.dIF, this.dIu.dQp, this.dIu.dQq);
      this.a(this.dIu.dQs, this.dIG, this.dIu.dQt, this.dIu.dQu);
      this.a(this.dIu.dQw, this.dIH, this.dIu.dQx, this.dIu.dQy);
      this.b(this.dIu.dQA, this.dII, this.dIu.dQB, this.dIu.dQC);
   }
}
