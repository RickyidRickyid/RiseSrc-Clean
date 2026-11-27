package net.minecraft.init;

import net.minecraft.dispenser.b;
import net.minecraft.dispenser.h;
import net.minecraft.entity.ag;
import net.minecraft.entity.item.f;
import net.minecraft.world.World;

class Bootstrap$4 extends b {
   @Override
   protected ag a(World var1, h var2) {
      return new f(var1, var2.getX(), var2.getY(), var2.getZ());
   }

   @Override
   protected float TM() {
      return super.TM() * 0.5F;
   }

   @Override
   protected float TN() {
      return super.TN() * 1.25F;
   }
}
