package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class t extends ao {
   private final Block dRS = Blocks.cRT;
   private final int dRT;

   public t(int var1) {
      this.dRT = var1;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      while (var1.aG(var3) && var3.xg() > 2) {
         var3 = var3.arK();
      }

      if (var1.L(var3).dg() != Blocks.cQb) {
         return false;
      } else {
         int var4 = var2.nextInt(this.dRT - 2) + 2;
         boolean var5 = true;

         for (int var6 = var3.xf() - var4; var6 <= var3.xf() + var4; var6++) {
            for (int var7 = var3.xj() - var4; var7 <= var3.xj() + var4; var7++) {
               int var8 = var6 - var3.xf();
               int var9 = var7 - var3.xj();
               if (var8 * var8 + var9 * var9 <= var4 * var4) {
                  for (int var10 = var3.xg() - 1; var10 <= var3.xg() + 1; var10++) {
                     net.minecraft.util.b var11 = new net.minecraft.util.b(var6, var10, var7);
                     Block var12 = var1.L(var11).dg();
                     if (var12 == Blocks.cOv || var12 == Blocks.cQb || var12 == Blocks.cQa) {
                        var1.a(var11, this.dRS.yz(), 2);
                     }
                  }
               }
            }
         }

         return true;
      }
   }
}
