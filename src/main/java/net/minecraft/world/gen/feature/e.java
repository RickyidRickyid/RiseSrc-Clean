package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class e extends ao {
   private final Block dRt;
   private final int dRu;

   public e(Block var1, int var2) {
      super(false);
      this.dRt = var1;
      this.dRu = var2;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      while (true) {
         label50: {
            if (var3.xg() > 3) {
               if (var1.aG(var3.arK())) {
                  break label50;
               }

               Block var4 = var1.L(var3.arK()).dg();
               if (var4 != Blocks.cOu && var4 != Blocks.cOv && var4 != Blocks.cOt) {
                  break label50;
               }
            }

            if (var3.xg() <= 3) {
               return false;
            }

            int var12 = this.dRu;

            for (int var5 = 0; var12 >= 0 && var5 < 3; var5++) {
               int var6 = var12 + var2.nextInt(2);
               int var7 = var12 + var2.nextInt(2);
               int var8 = var12 + var2.nextInt(2);
               float var9 = (float)(var6 + var7 + var8) * 0.333F + 0.5F;

               for (net.minecraft.util.b var11 : net.minecraft.util.b.b(var3.C(-var6, -var7, -var8), var3.C(var6, var7, var8))) {
                  if (var11.i(var3) <= (double)(var9 * var9)) {
                     var1.a(var11, this.dRt.yz(), 4);
                  }
               }

               var3 = var3.C(-(var12 + 1) + var2.nextInt(2 + var12 * 2), 0 - var2.nextInt(2), -(var12 + 1) + var2.nextInt(2 + var12 * 2));
            }

            return true;
         }

         var3 = var3.arK();
      }
   }
}
