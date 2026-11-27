package net.minecraft.client.renderer.block.statemap;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.resources.model.ModelResourceLocation;

public class DefaultStateMapper extends StateMapperBase {
   @Override
   protected ModelResourceLocation C(IBlockState var1) {
      return new ModelResourceLocation(Block.aVt.y(var1.dg()), this.g(var1.AH()));
   }
}
