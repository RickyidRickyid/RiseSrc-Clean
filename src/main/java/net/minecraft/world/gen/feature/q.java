package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class q extends ao {
   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      if (!var1.aG(var3)) {
         return false;
      } else if (var1.L(var3.arJ()).dg() != Blocks.cQn) {
         return false;
      } else {
         var1.a(var3, Blocks.cQp.yz(), 2);

         for (int var4 = 0; var4 < 1500; var4++) {
            net.minecraft.util.b var5 = var3.C(var2.nextInt(8) - var2.nextInt(8), -var2.nextInt(12), var2.nextInt(8) - var2.nextInt(8));
            if (var1.L(var5).dg().xO() == Material.bhM) {
               int var6 = 0;

               for (net.minecraft.util.ao var10 : net.minecraft.util.ao.values()) {
                  if (var1.L(var5.x(var10)).dg() == Blocks.cQp) {
                     var6++;
                  }

                  if (var6 > 1) {
                     break;
                  }
               }

               if (var6 == 1) {
                  var1.a(var5, Blocks.cQp.yz(), 2);
               }
            }
         }

         return true;
      }
   }
}
