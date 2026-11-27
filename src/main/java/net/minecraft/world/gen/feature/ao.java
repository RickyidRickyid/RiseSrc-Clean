package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;

public abstract class ao {
   private final boolean dSx;

   public ao() {
      this(false);
   }

   public ao(boolean var1) {
      this.dSx = var1;
   }

   public abstract boolean b(World var1, Random var2, net.minecraft.util.b var3);

   public void azj() {
   }

   protected void N(World var1, net.minecraft.util.b var2, IBlockState var3) {
      if (this.dSx) {
         var1.a(var2, var3, 3);
      } else {
         var1.a(var2, var3, 2);
      }
   }
}
