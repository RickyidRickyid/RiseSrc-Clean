package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class ad extends y {
   private boolean dUf;
   private boolean dUg;
   private boolean dUh;
   private int dUi;

   public ad() {
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      var1.o("hr", this.dUf);
      var1.o("sc", this.dUg);
      var1.o("hps", this.dUh);
      var1.B("Num", this.dUi);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      this.dUf = var1.eR("hr");
      this.dUg = var1.eR("sc");
      this.dUh = var1.eR("hps");
      this.dUi = var1.eJ("Num");
   }

   public ad(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dTY = var3;
      this.dUf = var2.nextInt(3) == 0;
      this.dUg = !this.dUf && var2.nextInt(23) == 0;
      if (this.dTZ != net.minecraft.util.ao.dzI && this.dTZ != net.minecraft.util.ao.dzJ) {
         this.dUi = var3.azx() / 5;
      } else {
         this.dUi = var3.azz() / 5;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static w a(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5) {
      w var6 = new w(var2, var3, var4, var2, var3 + 2, var4);

      int var7;
      for (var7 = var1.nextInt(3) + 2; var7 > 0; var7--) {
         int var8 = var7 * 5;
         switch (ac.dUe[var5.ordinal()]) {
            case 1:
               var6.dTU = var2 + 2;
               var6.dTT = var4 - (var8 - 1);
               break;
            case 2:
               var6.dTU = var2 + 2;
               var6.dTW = var4 + (var8 - 1);
               break;
            case 3:
               var6.dTR = var2 - (var8 - 1);
               var6.dTW = var4 + 2;
               break;
            case 4:
               var6.dTU = var2 + (var8 - 1);
               var6.dTW = var4 + 2;
         }

         if (y.a(var0, var6) == null) {
            break;
         }
      }

      return var7 > 0 ? var6 : null;
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      int var4 = this.azE();
      int var5 = var3.nextInt(4);
      if (this.dTZ != null) {
         switch (this.dTZ) {
            case dzI:
               if (var5 <= 1) {
                  ab.a(var1, var2, var3, this.dTY.dTR, this.dTY.dTS - 1 + var3.nextInt(3), this.dTY.dTT - 1, this.dTZ, var4);
               } else if (var5 == 2) {
                  ab.a(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS - 1 + var3.nextInt(3), this.dTY.dTT, net.minecraft.util.ao.dzK, var4);
               } else {
                  ab.a(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS - 1 + var3.nextInt(3), this.dTY.dTT, net.minecraft.util.ao.dzL, var4);
               }
               break;
            case dzJ:
               if (var5 <= 1) {
                  ab.a(var1, var2, var3, this.dTY.dTR, this.dTY.dTS - 1 + var3.nextInt(3), this.dTY.dTW + 1, this.dTZ, var4);
               } else if (var5 == 2) {
                  ab.a(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS - 1 + var3.nextInt(3), this.dTY.dTW - 3, net.minecraft.util.ao.dzK, var4);
               } else {
                  ab.a(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS - 1 + var3.nextInt(3), this.dTY.dTW - 3, net.minecraft.util.ao.dzL, var4);
               }
               break;
            case dzK:
               if (var5 <= 1) {
                  ab.a(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS - 1 + var3.nextInt(3), this.dTY.dTT, this.dTZ, var4);
               } else if (var5 == 2) {
                  ab.a(var1, var2, var3, this.dTY.dTR, this.dTY.dTS - 1 + var3.nextInt(3), this.dTY.dTT - 1, net.minecraft.util.ao.dzI, var4);
               } else {
                  ab.a(var1, var2, var3, this.dTY.dTR, this.dTY.dTS - 1 + var3.nextInt(3), this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, var4);
               }
               break;
            case dzL:
               if (var5 <= 1) {
                  ab.a(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS - 1 + var3.nextInt(3), this.dTY.dTT, this.dTZ, var4);
               } else if (var5 == 2) {
                  ab.a(var1, var2, var3, this.dTY.dTU - 3, this.dTY.dTS - 1 + var3.nextInt(3), this.dTY.dTT - 1, net.minecraft.util.ao.dzI, var4);
               } else {
                  ab.a(var1, var2, var3, this.dTY.dTU - 3, this.dTY.dTS - 1 + var3.nextInt(3), this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, var4);
               }
         }
      }

      if (var4 < 8) {
         if (this.dTZ != net.minecraft.util.ao.dzI && this.dTZ != net.minecraft.util.ao.dzJ) {
            for (int var8 = this.dTY.dTR + 3; var8 + 3 <= this.dTY.dTU; var8 += 5) {
               int var9 = var3.nextInt(5);
               if (var9 == 0) {
                  ab.a(var1, var2, var3, var8, this.dTY.dTS, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, var4 + 1);
               } else if (var9 == 1) {
                  ab.a(var1, var2, var3, var8, this.dTY.dTS, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, var4 + 1);
               }
            }
         } else {
            for (int var6 = this.dTY.dTT + 3; var6 + 3 <= this.dTY.dTW; var6 += 5) {
               int var7 = var3.nextInt(5);
               if (var7 == 0) {
                  ab.a(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS, var6, net.minecraft.util.ao.dzK, var4 + 1);
               } else if (var7 == 1) {
                  ab.a(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS, var6, net.minecraft.util.ao.dzL, var4 + 1);
               }
            }
         }
      }
   }

   @Override
   protected boolean a(World var1, w var2, Random var3, int var4, int var5, int var6, List<net.minecraft.util.dg> var7, int var8) {
      net.minecraft.util.b var9 = new net.minecraft.util.b(this.bp(var4, var6), this.iH(var5), this.bq(var4, var6));
      if (var2.k(var9) && var1.L(var9).dg().xO() == Material.bhM) {
         int var10 = var3.nextBoolean() ? 1 : 0;
         var1.a(var9, Blocks.cPN.aM(this.g(Blocks.cPN, var10)), 2);
         net.minecraft.entity.item.n var11 = new net.minecraft.entity.item.n(
            var1, (double)((float)var9.xf() + 0.5F), (double)((float)var9.xg() + 0.5F), (double)((float)var9.xj() + 0.5F)
         );
         net.minecraft.util.dg.a(var3, var7, var11, var8);
         var1.H(var11);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.a(var1, var3)) {
         return false;
      } else {
         boolean var4 = false;
         byte var5 = 2;
         boolean var6 = false;
         byte var7 = 2;
         int var8 = this.dUi * 5 - 1;
         this.a(var1, var3, 0, 0, 0, 2, 1, var8, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         this.a(var1, var3, var2, 0.8F, 0, 2, 0, 2, 2, var8, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         if (this.dUg) {
            this.a(var1, var3, var2, 0.6F, 0, 0, 0, 2, 1, var8, Blocks.cOY.yz(), Blocks.cOs.yz(), false);
         }

         for (int var9 = 0; var9 < this.dUi; var9++) {
            int var10 = 2 + var9 * 5;
            this.a(var1, var3, 0, 0, var10, 0, 1, var10, Blocks.cQg.yz(), Blocks.cOs.yz(), false);
            this.a(var1, var3, 2, 0, var10, 2, 1, var10, Blocks.cQg.yz(), Blocks.cOs.yz(), false);
            if (var2.nextInt(4) == 0) {
               this.a(var1, var3, 0, 2, var10, 0, 2, var10, Blocks.cOx.yz(), Blocks.cOs.yz(), false);
               this.a(var1, var3, 2, 2, var10, 2, 2, var10, Blocks.cOx.yz(), Blocks.cOs.yz(), false);
            } else {
               this.a(var1, var3, 0, 2, var10, 2, 2, var10, Blocks.cOx.yz(), Blocks.cOs.yz(), false);
            }

            this.a(var1, var3, var2, 0.1F, 0, 2, var10 - 1, Blocks.cOY.yz());
            this.a(var1, var3, var2, 0.1F, 2, 2, var10 - 1, Blocks.cOY.yz());
            this.a(var1, var3, var2, 0.1F, 0, 2, var10 + 1, Blocks.cOY.yz());
            this.a(var1, var3, var2, 0.1F, 2, 2, var10 + 1, Blocks.cOY.yz());
            this.a(var1, var3, var2, 0.05F, 0, 2, var10 - 2, Blocks.cOY.yz());
            this.a(var1, var3, var2, 0.05F, 2, 2, var10 - 2, Blocks.cOY.yz());
            this.a(var1, var3, var2, 0.05F, 0, 2, var10 + 2, Blocks.cOY.yz());
            this.a(var1, var3, var2, 0.05F, 2, 2, var10 + 2, Blocks.cOY.yz());
            this.a(var1, var3, var2, 0.05F, 1, 2, var10 - 1, Blocks.cPs.aM(net.minecraft.util.ao.dzH.PK()));
            this.a(var1, var3, var2, 0.05F, 1, 2, var10 + 1, Blocks.cPs.aM(net.minecraft.util.ao.dzH.PK()));
            if (var2.nextInt(100) == 0) {
               this.a(var1, var3, var2, 2, 0, var10 - 1, net.minecraft.util.dg.a(ab.dUd, Items.cVx.f(var2)), 3 + var2.nextInt(4));
            }

            if (var2.nextInt(100) == 0) {
               this.a(var1, var3, var2, 0, 0, var10 + 1, net.minecraft.util.dg.a(ab.dUd, Items.cVx.f(var2)), 3 + var2.nextInt(4));
            }

            if (this.dUg && !this.dUh) {
               int var11 = this.iH(0);
               int var12 = var10 - 1 + var2.nextInt(3);
               int var13 = this.bp(1, var12);
               var12 = this.bq(1, var12);
               net.minecraft.util.b var14 = new net.minecraft.util.b(var13, var11, var12);
               if (var3.k(var14)) {
                  this.dUh = true;
                  var1.a(var14, Blocks.cPu.yz(), 2);
                  net.minecraft.tileentity.d var15 = var1.K(var14);
                  if (var15 instanceof net.minecraft.tileentity.ab) {
                     ((net.minecraft.tileentity.ab)var15).aru().fY("CaveSpider");
                  }
               }
            }
         }

         for (int var16 = 0; var16 <= 2; var16++) {
            for (int var18 = 0; var18 <= var8; var18++) {
               byte var20 = -1;
               IBlockState var22 = this.a(var1, var16, -1, var18, var3);
               if (var22.dg().xO() == Material.bhM) {
                  byte var23 = -1;
                  this.a(var1, Blocks.cOx.yz(), var16, -1, var18, var3);
               }
            }
         }

         if (this.dUf) {
            for (int var17 = 0; var17 <= var8; var17++) {
               IBlockState var19 = this.a(var1, 1, -1, var17, var3);
               if (var19.dg().xO() != Material.bhM && var19.dg().isFullBlock()) {
                  this.a(var1, var3, var2, 0.7F, 1, 0, var17, Blocks.cPN.aM(this.g(Blocks.cPN, 0)));
               }
            }
         }

         return true;
      }
   }
}
