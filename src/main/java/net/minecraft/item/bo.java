package net.minecraft.item;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Iterables;
import com.google.common.collect.Multisets;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.block.BlockStone;
import net.minecraft.block.BlockStone$EnumType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.network.Packet;
import net.minecraft.world.World;

public class bo extends bp {
   protected bo() {
      this.bN(true);
   }

   public static net.minecraft.world.storage.f b(int var0, World var1) {
      String var2 = "map_" + var0;
      net.minecraft.world.storage.f var3 = (net.minecraft.world.storage.f)var1.b(net.minecraft.world.storage.f.class, var2);
      if (var3 == null) {
         var3 = new net.minecraft.world.storage.f(var2);
         var1.a(var2, var3);
      }

      return var3;
   }

   public net.minecraft.world.storage.f a(ItemStack var1, World var2) {
      String var3 = "map_" + var1.yP();
      net.minecraft.world.storage.f var4 = (net.minecraft.world.storage.f)var2.b(net.minecraft.world.storage.f.class, var3);
      if (var4 == null && !var2.dGM) {
         var1.gf(var2.gC("map"));
         var3 = "map_" + var1.yP();
         var4 = new net.minecraft.world.storage.f(var3);
         var4.dWA = 3;
         var4.a((double)var2.awt().azZ(), (double)var2.awt().aAb(), var4.dWA);
         var4.dWz = (byte)var2.dGB.getDimensionId();
         var4.Mi();
         var2.a(var3, var4);
      }

      return var4;
   }

