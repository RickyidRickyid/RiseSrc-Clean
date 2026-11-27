package net.minecraft.client.particle;

import net.minecraft.world.World;

public class ag implements bx {
   @Override
   public ae a(int var1, World var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      ai var16 = new ai(var2, var3, var5, var7, var9, var11, var13, net.minecraft.client.d.BL().bkl);
      var16.aj(0.99F);
      return var16;
   }
}
