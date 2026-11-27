package net.minecraft.command;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class q extends a {
   @Override
   public String SJ() {
      return "fill";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.fill.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 7) {
         throw new bo("commands.fill.usage");
      } else {
         var1.a(ad.crE, 0);
         net.minecraft.util.b var3 = a(var1, var2, 0, false);
         net.minecraft.util.b var4 = a(var1, var2, 3, false);
         Block var5 = a.g(var1, var2[6]);
         int var6 = 0;
         if (var2.length >= 8) {
            var6 = h(var2[7], 0, 15);
         }

         net.minecraft.util.b var7 = new net.minecraft.util.b(Math.min(var3.xf(), var4.xf()), Math.min(var3.xg(), var4.xg()), Math.min(var3.xj(), var4.xj()));
         net.minecraft.util.b var8 = new net.minecraft.util.b(Math.max(var3.xf(), var4.xf()), Math.max(var3.xg(), var4.xg()), Math.max(var3.xj(), var4.xj()));
         int var9 = (var8.xf() - var7.xf() + 1) * (var8.xg() - var7.xg() + 1) * (var8.xj() - var7.xj() + 1);
         if (var9 > 32768) {
            throw new n("commands.fill.tooManyBlocks", var9, 32768);
         } else if (var7.xg() >= 0 && var8.xg() < 256) {
            World var10 = var1.SQ();

            for (int var11 = var7.xj(); var11 < var8.xj() + 16; var11 += 16) {
               for (int var12 = var7.xf(); var12 < var8.xf() + 16; var12 += 16) {
                  if (!var10.aJ(new net.minecraft.util.b(var12, var8.xg() - var7.xg(), var11))) {
                     throw new n("commands.fill.outOfWorld");
                  }
               }
            }

            net.minecraft.nbt.n var23 = new net.minecraft.nbt.n();
            boolean var24 = false;
            if (var2.length >= 10 && var5.xW()) {
               String var13 = a(var1, var2, 9).asc();

               try {
                  var23 = net.minecraft.nbt.b.eC(var13);
                  var24 = true;
               } catch (net.minecraft.nbt.i var21) {
                  throw new n("commands.fill.tagError", var21.getMessage());
               }
            }

            ArrayList var25 = Lists.newArrayList();
            var9 = 0;

            for (int var14 = var7.xj(); var14 <= var8.xj(); var14++) {
               for (int var15 = var7.xg(); var15 <= var8.xg(); var15++) {
                  for (int var16 = var7.xf(); var16 <= var8.xf(); var16++) {
                     net.minecraft.util.b var17 = new net.minecraft.util.b(var16, var15, var14);
                     if (var2.length >= 9) {
                        if (!var2[8].equals("outline") && !var2[8].equals("hollow")) {
                           if (var2[8].equals("destroy")) {
                              var10.c(var17, true);
                           } else if (var2[8].equals("keep")) {
                              if (!var10.aG(var17)) {
                                 continue;
                              }
                           } else if (var2[8].equals("replace") && !var5.xW()) {
                              if (var2.length > 9) {
                                 Block var18 = a.g(var1, var2[9]);
                                 if (var10.L(var17).dg() != var18) {
                                    continue;
                                 }
                              }

                              if (var2.length > 10) {
                                 int var29 = a.dP(var2[10]);
                                 IBlockState var19 = var10.L(var17);
                                 if (var19.dg().c(var19) != var29) {
                                    continue;
                                 }
                              }
                           }
                        } else if (var16 != var7.xf()
                           && var16 != var8.xf()
                           && var15 != var7.xg()
                           && var15 != var8.xg()
                           && var14 != var7.xj()
                           && var14 != var8.xj()) {
                           if (var2[8].equals("hollow")) {
                              var10.a(var17, Blocks.cOs.yz(), 2);
                              var25.add(var17);
                           }
                           continue;
                        }
                     }

                     net.minecraft.tileentity.d var30 = var10.K(var17);
                     if (var30 != null) {
                        if (var30 instanceof net.minecraft.inventory.ab) {
                           ((net.minecraft.inventory.ab)var30).clear();
                        }

                        var10.a(var17, Blocks.cRN.yz(), var5 == Blocks.cRN ? 2 : 4);
                     }

                     IBlockState var31 = var5.aM(var6);
                     if (var10.a(var17, var31, 2)) {
                        var25.add(var17);
                        var9++;
                        if (var24) {
                           net.minecraft.tileentity.d var20 = var10.K(var17);
                           if (var20 != null) {
                              var23.B("x", var17.xf());
                              var23.B("y", var17.xg());
                              var23.B("z", var17.xj());
                              var20.a(var23);
                           }
                        }
                     }
                  }
               }
            }

            for (net.minecraft.util.b var27 : var25) {
               Block var28 = var10.L(var27).dg();
               var10.b(var27, var28);
            }

            if (var9 <= 0) {
               throw new n("commands.fill.failed");
            } else {
               var1.a(ad.crE, var9);
               a(var1, this, "commands.fill.success", new Object[]{var9});
            }
         } else {
            throw new n("commands.fill.outOfWorld");
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length > 0 && var2.length <= 3
         ? a(var2, 0, var3)
         : (
            var2.length > 3 && var2.length <= 6
               ? a(var2, 3, var3)
               : (
                  var2.length == 7
                     ? a(var2, Block.aVt.auk())
                     : (
                        var2.length == 9
                           ? a(var2, new String[]{"replace", "destroy", "keep", "hollow", "outline"})
                           : (var2.length == 10 && "replace".equals(var2[8]) ? a(var2, Block.aVt.auk()) : null)
                     )
               )
         );
   }
}
