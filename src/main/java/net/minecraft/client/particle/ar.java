package net.minecraft.client.particle;

import net.minecraft.world.World;

public class ar implements bx {
   @Override
   public ae a(int var1, World var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      aq var16 = new aq(var2, var3, var5 + 0.5, var7, var9, var11, var13);
      var16.ct(81);
      var16.h(1.0F, 1.0F, 1.0F);
      return var16;
   }
}
