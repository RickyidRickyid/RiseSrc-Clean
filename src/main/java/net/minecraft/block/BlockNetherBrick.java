package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;

public class BlockNetherBrick extends Block {
   public BlockNetherBrick() {
      super(Material.bhQ);
      this.a(a.csV);
   }

   @Override
   public MapColor b(IBlockState var1) {
      return MapColor.bhJ;
   }
}
