package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ad extends ao {
   private final Block dSd;
   private final int dSe;

   public ad(Block var1, int var2) {
      this.dSd = var1;
      this.dSe = var2;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      if (var1.L(var3).dg().xO() != Material.bhT) {
         return false;
      } else {
         int var4 = var2.nextInt(this.dSe - 2) + 2;
         byte var5 = 2;

         for (int var6 = var3.xf() - var4; var6 <= var3.xf() + var4; var6++) {
            for (int var7 = var3.xj() - var4; var7 <= var3.xj() + var4; var7++) {
               int var8 = var6 - var3.xf();
               int var9 = var7 - var3.xj();
               if (var8 * var8 + var9 * var9 <= var4 * var4) {
                  for (int var10 = var3.xg() - 2; var10 <= var3.xg() + 2; var10++) {
                     net.minecraft.util.b var11 = new net.minecraft.util.b(var6, var10, var7);
                     Block var12 = var1.L(var11).dg();
                     if (var12 == Blocks.cOv || var12 == Blocks.cOu) {
                        var1.a(var11, this.dSd.yz(), 2);
                     }
                  }
               }
            }
         }

         return true;
      }
   }
}
