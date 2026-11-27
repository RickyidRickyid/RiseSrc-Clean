package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ag extends ao {
   private final Block dSj;

   public ag(Block var1) {
      this.dSj = var1;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      if (var1.aG(var3) && var1.L(var3.arK()).dg() == this.dSj) {
         int var4 = var2.nextInt(32) + 6;
         int var5 = var2.nextInt(4) + 1;
         net.minecraft.util.g var6 = new net.minecraft.util.g();

         for (int var7 = var3.xf() - var5; var7 <= var3.xf() + var5; var7++) {
            for (int var8 = var3.xj() - var5; var8 <= var3.xj() + var5; var8++) {
               int var9 = var7 - var3.xf();
               int var10 = var8 - var3.xj();
               if (var9 * var9 + var10 * var10 <= var5 * var5 + 1 && var1.L(var6.E(var7, var3.xg() - 1, var8)).dg() != this.dSj) {
                  return false;
               }
            }
         }

         for (int var12 = var3.xg(); var12 < var3.xg() + var4 && var12 < 256; var12++) {
            for (int var14 = var3.xf() - var5; var14 <= var3.xf() + var5; var14++) {
               for (int var15 = var3.xj() - var5; var15 <= var3.xj() + var5; var15++) {
                  int var16 = var14 - var3.xf();
                  int var11 = var15 - var3.xj();
                  if (var16 * var16 + var11 * var11 <= var5 * var5 + 1) {
                     var1.a(new net.minecraft.util.b(var14, var12, var15), Blocks.cPr.yz(), 2);
                  }
               }
            }
         }

         net.minecraft.entity.item.c var13 = new net.minecraft.entity.item.c(var1);
         var13.b((double)((float)var3.xf() + 0.5F), (double)(var3.xg() + var4), (double)((float)var3.xj() + 0.5F), var2.nextFloat() * 360.0F, 0.0F);
         var1.H(var13);
         var1.a(var3.hq(var4), Blocks.cOz.yz(), 2);
         return true;
      } else {
         return false;
      }
   }
}
