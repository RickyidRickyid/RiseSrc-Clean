package net.minecraft.client.particle;

import net.minecraft.world.World;

public class bs implements bx {
   @Override
   public ae a(int var1, World var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      bn var16 = new bn(var2, var3, var5, var7, var9, var11, var13);
      var16.cw(144);
      float var17 = var2.dGA.nextFloat() * 0.5F + 0.35F;
      var16.h(1.0F * var17, 0.0F * var17, 1.0F * var17);
      return var16;
   }
}
