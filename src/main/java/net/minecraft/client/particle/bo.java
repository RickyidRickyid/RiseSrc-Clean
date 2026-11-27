package net.minecraft.client.particle;

import net.minecraft.world.World;

public class bo implements bx {
   @Override
   public ae a(int var1, World var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      bn var16 = new bn(var2, var3, var5, var7, var9, var11, var13);
      var16.aj(0.15F);
      var16.h((float)var9, (float)var11, (float)var13);
      return var16;
   }
}
