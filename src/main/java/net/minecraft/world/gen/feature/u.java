package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class u extends ao {
   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      while (var1.aG(var3) && var3.xg() > 2) {
         var3 = var3.arK();
      }

      if (var1.L(var3).dg() != Blocks.cQb) {
         return false;
      } else {
         var3 = var3.hq(var2.nextInt(4));
         int var4 = var2.nextInt(4) + 7;
         int var5 = var4 / 4 + var2.nextInt(2);
         if (var5 > 1 && var2.nextInt(60) == 0) {
            var3 = var3.hq(10 + var2.nextInt(30));
         }

         for (int var6 = 0; var6 < var4; var6++) {
            float var7 = (1.0F - (float)var6 / (float)var4) * (float)var5;
            int var8 = bt.bM(var7);

            for (int var9 = -var8; var9 <= var8; var9++) {
               float var10 = (float)bt.hN(var9) - 0.25F;

               for (int var11 = -var8; var11 <= var8; var11++) {
                  float var12 = (float)bt.hN(var11) - 0.25F;
                  if ((var9 == 0 && var11 == 0 || var10 * var10 + var12 * var12 <= var7 * var7)
                     && (var9 != -var8 && var9 != var8 && var11 != -var8 && var11 != var8 || var2.nextFloat() <= 0.75F)) {
                     Block var13 = var1.L(var3.C(var9, var6, var11)).dg();
                     if (var13.xO() == Material.bhM || var13 == Blocks.cOv || var13 == Blocks.cQb || var13 == Blocks.cQa) {
                        this.N(var1, var3.C(var9, var6, var11), Blocks.cRT.yz());
                     }

                     if (var6 != 0 && var8 > 1) {
                        var13 = var1.L(var3.C(var9, -var6, var11)).dg();
                        if (var13.xO() == Material.bhM || var13 == Blocks.cOv || var13 == Blocks.cQb || var13 == Blocks.cQa) {
                           this.N(var1, var3.C(var9, -var6, var11), Blocks.cRT.yz());
                        }
                     }
                  }
               }
            }
         }

         int var15 = var5 - 1;
         if (var15 < 0) {
            var15 = 0;
         } else if (var15 > 1) {
            var15 = 1;
         }

         for (int var16 = -var15; var16 <= var15; var16++) {
            for (int var17 = -var15; var17 <= var15; var17++) {
               net.minecraft.util.b var18 = var3.C(var16, -1, var17);
               int var19 = 50;
               if (Math.abs(var16) == 1 && Math.abs(var17) == 1) {
                  var19 = var2.nextInt(5);
               }

               while (var18.xg() > 50) {
                  Block var20 = var1.L(var18).dg();
                  if (var20.xO() != Material.bhM && var20 != Blocks.cOv && var20 != Blocks.cQb && var20 != Blocks.cQa && var20 != Blocks.cRT) {
                     break;
                  }

                  this.N(var1, var18, Blocks.cRT.yz());
                  var18 = var18.arK();
                  if (--var19 <= 0) {
                     var18 = var18.hr(var2.nextInt(5) + 1);
                     var19 = var2.nextInt(5);
                  }
               }
            }
         }

         return true;
      }
   }
}
