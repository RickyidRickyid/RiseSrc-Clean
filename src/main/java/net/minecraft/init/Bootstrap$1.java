package net.minecraft.init;

import net.minecraft.dispenser.b;
import net.minecraft.dispenser.h;
import net.minecraft.entity.ag;
import net.minecraft.entity.projectile.a;
import net.minecraft.world.World;

class Bootstrap$1 extends b {
   @Override
   protected ag a(World var1, h var2) {
      a var3 = new a(var1, var2.getX(), var2.getY(), var2.getZ());
      var3.cNm = 1;
      return var3;
   }
}
