package net.minecraft.world.gen.feature;

import com.google.common.base.Predicate;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockHelper;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class aa extends ao {
   private final IBlockState dSa;
   private final int dSb;
   private final Predicate<IBlockState> dSc;

   public aa(IBlockState var1, int var2) {
      this(var1, var2, BlockHelper.x(Blocks.cOt));
   }

   public aa(IBlockState var1, int var2, Predicate<IBlockState> var3) {
      this.dSa = var1;
      this.dSb = var2;
      this.dSc = var3;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      float var4 = var2.nextFloat() * (float) Math.PI;
      double var5 = (double)((float)(var3.xf() + 8) + bt.bx(var4) * (float)this.dSb / 8.0F);
      double var7 = (double)((float)(var3.xf() + 8) - bt.bx(var4) * (float)this.dSb / 8.0F);
      double var9 = (double)((float)(var3.xj() + 8) + bt.bB(var4) * (float)this.dSb / 8.0F);
      double var11 = (double)((float)(var3.xj() + 8) - bt.bB(var4) * (float)this.dSb / 8.0F);
      double var13 = (double)(var3.xg() + var2.nextInt(3) - 2);
      double var15 = (double)(var3.xg() + var2.nextInt(3) - 2);

      for (int var17 = 0; var17 < this.dSb; var17++) {
         float var18 = (float)var17 / (float)this.dSb;
         double var19 = var5 + (var7 - var5) * (double)var18;
         double var21 = var13 + (var15 - var13) * (double)var18;
         double var23 = var9 + (var11 - var9) * (double)var18;
         double var25 = var2.nextDouble() * (double)this.dSb / 16.0;
         double var27 = (double)(bt.bx((float) Math.PI * var18) + 1.0F) * var25 + 1.0;
         double var29 = (double)(bt.bx((float) Math.PI * var18) + 1.0F) * var25 + 1.0;
         int var31 = bt.aI(var19 - var27 / 2.0);
         int var32 = bt.aI(var21 - var29 / 2.0);
         int var33 = bt.aI(var23 - var27 / 2.0);
         int var34 = bt.aI(var19 + var27 / 2.0);
         int var35 = bt.aI(var21 + var29 / 2.0);
         int var36 = bt.aI(var23 + var27 / 2.0);

         for (int var37 = var31; var37 <= var34; var37++) {
            double var38 = ((double)var37 + 0.5 - var19) / (var27 / 2.0);
            if (var38 * var38 < 1.0) {
               for (int var40 = var32; var40 <= var35; var40++) {
                  double var41 = ((double)var40 + 0.5 - var21) / (var29 / 2.0);
                  if (var38 * var38 + var41 * var41 < 1.0) {
                     for (int var43 = var33; var43 <= var36; var43++) {
                        double var44 = ((double)var43 + 0.5 - var23) / (var27 / 2.0);
                        if (var38 * var38 + var41 * var41 + var44 * var44 < 1.0) {
                           net.minecraft.util.b var46 = new net.minecraft.util.b(var37, var40, var43);
                           if (this.dSc.apply(var1.L(var46))) {
                              var1.a(var46, this.dSa, 2);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return true;
   }
}
