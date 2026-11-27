package net.minecraft.init;

import net.minecraft.dispenser.b;
import net.minecraft.dispenser.h;
import net.minecraft.entity.ag;
import net.minecraft.world.World;

class Bootstrap$3 extends b {
   @Override
   protected ag a(World var1, h var2) {
      return new net.minecraft.entity.projectile.h(var1, var2.getX(), var2.getY(), var2.getZ());
   }
}
