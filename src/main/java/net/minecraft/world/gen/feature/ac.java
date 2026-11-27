package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ac extends ao {
   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      for (int var4 = 0; var4 < 20; var4++) {
         net.minecraft.util.b var5 = var3.C(var2.nextInt(4) - var2.nextInt(4), 0, var2.nextInt(4) - var2.nextInt(4));
         if (var1.aG(var5)) {
            net.minecraft.util.b var6 = var5.arK();
            if (var1.L(var6.arN()).dg().xO() == Material.bhT
               || var1.L(var6.arO()).dg().xO() == Material.bhT
               || var1.L(var6.arL()).dg().xO() == Material.bhT
               || var1.L(var6.arM()).dg().xO() == Material.bhT) {
               int var7 = 2 + var2.nextInt(var2.nextInt(3) + 1);

               for (int var8 = 0; var8 < var7; var8++) {
                  if (Blocks.cQe.p(var1, var5)) {
                     var1.a(var5.hq(var8), Blocks.cQe.yz(), 2);
                  }
               }
            }
         }
      }

      return true;
   }
}
