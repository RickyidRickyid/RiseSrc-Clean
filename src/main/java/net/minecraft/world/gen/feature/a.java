package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public abstract class a extends ao {
   public a(boolean var1) {
      super(var1);
   }

   protected boolean L(Block var1) {
      Material var2 = var1.xO();
      return var2 == Material.bhM
         || var2 == Material.bhV
         || var1 == Blocks.cOu
         || var1 == Blocks.cOv
         || var1 == Blocks.cOJ
         || var1 == Blocks.cOK
         || var1 == Blocks.cOy
         || var1 == Blocks.cQF;
   }

   public void c(World var1, Random var2, net.minecraft.util.b var3) {
   }

   protected void af(World var1, net.minecraft.util.b var2) {
      if (var1.L(var2).dg() != Blocks.cOv) {
         this.N(var1, var2, Blocks.cOv.yz());
      }
   }
}