   public void a(World var1, Entity var2, net.minecraft.world.storage.f var3) {
      if (var1.dGB.getDimensionId() == var3.dWz && var2 instanceof EntityPlayer) {
         int var4 = 1 << var3.dWA;
         int var5 = var3.dWx;
         int var6 = var3.dWy;
         int var7 = net.minecraft.util.bt.aI(var2.gW - (double)var5) / var4 + 64;
         int var8 = net.minecraft.util.bt.aI(var2.gY - (double)var6) / var4 + 64;
         int var9 = 128 / var4;
         if (var1.dGB.awR()) {
            var9 /= 2;
         }

         net.minecraft.world.storage.g var10 = var3.Q((EntityPlayer)var2);
         var10.dWI++;
         boolean var11 = false;

         for (int var12 = var7 - var9 + 1; var12 < var7 + var9; var12++) {
            if ((var12 & 15) == (var10.dWI & 15) || var11) {
               var11 = false;
               double var13 = 0.0;

               for (int var15 = var8 - var9 - 1; var15 < var8 + var9; var15++) {
                  if (var12 >= 0 && var15 >= -1 && var12 < 128 && var15 < 128) {
                     int var16 = var12 - var7;
                     int var17 = var15 - var8;
                     boolean var18 = var16 * var16 + var17 * var17 > (var9 - 2) * (var9 - 2);
                     int var19 = (var5 / var4 + var12 - 64) * var4;
                     int var20 = (var6 / var4 + var15 - 64) * var4;
                     HashMultiset var21 = HashMultiset.create();
                     net.minecraft.world.chunk.a var22 = var1.aK(new net.minecraft.util.b(var19, 0, var20));
                     if (!var22.isEmpty()) {
                        int var23 = var19 & 15;
                        int var24 = var20 & 15;
                        int var25 = 0;
                        double var26 = 0.0;
                        if (var1.dGB.awR()) {
                           int var28 = var19 + var20 * 231871;
                           var28 = var28 * var28 * 31287121 + var28 * 11;
                           if ((var28 >> 20 & 1) == 0) {
                              var21.add(Blocks.cOv.b(Blocks.cOv.yz().a(BlockDirt.aXa, BlockDirt$DirtType.aXc)), 10);
                           } else {
                              var21.add(Blocks.cOt.b(Blocks.cOt.yz().a(BlockStone.beU, BlockStone$EnumType.beV)), 100);
                           }

                           var26 = 100.0;
                        } else {
                           net.minecraft.util.g var37 = new net.minecraft.util.g();

                           for (int var29 = 0; var29 < var4; var29++) {
                              for (int var30 = 0; var30 < var4; var30++) {
                                 int var31 = var22.aW(var29 + var23, var30 + var24) + 1;
                                 IBlockState var32 = Blocks.cOs.yz();
                                 if (var31 > 1) {
                                    do {
                                       var32 = var22.L(var37.E(var29 + var23, --var31, var30 + var24));
                                    } while (var32.dg().b(var32) == MapColor.bha && var31 > 0);

                                    if (var31 > 0 && var32.dg().xO().Ah()) {
                                       int var33 = var31 - 1;

                                       Block var34;
                                       do {
                                          var34 = var22.Q(var29 + var23, var33--, var30 + var24);
                                          var25++;
                                       } while (var33 > 0 && var34.xO().Ah());
                                    }
                                 }

                                 var26 += (double)var31 / (double)(var4 * var4);
                                 var21.add(var32.dg().b(var32));
                              }
                           }
                        }

                        var25 /= var4 * var4;
                        double var38 = (var26 - var13) * 4.0 / (double)(var4 + 4) + ((double)(var12 + var15 & 1) - 0.5) * 0.4;
                        byte var40 = 1;
                        if (var38 > 0.6) {
                           var40 = 2;
                        }

                        if (var38 < -0.6) {
                           var40 = 0;
                        }

                        MapColor var41 = (MapColor)Iterables.getFirst(Multisets.copyHighestCountFirst(var21), MapColor.bha);
                        if (var41 == MapColor.bhm) {
                           var38 = (double)var25 * 0.1 + (double)(var12 + var15 & 1) * 0.2;
                           var40 = 1;
                           if (var38 < 0.5) {
                              var40 = 2;
                           }

                           if (var38 > 0.9) {
                              var40 = 0;
                           }
                        }

                        var13 = var26;
                        if (var15 >= 0 && var16 * var16 + var17 * var17 < var9 * var9 && (!var18 || (var12 + var15 & 1) != 0)) {
                           byte var42 = var3.dWB[var12 + var15 * 128];
                           byte var43 = (byte)(var41.bhL * 4 + var40);
                           if (var42 != var43) {
                              var3.dWB[var12 + var15 * 128] = var43;
                              var3.bt(var12, var15);
                              var11 = true;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void a(ItemStack var1, World var2, Entity var3, int var4, boolean var5) {
      if (!var2.dGM) {
         net.minecraft.world.storage.f var6 = this.a(var1, var2);
         if (var3 instanceof EntityPlayer var7) {
            var6.c(var7, var1);
         }

         if (var5) {
            this.a(var2, var3, var6);
         }
      }
   }

   @Override
   public Packet e(ItemStack var1, World var2, EntityPlayer var3) {
      return this.a(var1, var2).f(var1, var2, var3);
   }

   @Override
   public void c(ItemStack var1, World var2, EntityPlayer var3) {
      if (var1.aeV() && var1.aeW().eR("map_is_scaling")) {
         net.minecraft.world.storage.f var4 = Items.cUx.a(var1, var2);
         var1.gf(var2.gC("map"));
         net.minecraft.world.storage.f var5 = new net.minecraft.world.storage.f("map_" + var1.yP());
         var5.dWA = (byte)(var4.dWA + 1);
         if (var5.dWA > 4) {
            var5.dWA = 4;
         }

         var5.a((double)var4.dWx, (double)var4.dWy, var5.dWA);
         var5.dWz = var4.dWz;
         var5.Mi();
         var2.a("map_" + var1.yP(), var5);
      }
   }

   @Override
   public void a(ItemStack var1, EntityPlayer var2, List<String> var3, boolean var4) {
      net.minecraft.world.storage.f var5 = this.a(var1, var2.bes);
      if (var4) {
         if (var5 == null) {
            var3.add("Unknown map");
         } else {
            var3.add("Scaling at 1:" + (1 << var5.dWA));
            var3.add("(Level " + var5.dWA + "/4)");
         }
      }
   }
}
