package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public abstract class y {
   protected w dTY;
   protected net.minecraft.util.ao dTZ;
   protected int dUa;

   public y() {
   }

   protected y(int var1) {
      this.dUa = var1;
   }

   public net.minecraft.nbt.n azC() {
      net.minecraft.nbt.n var1 = new net.minecraft.nbt.n();
      var1.R("id", t.a(this));
      var1.b("BB", this.dTY.azB());
      var1.B("O", this.dTZ == null ? -1 : this.dTZ.atm());
      var1.B("GD", this.dUa);
      this.N(var1);
      return var1;
   }

   protected abstract void N(net.minecraft.nbt.n var1);

   public void b(World var1, net.minecraft.nbt.n var2) {
      if (var2.eG("BB")) {
         this.dTY = new w(var2.eP("BB"));
      }

      int var3 = var2.eJ("O");
      this.dTZ = var3 == -1 ? null : net.minecraft.util.ao.hz(var3);
      this.dUa = var2.eJ("GD");
      this.O(var2);
   }

   protected abstract void O(net.minecraft.nbt.n var1);

   public void a(y var1, List<y> var2, Random var3) {
   }

   public abstract boolean a(World var1, Random var2, w var3);

   public w azD() {
      return this.dTY;
   }

   public int azE() {
      return this.dUa;
   }

   public static y a(List<y> var0, w var1) {
      for (y var3 : var0) {
         if (var3.azD() != null && var3.azD().b(var1)) {
            return var3;
         }
      }

      return null;
   }

   public net.minecraft.util.b azF() {
      return new net.minecraft.util.b(this.dTY.azA());
   }

   protected boolean a(World var1, w var2) {
      int var3 = Math.max(this.dTY.dTR - 1, var2.dTR);
      int var4 = Math.max(this.dTY.dTS - 1, var2.dTS);
      int var5 = Math.max(this.dTY.dTT - 1, var2.dTT);
      int var6 = Math.min(this.dTY.dTU + 1, var2.dTU);
      int var7 = Math.min(this.dTY.dTV + 1, var2.dTV);
      int var8 = Math.min(this.dTY.dTW + 1, var2.dTW);
      net.minecraft.util.g var9 = new net.minecraft.util.g();

      for (int var10 = var3; var10 <= var6; var10++) {
         for (int var11 = var5; var11 <= var8; var11++) {
            if (var1.L(var9.E(var10, var4, var11)).dg().xO().Ah()) {
               return true;
            }

            if (var1.L(var9.E(var10, var7, var11)).dg().xO().Ah()) {
               return true;
            }
         }
      }

      for (int var12 = var3; var12 <= var6; var12++) {
         for (int var14 = var4; var14 <= var7; var14++) {
            if (var1.L(var9.E(var12, var14, var5)).dg().xO().Ah()) {
               return true;
            }

            if (var1.L(var9.E(var12, var14, var8)).dg().xO().Ah()) {
               return true;
            }
         }
      }

      for (int var13 = var5; var13 <= var8; var13++) {
         for (int var15 = var4; var15 <= var7; var15++) {
            if (var1.L(var9.E(var3, var15, var13)).dg().xO().Ah()) {
               return true;
            }

            if (var1.L(var9.E(var6, var15, var13)).dg().xO().Ah()) {
               return true;
            }
         }
      }

      return false;
   }

   protected int bp(int var1, int var2) {
      if (this.dTZ == null) {
         return var1;
      } else {
         switch (this.dTZ) {
            case dzI:
            case dzJ:
               return this.dTY.dTR + var1;
            case dzK:
               return this.dTY.dTU - var2;
            case dzL:
               return this.dTY.dTR + var2;
            default:
               return var1;
         }
      }
   }

   protected int iH(int var1) {
      return this.dTZ == null ? var1 : var1 + this.dTY.dTS;
   }

   protected int bq(int var1, int var2) {
      if (this.dTZ == null) {
         return var2;
      } else {
         switch (this.dTZ) {
            case dzI:
               return this.dTY.dTW - var2;
            case dzJ:
               return this.dTY.dTT + var2;
            case dzK:
            case dzL:
               return this.dTY.dTT + var1;
            default:
               return var2;
         }
      }
   }

   protected int g(Block var1, int var2) {
      if (var1 == Blocks.cPN) {
         if (this.dTZ == net.minecraft.util.ao.dzK || this.dTZ == net.minecraft.util.ao.dzL) {
            if (var2 == 1) {
               return 0;
            }

            return 1;
         }
      } else if (var1 instanceof BlockDoor) {
         if (this.dTZ == net.minecraft.util.ao.dzJ) {
            if (var2 == 0) {
               return 2;
            }

            if (var2 == 2) {
               return 0;
            }
         } else {
            if (this.dTZ == net.minecraft.util.ao.dzK) {
               return var2 + 1 & 3;
            }

            if (this.dTZ == net.minecraft.util.ao.dzL) {
               return var2 + 3 & 3;
            }
         }
      } else if (var1 != Blocks.cPO && var1 != Blocks.cPv && var1 != Blocks.cQS && var1 != Blocks.cQN && var1 != Blocks.cRg) {
         if (var1 == Blocks.cPM) {
            if (this.dTZ == net.minecraft.util.ao.dzJ) {
               if (var2 == net.minecraft.util.ao.dzI.PK()) {
                  return net.minecraft.util.ao.dzJ.PK();
               }

               if (var2 == net.minecraft.util.ao.dzJ.PK()) {
                  return net.minecraft.util.ao.dzI.PK();
               }
            } else if (this.dTZ == net.minecraft.util.ao.dzK) {
               if (var2 == net.minecraft.util.ao.dzI.PK()) {
                  return net.minecraft.util.ao.dzK.PK();
               }

               if (var2 == net.minecraft.util.ao.dzJ.PK()) {
                  return net.minecraft.util.ao.dzL.PK();
               }

               if (var2 == net.minecraft.util.ao.dzK.PK()) {
                  return net.minecraft.util.ao.dzI.PK();
               }

               if (var2 == net.minecraft.util.ao.dzL.PK()) {
                  return net.minecraft.util.ao.dzJ.PK();
               }
            } else if (this.dTZ == net.minecraft.util.ao.dzL) {
               if (var2 == net.minecraft.util.ao.dzI.PK()) {
                  return net.minecraft.util.ao.dzL.PK();
               }

               if (var2 == net.minecraft.util.ao.dzJ.PK()) {
                  return net.minecraft.util.ao.dzK.PK();
               }

               if (var2 == net.minecraft.util.ao.dzK.PK()) {
                  return net.minecraft.util.ao.dzI.PK();
               }

               if (var2 == net.minecraft.util.ao.dzL.PK()) {
                  return net.minecraft.util.ao.dzJ.PK();
               }
            }
         } else if (var1 == Blocks.cPY) {
            if (this.dTZ == net.minecraft.util.ao.dzJ) {
               if (var2 == 3) {
                  return 4;
               }

               if (var2 == 4) {
                  return 3;
               }
            } else if (this.dTZ == net.minecraft.util.ao.dzK) {
               if (var2 == 3) {
                  return 1;
               }

               if (var2 == 4) {
                  return 2;
               }

               if (var2 == 2) {
                  return 3;
               }

               if (var2 == 1) {
                  return 4;
               }
            } else if (this.dTZ == net.minecraft.util.ao.dzL) {
               if (var2 == 3) {
                  return 2;
               }

               if (var2 == 4) {
                  return 1;
               }

               if (var2 == 2) {
                  return 3;
               }

               if (var2 == 1) {
                  return 4;
               }
            }
         } else if (var1 == Blocks.cRj || var1 instanceof BlockDirectional) {
            net.minecraft.util.ao var3 = net.minecraft.util.ao.hz(var2);
            if (this.dTZ == net.minecraft.util.ao.dzJ) {
               if (var3 == net.minecraft.util.ao.dzJ || var3 == net.minecraft.util.ao.dzI) {
                  return var3.ato().atm();
               }
            } else if (this.dTZ == net.minecraft.util.ao.dzK) {
               if (var3 == net.minecraft.util.ao.dzI) {
                  return net.minecraft.util.ao.dzK.atm();
               }

               if (var3 == net.minecraft.util.ao.dzJ) {
                  return net.minecraft.util.ao.dzL.atm();
               }

               if (var3 == net.minecraft.util.ao.dzK) {
                  return net.minecraft.util.ao.dzI.atm();
               }

               if (var3 == net.minecraft.util.ao.dzL) {
                  return net.minecraft.util.ao.dzJ.atm();
               }
            } else if (this.dTZ == net.minecraft.util.ao.dzL) {
               if (var3 == net.minecraft.util.ao.dzI) {
                  return net.minecraft.util.ao.dzL.atm();
               }

               if (var3 == net.minecraft.util.ao.dzJ) {
                  return net.minecraft.util.ao.dzK.atm();
               }

               if (var3 == net.minecraft.util.ao.dzK) {
                  return net.minecraft.util.ao.dzI.atm();
               }

               if (var3 == net.minecraft.util.ao.dzL) {
                  return net.minecraft.util.ao.dzJ.atm();
               }
            }
         } else if (var1 == Blocks.cPb || var1 == Blocks.cOX || var1 == Blocks.cPQ || var1 == Blocks.cOR) {
            if (this.dTZ == net.minecraft.util.ao.dzJ) {
               if (var2 == net.minecraft.util.ao.dzI.PK() || var2 == net.minecraft.util.ao.dzJ.PK()) {
                  return net.minecraft.util.ao.hy(var2).ato().PK();
               }
            } else if (this.dTZ == net.minecraft.util.ao.dzK) {
               if (var2 == net.minecraft.util.ao.dzI.PK()) {
                  return net.minecraft.util.ao.dzK.PK();
               }

               if (var2 == net.minecraft.util.ao.dzJ.PK()) {
                  return net.minecraft.util.ao.dzL.PK();
               }

               if (var2 == net.minecraft.util.ao.dzK.PK()) {
                  return net.minecraft.util.ao.dzI.PK();
               }

               if (var2 == net.minecraft.util.ao.dzL.PK()) {
                  return net.minecraft.util.ao.dzJ.PK();
               }
            } else if (this.dTZ == net.minecraft.util.ao.dzL) {
               if (var2 == net.minecraft.util.ao.dzI.PK()) {
                  return net.minecraft.util.ao.dzL.PK();
               }

               if (var2 == net.minecraft.util.ao.dzJ.PK()) {
                  return net.minecraft.util.ao.dzK.PK();
               }

               if (var2 == net.minecraft.util.ao.dzK.PK()) {
                  return net.minecraft.util.ao.dzI.PK();
               }

               if (var2 == net.minecraft.util.ao.dzL.PK()) {
                  return net.minecraft.util.ao.dzJ.PK();
               }
            }
         }
      } else if (this.dTZ == net.minecraft.util.ao.dzJ) {
         if (var2 == 2) {
            return 3;
         }

         if (var2 == 3) {
            return 2;
         }
      } else if (this.dTZ == net.minecraft.util.ao.dzK) {
         if (var2 == 0) {
            return 2;
         }

         if (var2 == 1) {
            return 3;
         }

         if (var2 == 2) {
            return 0;
         }

         if (var2 == 3) {
            return 1;
         }
      } else if (this.dTZ == net.minecraft.util.ao.dzL) {
         if (var2 == 0) {
            return 2;
         }

         if (var2 == 1) {
            return 3;
         }

         if (var2 == 2) {
            return 1;
         }

         if (var2 == 3) {
            return 0;
         }
      }

      return var2;
   }

   protected void a(World var1, IBlockState var2, int var3, int var4, int var5, w var6) {
      net.minecraft.util.b var7 = new net.minecraft.util.b(this.bp(var3, var5), this.iH(var4), this.bq(var3, var5));
      if (var6.k(var7)) {
         var1.a(var7, var2, 2);
      }
   }

   protected IBlockState a(World var1, int var2, int var3, int var4, w var5) {
      int var6 = this.bp(var2, var4);
      int var7 = this.iH(var3);
      int var8 = this.bq(var2, var4);
      net.minecraft.util.b var9 = new net.minecraft.util.b(var6, var7, var8);
      return !var5.k(var9) ? Blocks.cOs.yz() : var1.L(var9);
   }

   protected void a(World var1, w var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      for (int var9 = var4; var9 <= var7; var9++) {
         for (int var10 = var3; var10 <= var6; var10++) {
            for (int var11 = var5; var11 <= var8; var11++) {
               this.a(var1, Blocks.cOs.yz(), var10, var9, var11, var2);
            }
         }
      }
   }

   protected void a(World var1, w var2, int var3, int var4, int var5, int var6, int var7, int var8, IBlockState var9, IBlockState var10, boolean var11) {
      for (int var12 = var4; var12 <= var7; var12++) {
         for (int var13 = var3; var13 <= var6; var13++) {
            for (int var14 = var5; var14 <= var8; var14++) {
               if (!var11 || this.a(var1, var13, var12, var14, var2).dg().xO() != Material.bhM) {
                  if (var12 != var4 && var12 != var7 && var13 != var3 && var13 != var6 && var14 != var5 && var14 != var8) {
                     this.a(var1, var10, var13, var12, var14, var2);
                  } else {
                     this.a(var1, var9, var13, var12, var14, var2);
                  }
               }
            }
         }
      }
   }

   protected void a(World var1, w var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, Random var10, aa var11) {
      for (int var12 = var4; var12 <= var7; var12++) {
         for (int var13 = var3; var13 <= var6; var13++) {
            for (int var14 = var5; var14 <= var8; var14++) {
               if (!var9 || this.a(var1, var13, var12, var14, var2).dg().xO() != Material.bhM) {
                  var11.a(var10, var13, var12, var14, var12 == var4 || var12 == var7 || var13 == var3 || var13 == var6 || var14 == var5 || var14 == var8);
                  this.a(var1, var11.zG(), var13, var12, var14, var2);
               }
            }
         }
      }
   }

   protected void a(
      World var1,
      w var2,
      Random var3,
      float var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      IBlockState var11,
      IBlockState var12,
      boolean var13
   ) {
      for (int var14 = var6; var14 <= var9; var14++) {
         for (int var15 = var5; var15 <= var8; var15++) {
            for (int var16 = var7; var16 <= var10; var16++) {
               if (var3.nextFloat() <= var4 && (!var13 || this.a(var1, var15, var14, var16, var2).dg().xO() != Material.bhM)) {
                  if (var14 != var6 && var14 != var9 && var15 != var5 && var15 != var8 && var16 != var7 && var16 != var10) {
                     this.a(var1, var12, var15, var14, var16, var2);
                  } else {
                     this.a(var1, var11, var15, var14, var16, var2);
                  }
               }
            }
         }
      }
   }

   protected void a(World var1, w var2, Random var3, float var4, int var5, int var6, int var7, IBlockState var8) {
      if (var3.nextFloat() < var4) {
         this.a(var1, var8, var5, var6, var7, var2);
      }
   }

   protected void a(World var1, w var2, int var3, int var4, int var5, int var6, int var7, int var8, IBlockState var9, boolean var10) {
      float var11 = (float)(var6 - var3 + 1);
      float var12 = (float)(var7 - var4 + 1);
      float var13 = (float)(var8 - var5 + 1);
      float var14 = (float)var3 + var11 / 2.0F;
      float var15 = (float)var5 + var13 / 2.0F;

      for (int var16 = var4; var16 <= var7; var16++) {
         float var17 = (float)(var16 - var4) / var12;

         for (int var18 = var3; var18 <= var6; var18++) {
            float var19 = ((float)var18 - var14) / (var11 * 0.5F);

            for (int var20 = var5; var20 <= var8; var20++) {
               float var21 = ((float)var20 - var15) / (var13 * 0.5F);
               if (!var10 || this.a(var1, var18, var16, var20, var2).dg().xO() != Material.bhM) {
                  float var22 = var19 * var19 + var17 * var17 + var21 * var21;
                  if (var22 <= 1.05F) {
                     this.a(var1, var9, var18, var16, var20, var2);
                  }
               }
            }
         }
      }
   }

   protected void b(World var1, int var2, int var3, int var4, w var5) {
      net.minecraft.util.b var6 = new net.minecraft.util.b(this.bp(var2, var4), this.iH(var3), this.bq(var2, var4));
      if (var5.k(var6)) {
         while (!var1.aG(var6) && var6.xg() < 255) {
            var1.a(var6, Blocks.cOs.yz(), 2);
            var6 = var6.arJ();
         }
      }
   }

   protected void b(World var1, IBlockState var2, int var3, int var4, int var5, w var6) {
      int var7 = this.bp(var3, var5);
      int var8 = this.iH(var4);
      int var9 = this.bq(var3, var5);
      if (var6.k(new net.minecraft.util.b(var7, var8, var9))) {
         while ((var1.aG(new net.minecraft.util.b(var7, var8, var9)) || var1.L(new net.minecraft.util.b(var7, var8, var9)).dg().xO().Ah()) && var8 > 1) {
            var1.a(new net.minecraft.util.b(var7, var8, var9), var2, 2);
            var8--;
         }
      }
   }

   protected boolean a(World var1, w var2, Random var3, int var4, int var5, int var6, List<net.minecraft.util.dg> var7, int var8) {
      net.minecraft.util.b var9 = new net.minecraft.util.b(this.bp(var4, var6), this.iH(var5), this.bq(var4, var6));
      if (var2.k(var9) && var1.L(var9).dg() != Blocks.cPw) {
         IBlockState var10 = Blocks.cPw.yz();
         var1.a(var9, Blocks.cPw.j(var1, var9, var10), 2);
         net.minecraft.tileentity.d var11 = var1.K(var9);
         if (var11 instanceof net.minecraft.tileentity.m) {
            net.minecraft.util.dg.a(var3, var7, (net.minecraft.tileentity.m)var11, var8);
         }

         return true;
      } else {
         return false;
      }
   }

   protected boolean a(World var1, w var2, Random var3, int var4, int var5, int var6, int var7, List<net.minecraft.util.dg> var8, int var9) {
      net.minecraft.util.b var10 = new net.minecraft.util.b(this.bp(var4, var6), this.iH(var5), this.bq(var4, var6));
      if (var2.k(var10) && var1.L(var10).dg() != Blocks.cOR) {
         var1.a(var10, Blocks.cOR.aM(this.g(Blocks.cOR, var7)), 2);
         net.minecraft.tileentity.d var11 = var1.K(var10);
         if (var11 instanceof net.minecraft.tileentity.s) {
            net.minecraft.util.dg.a(var3, var8, (net.minecraft.tileentity.s)var11, var9);
         }

         return true;
      } else {
         return false;
      }
   }

   protected void a(World var1, w var2, Random var3, int var4, int var5, int var6, net.minecraft.util.ao var7) {
      net.minecraft.util.b var8 = new net.minecraft.util.b(this.bp(var4, var6), this.iH(var5), this.bq(var4, var6));
      if (var2.k(var8)) {
         net.minecraft.item.ap.a(var1, var8, var7.ats(), Blocks.cPG);
      }
   }

   public void ae(int var1, int var2, int var3) {
      this.dTY.ad(var1, var2, var3);
   }
}
