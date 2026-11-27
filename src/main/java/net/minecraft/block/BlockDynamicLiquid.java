package net.minecraft.block;

import java.util.EnumSet;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.ao;
import net.minecraft.util.ar;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockDynamicLiquid extends BlockLiquid {
   int aXR;

   protected BlockDynamicLiquid(Material var1) {
      super(var1);
   }

   private void n(World var1, b var2, IBlockState var3) {
      var1.a(var2, b(this.aWb).yz().a(bat, var3.b(bat)), 2);
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      int var5 = var3.b(bat);
      byte var6 = 1;
      if (this.aWb == Material.bhU && !var1.dGB.awQ()) {
         var6 = 2;
      }

      int var7 = this.c(var1);
      if (var5 > 0) {
         int var8 = -100;
         this.aXR = 0;

         for (ao var10 : ar.dAj) {
            var8 = this.c(var1, var2.x(var10), var8);
         }

         int var15 = var8 + var6;
         if (var15 >= 8 || var8 < 0) {
            var15 = -1;
         }

         if (this.k(var1, var2.arJ()) >= 0) {
            int var17 = this.k(var1, var2.arJ());
            if (var17 >= 8) {
               var15 = var17;
            } else {
               var15 = var17 + 8;
            }
         }

         if (this.aXR >= 2 && this.aWb == Material.bhT) {
            IBlockState var18 = var1.L(var2.arK());
            if (var18.dg().xO().Ai()) {
               var15 = 0;
            } else if (var18.dg().xO() == this.aWb && var18.b(bat) == 0) {
               var15 = 0;
            }
         }

         if (this.aWb == Material.bhU && var5 < 8 && var15 < 8 && var15 > var5 && var4.nextInt(4) != 0) {
            var7 *= 4;
         }

         if (var15 == var5) {
            this.n(var1, var2, var3);
         } else {
            var5 = var15;
            if (var15 < 0) {
               var1.aL(var2);
            } else {
               var3 = var3.a(bat, var15);
               var1.a(var2, var3, 2);
               var1.a(var2, this, var7);
               var1.c(var2, this);
            }
         }
      } else {
         this.n(var1, var2, var3);
      }

      IBlockState var14 = var1.L(var2.arK());
      if (this.p(var1, var2.arK(), var14)) {
         if (this.aWb == Material.bhU && var1.L(var2.arK()).dg().xO() == Material.bhT) {
            var1.d(var2.arK(), Blocks.cOt.yz());
            this.K(var1, var2.arK());
            return;
         }

         if (var5 >= 8) {
            this.d(var1, var2.arK(), var14, var5);
         } else {
            this.d(var1, var2.arK(), var14, var5 + 8);
         }
      } else if (var5 >= 0 && (var5 == 0 || this.o(var1, var2.arK(), var14))) {
         Set var16 = this.A(var1, var2);
         int var19 = var5 + var6;
         if (var5 >= 8) {
            var19 = 1;
         }

         if (var19 >= 8) {
            return;
         }

         for (ao var12 : var16) {
            this.d(var1, var2.x(var12), var1.L(var2.x(var12)), var19);
         }
      }
   }

   private void d(World var1, b var2, IBlockState var3, int var4) {
      if (this.p(var1, var2, var3)) {
         if (var3.dg() != Blocks.cOs) {
            if (this.aWb == Material.bhU) {
               this.K(var1, var2);
            } else {
               var3.dg().a(var1, var2, var3, 0);
            }
         }

         var1.a(var2, this.yz().a(bat, var4), 3);
      }
   }

   private int a(World var1, b var2, int var3, ao var4) {
      int var5 = 1000;

      for (ao var7 : ar.dAj) {
         if (var7 != var4) {
            b var8 = var2.x(var7);
            IBlockState var9 = var1.L(var8);
            if (!this.o(var1, var8, var9) && (var9.dg().xO() != this.aWb || var9.b(bat) > 0)) {
               if (!this.o(var1, var8.arK(), var9)) {
                  return var3;
               }

               if (var3 < 4) {
                  int var10 = this.a(var1, var8, var3 + 1, var7.ato());
                  if (var10 < var5) {
                     var5 = var10;
                  }
               }
            }
         }
      }

      return var5;
   }

   private Set<ao> A(World var1, b var2) {
      int var3 = 1000;
      EnumSet var4 = EnumSet.noneOf(ao.class);

      for (ao var6 : ar.dAj) {
         b var7 = var2.x(var6);
         IBlockState var8 = var1.L(var7);
         if (!this.o(var1, var7, var8) && (var8.dg().xO() != this.aWb || var8.b(bat) > 0)) {
            int var9;
            if (this.o(var1, var7.arK(), var1.L(var7.arK()))) {
               var9 = this.a(var1, var7, 1, var6.ato());
            } else {
               var9 = 0;
            }

            if (var9 < var3) {
               var4.clear();
            }

            if (var9 <= var3) {
               var4.add(var6);
               var3 = var9;
            }
         }
      }

      return var4;
   }

   private boolean o(World var1, b var2, IBlockState var3) {
      Block var4 = var1.L(var2).dg();
      return var4 instanceof BlockDoor || var4 == Blocks.cPF || var4 == Blocks.cPM || var4 == Blocks.cQe || var4.aWb == Material.biq || var4.aWb.Ak();
   }

   protected int c(World var1, b var2, int var3) {
      int var4 = this.k(var1, var2);
      if (var4 < 0) {
         return var3;
      } else {
         if (var4 == 0) {
            this.aXR++;
         }

         if (var4 >= 8) {
            var4 = 0;
         }

         return var3 >= 0 && var4 >= var3 ? var3 : var4;
      }
   }

   private boolean p(World var1, b var2, IBlockState var3) {
      Material var4 = var3.dg().xO();
      return var4 != this.aWb && var4 != Material.bhU && !this.o(var1, var2, var3);
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      if (!this.u(var1, var2, var3)) {
         var1.a(var2, this, this.c(var1));
      }
   }
}
