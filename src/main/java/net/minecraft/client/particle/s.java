package net.minecraft.client.particle;

import net.minecraft.world.World;

public class s implements bx {
   @Override
   public ae a(int var1, World var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      q var16 = new q(var2, var3, var5, var7, var9, var11, var13);
      var16.h(var16.Ji() * 0.3F, var16.Jj() * 0.8F, var16.Jk());
      var16.Jn();
      return var16;
   }
}
