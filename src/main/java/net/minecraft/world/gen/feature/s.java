package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public abstract class s extends a {
   protected final int dRO;
   protected final IBlockState dRP;
   protected final IBlockState dRQ;
   protected int dRR;

   public s(boolean var1, int var2, int var3, IBlockState var4, IBlockState var5) {
      super(var1);
      this.dRO = var2;
      this.dRR = var3;
      this.dRP = var4;
      this.dRQ = var5;
   }

   protected int m(Random var1) {
      int var2 = var1.nextInt(3) + this.dRO;
      if (this.dRR > 1) {
         var2 += var1.nextInt(this.dRR);
      }

      return var2;
   }

   private boolean g(World var1, net.minecraft.util.b var2, int var3) {
      boolean var4 = true;
      if (var2.xg() >= 1 && var2.xg() + var3 + 1 <= 256) {
         for (int var5 = 0; var5 <= 1 + var3; var5++) {
            byte var6 = 2;
            if (var5 == 0) {
               var6 = 1;
            } else if (var5 >= 1 + var3 - 2) {
               var6 = 2;
            }

            for (int var7 = -var6; var7 <= var6 && var4; var7++) {
               for (int var8 = -var6; var8 <= var6 && var4; var8++) {
                  if (var2.xg() + var5 < 0 || var2.xg() + var5 >= 256 || !this.L(var1.L(var2.C(var7, var5, var8)).dg())) {
                     var4 = false;
                  }
               }
            }
         }

         return var4;
      } else {
         return false;
      }
   }

   private boolean a(net.minecraft.util.b var1, World var2) {
      net.minecraft.util.b var3 = var1.arK();
      Block var4 = var2.L(var3).dg();
      if ((var4 == Blocks.cOu || var4 == Blocks.cOv) && var1.xg() >= 2) {
         this.af(var2, var3);
         this.af(var2, var3.arO());
         this.af(var2, var3.arM());
         this.af(var2, var3.arM().arO());
         return true;
      } else {
         return false;
      }
   }

   protected boolean a(World var1, Random var2, net.minecraft.util.b var3, int var4) {
      return this.g(var1, var3, var4) && this.a(var3, var1);
   }

   protected void h(World var1, net.minecraft.util.b var2, int var3) {
      int var4 = var3 * var3;

      for (int var5 = -var3; var5 <= var3 + 1; var5++) {
         for (int var6 = -var3; var6 <= var3 + 1; var6++) {
            int var7 = var5 - 1;
            int var8 = var6 - 1;
            if (var5 * var5 + var6 * var6 <= var4
               || var7 * var7 + var8 * var8 <= var4
               || var5 * var5 + var8 * var8 <= var4
               || var7 * var7 + var6 * var6 <= var4) {
               net.minecraft.util.b var9 = var2.C(var5, 0, var6);
               Material var10 = var1.L(var9).dg().xO();
               if (var10 == Material.bhM || var10 == Material.bhV) {
                  this.N(var1, var9, this.dRQ);
               }
            }
         }
      }
   }

   protected void i(World var1, net.minecraft.util.b var2, int var3) {
      int var4 = var3 * var3;

      for (int var5 = -var3; var5 <= var3; var5++) {
         for (int var6 = -var3; var6 <= var3; var6++) {
            if (var5 * var5 + var6 * var6 <= var4) {
               net.minecraft.util.b var7 = var2.C(var5, 0, var6);
               Material var8 = var1.L(var7).dg().xO();
               if (var8 == Material.bhM || var8 == Material.bhV) {
                  this.N(var1, var7, this.dRQ);
               }
            }
         }
      }
   }
}
