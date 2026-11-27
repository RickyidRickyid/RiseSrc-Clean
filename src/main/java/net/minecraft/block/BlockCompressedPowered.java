package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.l;

public class BlockCompressedPowered extends Block {
   public BlockCompressedPowered(Material var1, MapColor var2) {
      super(var1, var2);
   }

   @Override
   public boolean yi() {
      return true;
   }

   @Override
   public int a(l var1, b var2, IBlockState var3, ao var4) {
      return 15;
   }
}
