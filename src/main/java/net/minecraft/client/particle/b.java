package net.minecraft.client.particle;

import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class b implements bx {
   @Override
   public ae a(int var1, World var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      return new a(var2, var3, var5, var7, Item.I(Blocks.cRN));
   }
}
