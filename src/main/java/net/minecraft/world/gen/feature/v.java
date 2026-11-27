package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class v extends ao {
   private final Block dRU;

   public v(Block var1) {
      this.dRU = var1;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      var3 = var3.C(-8, 0, -8);

      while (var3.xg() > 5 && var1.aG(var3)) {
         var3 = var3.arK();
      }

      if (var3.xg() <= 4) {
         return false;
      } else {
         var3 = var3.hr(4);
         boolean[] var4 = new boolean[2048];
         int var5 = var2.nextInt(4) + 4;

         for (int var6 = 0; var6 < var5; var6++) {
            double var7 = var2.nextDouble() * 6.0 + 3.0;
            double var9 = var2.nextDouble() * 4.0 + 2.0;
            double var11 = var2.nextDouble() * 6.0 + 3.0;
            double var13 = var2.nextDouble() * (16.0 - var7 - 2.0) + 1.0 + var7 / 2.0;
            double var15 = var2.nextDouble() * (8.0 - var9 - 4.0) + 2.0 + var9 / 2.0;
            double var17 = var2.nextDouble() * (16.0 - var11 - 2.0) + 1.0 + var11 / 2.0;

            for (int var19 = 1; var19 < 15; var19++) {
               for (int var20 = 1; var20 < 15; var20++) {
                  for (int var21 = 1; var21 < 7; var21++) {
                     double var22 = ((double)var19 - var13) / (var7 / 2.0);
                     double var24 = ((double)var21 - var15) / (var9 / 2.0);
                     double var26 = ((double)var20 - var17) / (var11 / 2.0);
                     double var28 = var22 * var22 + var24 * var24 + var26 * var26;
                     if (var28 < 1.0) {
                        var4[(var19 * 16 + var20) * 8 + var21] = true;
                     }
                  }
               }
            }
         }

         for (int var32 = 0; var32 < 16; var32++) {
            for (int var37 = 0; var37 < 16; var37++) {
               for (int var8 = 0; var8 < 8; var8++) {
                  boolean var46 = !var4[(var32 * 16 + var37) * 8 + var8]
                     && (
                        var32 < 15 && var4[((var32 + 1) * 16 + var37) * 8 + var8]
                           || var32 > 0 && var4[((var32 - 1) * 16 + var37) * 8 + var8]
                           || var37 < 15 && var4[(var32 * 16 + var37 + 1) * 8 + var8]
                           || var37 > 0 && var4[(var32 * 16 + (var37 - 1)) * 8 + var8]
                           || var8 < 7 && var4[(var32 * 16 + var37) * 8 + var8 + 1]
                           || var8 > 0 && var4[(var32 * 16 + var37) * 8 + (var8 - 1)]
                     );
                  if (var46) {
                     Material var10 = var1.L(var3.C(var32, var8, var37)).dg().xO();
                     if (var8 >= 4 && var10.Ah()) {
                        return false;
                     }

                     if (var8 < 4 && !var10.Ai() && var1.L(var3.C(var32, var8, var37)).dg() != this.dRU) {
                        return false;
                     }
                  }
               }
            }
         }

         for (int var33 = 0; var33 < 16; var33++) {
            for (int var38 = 0; var38 < 16; var38++) {
               for (int var42 = 0; var42 < 8; var42++) {
                  if (var4[(var33 * 16 + var38) * 8 + var42]) {
                     var1.a(var3.C(var33, var42, var38), var42 >= 4 ? Blocks.cOs.yz() : this.dRU.yz(), 2);
                  }
               }
            }
         }

         for (int var34 = 0; var34 < 16; var34++) {
            for (int var39 = 0; var39 < 16; var39++) {
               for (int var43 = 4; var43 < 8; var43++) {
                  if (var4[(var34 * 16 + var39) * 8 + var43]) {
                     net.minecraft.util.b var47 = var3.C(var34, var43 - 1, var39);
                     if (var1.L(var47).dg() == Blocks.cOv && var1.b(net.minecraft.world.g.dFp, var3.C(var34, var43, var39)) > 0) {
                        net.minecraft.world.biome.j var49 = var1.aF(var47);
                        if (var49.dKp.dg() == Blocks.cQO) {
                           var1.a(var47, Blocks.cQO.yz(), 2);
                        } else {
                           var1.a(var47, Blocks.cOu.yz(), 2);
                        }
                     }
                  }
               }
            }
         }

         if (this.dRU.xO() == Material.bhU) {
            for (int var35 = 0; var35 < 16; var35++) {
               for (int var40 = 0; var40 < 16; var40++) {
                  for (int var44 = 0; var44 < 8; var44++) {
                     boolean var48 = !var4[(var35 * 16 + var40) * 8 + var44]
                        && (
                           var35 < 15 && var4[((var35 + 1) * 16 + var40) * 8 + var44]
                              || var35 > 0 && var4[((var35 - 1) * 16 + var40) * 8 + var44]
                              || var40 < 15 && var4[(var35 * 16 + var40 + 1) * 8 + var44]
                              || var40 > 0 && var4[(var35 * 16 + (var40 - 1)) * 8 + var44]
                              || var44 < 7 && var4[(var35 * 16 + var40) * 8 + var44 + 1]
                              || var44 > 0 && var4[(var35 * 16 + var40) * 8 + (var44 - 1)]
                        );
                     if (var48 && (var44 < 4 || var2.nextInt(2) != 0) && var1.L(var3.C(var35, var44, var40)).dg().xO().Ai()) {
                        var1.a(var3.C(var35, var44, var40), Blocks.cOt.yz(), 2);
                     }
                  }
               }
            }
         }

         if (this.dRU.xO() == Material.bhT) {
            for (int var36 = 0; var36 < 16; var36++) {
               for (int var41 = 0; var41 < 16; var41++) {
                  byte var45 = 4;
                  if (var1.aW(var3.C(var36, 4, var41))) {
                     var1.a(var3.C(var36, 4, var41), Blocks.cQa.yz(), 2);
                  }
               }
            }
         }

         return true;
      }
   }
}
