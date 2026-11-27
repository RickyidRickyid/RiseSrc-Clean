package net.minecraft.command;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class e extends a {
   @Override
   public String SJ() {
      return "clone";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.clone.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 9) {
         throw new bo("commands.clone.usage");
      } else {
         var1.a(ad.crE, 0);
         net.minecraft.util.b var3 = a(var1, var2, 0, false);
         net.minecraft.util.b var4 = a(var1, var2, 3, false);
         net.minecraft.util.b var5 = a(var1, var2, 6, false);
         net.minecraft.world.gen.structure.w var6 = new net.minecraft.world.gen.structure.w(var3, var4);
         net.minecraft.world.gen.structure.w var7 = new net.minecraft.world.gen.structure.w(var5, var5.b(var6.azw()));
         int var8 = var6.azx() * var6.azy() * var6.azz();
         if (var8 > 32768) {
            throw new n("commands.clone.tooManyBlocks", var8, 32768);
         } else {
            boolean var9 = false;
            Block var10 = null;
            int var11 = -1;
            if ((var2.length < 11 || !var2[10].equals("force") && !var2[10].equals("move")) && var6.b(var7)) {
               throw new n("commands.clone.noOverlap");
            } else {
               if (var2.length >= 11 && var2[10].equals("move")) {
                  var9 = true;
               }

               if (var6.dTS >= 0 && var6.dTV < 256 && var7.dTS >= 0 && var7.dTV < 256) {
                  World var12 = var1.SQ();
                  if (var12.a(var6) && var12.a(var7)) {
                     boolean var13 = false;
                     if (var2.length >= 10) {
                        if (var2[9].equals("masked")) {
                           var13 = true;
                        } else if (var2[9].equals("filtered")) {
                           if (var2.length < 12) {
                              throw new bo("commands.clone.usage");
                           }

                           var10 = g(var1, var2[11]);
                           if (var2.length >= 13) {
                              var11 = h(var2[12], 0, 15);
                           }
                        }
                     }

                     ArrayList var14 = Lists.newArrayList();
                     ArrayList var15 = Lists.newArrayList();
                     ArrayList var16 = Lists.newArrayList();
                     LinkedList var17 = Lists.newLinkedList();
                     net.minecraft.util.b var18 = new net.minecraft.util.b(var7.dTR - var6.dTR, var7.dTS - var6.dTS, var7.dTT - var6.dTT);

                     for (int var19 = var6.dTT; var19 <= var6.dTW; var19++) {
                        for (int var20 = var6.dTS; var20 <= var6.dTV; var20++) {
                           for (int var21 = var6.dTR; var21 <= var6.dTU; var21++) {
                              net.minecraft.util.b var22 = new net.minecraft.util.b(var21, var20, var19);
                              net.minecraft.util.b var23 = var22.b(var18);
                              IBlockState var24 = var12.L(var22);
                              if ((!var13 || var24.dg() != Blocks.cOs) && (var10 == null || var24.dg() == var10 && (var11 < 0 || var24.dg().c(var24) == var11))
                                 )
                               {
                                 net.minecraft.tileentity.d var25 = var12.K(var22);
                                 if (var25 != null) {
                                    net.minecraft.nbt.n var26 = new net.minecraft.nbt.n();
                                    var25.b(var26);
                                    var15.add(new f(var23, var24, var26));
                                    var17.addLast(var22);
                                 } else if (!var24.dg().isFullBlock() && !var24.dg().xS()) {
                                    var16.add(new f(var23, var24, null));
                                    var17.addFirst(var22);
                                 } else {
                                    var14.add(new f(var23, var24, null));
                                    var17.addLast(var22);
                                 }
                              }
                           }
                        }
                     }

                     if (var9) {
                        for (net.minecraft.util.b var31 : var17) {
                           net.minecraft.tileentity.d var34 = var12.K(var31);
                           if (var34 instanceof net.minecraft.inventory.ab) {
                              ((net.minecraft.inventory.ab)var34).clear();
                           }

                           var12.a(var31, Blocks.cRN.yz(), 2);
                        }

                        for (net.minecraft.util.b var32 : var17) {
                           var12.a(var32, Blocks.cOs.yz(), 3);
                        }
                     }

                     ArrayList var30 = Lists.newArrayList();
                     var30.addAll(var14);
                     var30.addAll(var15);
                     var30.addAll(var16);
                     List var33 = Lists.reverse(var30);

                     for (f var40 : var33) {
                        net.minecraft.tileentity.d var45 = var12.K(var40.crh);
                        if (var45 instanceof net.minecraft.inventory.ab) {
                           ((net.minecraft.inventory.ab)var45).clear();
                        }

                        var12.a(var40.crh, Blocks.cRN.yz(), 2);
                     }

                     var8 = 0;

                     for (f var41 : var30) {
                        if (var12.a(var41.crh, var41.cri, 2)) {
                           var8++;
                        }
                     }

                     for (f var42 : var15) {
                        net.minecraft.tileentity.d var46 = var12.K(var42.crh);
                        if (var42.crj != null && var46 != null) {
                           var42.crj.B("x", var42.crh.xf());
                           var42.crj.B("y", var42.crh.xg());
                           var42.crj.B("z", var42.crh.xj());
                           var46.a(var42.crj);
                           var46.Mi();
                        }

                        var12.a(var42.crh, var42.cri, 2);
                     }

                     for (f var43 : var33) {
                        var12.b(var43.crh, var43.cri.dg());
                     }

                     List var39 = var12.b(var6, false);
                     if (var39 != null) {
                        for (net.minecraft.world.s var47 : var39) {
                           if (var6.k(var47.dFS)) {
                              net.minecraft.util.b var48 = var47.dFS.b(var18);
                              var12.b(var48, var47.dg(), (int)(var47.dFT - var12.awt().aAc()), var47.hH);
                           }
                        }
                     }

                     if (var8 <= 0) {
                        throw new n("commands.clone.failed");
                     } else {
                        var1.a(ad.crE, var8);
                        a(var1, this, "commands.clone.success", new Object[]{var8});
                     }
                  } else {
                     throw new n("commands.clone.outOfWorld");
                  }
               } else {
                  throw new n("commands.clone.outOfWorld");
               }
            }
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
                  var2.length > 6 && var2.length <= 9
                     ? a(var2, 6, var3)
                     : (
                        var2.length == 10
                           ? a(var2, new String[]{"replace", "masked", "filtered"})
                           : (
                              var2.length == 11
                                 ? a(var2, new String[]{"normal", "force", "move"})
                                 : (var2.length == 12 && "filtered".equals(var2[9]) ? a(var2, Block.aVt.auk()) : null)
                           )
                     )
               )
         );
   }
}
