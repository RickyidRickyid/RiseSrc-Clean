package hackclient.rise;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;

public final class aii implements aeh {
   public static List<aim> a(aim var0, aim var1, boolean var2) {
      return a(var0, var1, var2, 9.5);
   }

   public static List<aim> a(aim var0, aim var1, boolean var2, double var3) {
      net.minecraft.util.b var5 = new net.minecraft.util.b(var0.vS());
      IBlockState var6 = aHu.bkd.L(var5);
      if (var6 == null) {
         return null;
      } else {
         Block var7 = var6.dg();
         if (var7 == null) {
            return null;
         } else {
            if (!g(var7)) {
               var0 = var0.o(0.0, 1.0, 0.0);
            }

            aij var8 = new aij(var0, var1);
            var8.vL();
            int var9 = 0;
            aim var10 = null;
            aim var11 = null;
            var var12 = new ArrayList();
            var var13 = var8.vK();

            for (aim var15 : var13) {
               if (var9 != 0 && var9 != var13.size() - 1) {
                  boolean var16 = true;
                  if (var15.c(var11) > var3 * var3) {
                     var16 = false;
                  } else {
                     double var17 = Math.min(var11.getX(), var15.getX());
                     double var19 = Math.min(var11.getY(), var15.getY());
                     double var21 = Math.min(var11.getZ(), var15.getZ());
                     double var23 = Math.max(var11.getX(), var15.getX());
                     double var25 = Math.max(var11.getY(), var15.getY());
                     double var27 = Math.max(var11.getZ(), var15.getZ());

                     label62:
                     for (int var29 = (int)var17; (double)var29 <= var23; var29++) {
                        for (int var30 = (int)var19; (double)var30 <= var25; var30++) {
                           for (int var31 = (int)var21; (double)var31 <= var27; var31++) {
                              if (!aij.a(var29, var30, var31, false)) {
                                 var16 = false;
                                 break label62;
                              }
                           }
                        }
                     }
                  }

                  if (!var16) {
                     var12.add(var10.o(0.5, 0.0, 0.5));
                     var11 = var10;
                  }
               } else {
                  var12.add(var15.o(0.5, 0.0, 0.5));
                  var11 = var15;
               }

               var10 = var15;
               var9++;
            }

            if (var2) {
               var12.add(var1);
            }

            return var12;
         }
      }
   }

   private static boolean g(Block var0) {
      Material var1 = var0.xO();
      return var1 == Material.bhM
         || var1 == Material.bhW
         || var1 == Material.bhX
         || var0 == Blocks.cPM
         || var0 == Blocks.cOB
         || var0 == Blocks.cOA
         || var0 == Blocks.cPP
         || var0 == Blocks.cPF;
   }

   @Generated
   private aii() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
