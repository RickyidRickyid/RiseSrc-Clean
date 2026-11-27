package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHugeMushroom;
import net.minecraft.block.BlockHugeMushroom$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class b extends ao {
   private Block dRh;

   public b(Block var1) {
      super(true);
      this.dRh = var1;
   }

   public b() {
      super(false);
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      if (this.dRh == null) {
         this.dRh = var2.nextBoolean() ? Blocks.cQy : Blocks.cQz;
      }

      int var4 = var2.nextInt(3) + 4;
      boolean var5 = true;
      if (var3.xg() >= 1 && var3.xg() + var4 + 1 < 256) {
         for (int var6 = var3.xg(); var6 <= var3.xg() + 1 + var4; var6++) {
            byte var7 = 3;
            if (var6 <= var3.xg() + 3) {
               var7 = 0;
            }

            net.minecraft.util.g var8 = new net.minecraft.util.g();

            for (int var9 = var3.xf() - var7; var9 <= var3.xf() + var7 && var5; var9++) {
               for (int var10 = var3.xj() - var7; var10 <= var3.xj() + var7 && var5; var10++) {
                  if (var6 >= 0 && var6 < 256) {
                     Block var11 = var1.L(var8.E(var9, var6, var10)).dg();
                     if (var11.xO() != Material.bhM && var11.xO() != Material.bhV) {
                        var5 = false;
                     }
                  } else {
                     var5 = false;
                  }
               }
            }
         }

         if (!var5) {
            return false;
         } else {
            Block var19 = var1.L(var3.arK()).dg();
            if (var19 != Blocks.cOv && var19 != Blocks.cOu && var19 != Blocks.cQO) {
               return false;
            } else {
               int var20 = var3.xg() + var4;
               if (this.dRh == Blocks.cQz) {
                  var20 = var3.xg() + var4 - 3;
               }

               for (int var21 = var20; var21 <= var3.xg() + var4; var21++) {
                  int var23 = 1;
                  if (var21 < var3.xg() + var4) {
                     var23++;
                  }

                  if (this.dRh == Blocks.cQy) {
                     var23 = 3;
                  }

                  int var25 = var3.xf() - var23;
                  int var26 = var3.xf() + var23;
                  int var12 = var3.xj() - var23;
                  int var13 = var3.xj() + var23;

                  for (int var14 = var25; var14 <= var26; var14++) {
                     for (int var15 = var12; var15 <= var13; var15++) {
                        int var16 = 5;
                        if (var14 == var25) {
                           var16--;
                        } else if (var14 == var26) {
                           var16++;
                        }

                        if (var15 == var12) {
                           var16 -= 3;
                        } else if (var15 == var13) {
                           var16 += 3;
                        }

                        BlockHugeMushroom$EnumType var17 = BlockHugeMushroom$EnumType.aY(var16);
                        if (this.dRh == Blocks.cQy || var21 < var3.xg() + var4) {
                           if ((var14 == var25 || var14 == var26) && (var15 == var12 || var15 == var13)) {
                              continue;
                           }

                           if (var14 == var3.xf() - (var23 - 1) && var15 == var12) {
                              var17 = BlockHugeMushroom$EnumType.aZA;
                           }

                           if (var14 == var25 && var15 == var3.xj() - (var23 - 1)) {
                              var17 = BlockHugeMushroom$EnumType.aZA;
                           }

                           if (var14 == var3.xf() + (var23 - 1) && var15 == var12) {
                              var17 = BlockHugeMushroom$EnumType.aZC;
                           }

                           if (var14 == var26 && var15 == var3.xj() - (var23 - 1)) {
                              var17 = BlockHugeMushroom$EnumType.aZC;
                           }

                           if (var14 == var3.xf() - (var23 - 1) && var15 == var13) {
                              var17 = BlockHugeMushroom$EnumType.aZG;
                           }

                           if (var14 == var25 && var15 == var3.xj() + (var23 - 1)) {
                              var17 = BlockHugeMushroom$EnumType.aZG;
                           }

                           if (var14 == var3.xf() + (var23 - 1) && var15 == var13) {
                              var17 = BlockHugeMushroom$EnumType.aZI;
                           }

                           if (var14 == var26 && var15 == var3.xj() + (var23 - 1)) {
                              var17 = BlockHugeMushroom$EnumType.aZI;
                           }
                        }

                        if (var17 == BlockHugeMushroom$EnumType.aZE && var21 < var3.xg() + var4) {
                           var17 = BlockHugeMushroom$EnumType.aZK;
                        }

                        if (var3.xg() >= var3.xg() + var4 - 1 || var17 != BlockHugeMushroom$EnumType.aZK) {
                           net.minecraft.util.b var18 = new net.minecraft.util.b(var14, var21, var15);
                           if (!var1.L(var18).dg().isFullBlock()) {
                              this.N(var1, var18, this.dRh.yz().a(BlockHugeMushroom.aZy, var17));
                           }
                        }
                     }
                  }
               }

               for (int var22 = 0; var22 < var4; var22++) {
                  Block var24 = var1.L(var3.hq(var22)).dg();
                  if (!var24.isFullBlock()) {
                     this.N(var1, var3.hq(var22), this.dRh.yz().a(BlockHugeMushroom.aZy, BlockHugeMushroom$EnumType.aZJ));
                  }
               }

               return true;
            }
         }
      } else {
         return false;
      }
   }
}
