package net.optifine;

import net.minecraft.block.BlockAir;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class h {
   public static void a(net.minecraft.client.settings.a var0, World var1) {
      if (var0 != null) {
         byte var2 = 3;
         if (var0.cme) {
            var2 = 1;
         }

         BlockAir.d(Blocks.cOB, var2);
         BlockAir.d(Blocks.cOA, var2);
      }

      if (var1 != null) {
         net.minecraft.world.chunk.h var25 = var1.awr();
         if (var25 != null) {
            Entity var3 = net.minecraft.src.a.BL().Co();
            if (var3 != null) {
               int var4 = (int)var3.gW / 16;
               int var5 = (int)var3.gY / 16;
               int var6 = var4 - 512;
               int var7 = var4 + 512;
               int var8 = var5 - 512;
               int var9 = var5 + 512;
               int var10 = 0;

               for (int var11 = var6; var11 < var7; var11++) {
                  for (int var12 = var8; var12 < var9; var12++) {
                     if (var25.G(var11, var12)) {
                        net.minecraft.world.chunk.a var13 = var25.J(var11, var12);
                        if (var13 != null && !(var13 instanceof net.minecraft.world.chunk.g)) {
                           int var14 = var11 << 4;
                           int var15 = var12 << 4;
                           int var16 = var14 + 16;
                           int var17 = var15 + 16;
                           d var18 = new d(0, 0, 0);
                           d var19 = new d(0, 0, 0);

                           for (int var20 = var14; var20 < var16; var20++) {
                              for (int var21 = var15; var21 < var17; var21++) {
                                 var18.ah(var20, 0, var21);
                                 net.minecraft.util.b var22 = var1.aS(var18);

                                 for (int var23 = 0; var23 < var22.xg(); var23++) {
                                    var19.ah(var20, var23, var21);
                                    IBlockState var24 = var1.L(var19);
                                    if (var24.dg().xO() == Material.bhT) {
                                       var1.x(var20, var21, var19.xg(), var22.xg());
                                       var10++;
                                       break;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               if (var10 > 0) {
                  String var26 = "server";
                  if (net.minecraft.src.a.anN()) {
                     var26 = "client";
                  }

                  net.minecraft.src.a.fQ("ClearWater (" + var26 + ") relighted " + var10 + " chunks");
               }
            }
         }
      }
   }
}
