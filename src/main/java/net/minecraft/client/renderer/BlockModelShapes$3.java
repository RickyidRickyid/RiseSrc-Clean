package net.minecraft.client.renderer;

import com.google.common.collect.Maps;
import java.util.LinkedHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStem;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.util.ao;

class BlockModelShapes$3 extends StateMapperBase {
   BlockModelShapes$3(BlockModelShapes var1) {
   }

   @Override
   protected ModelResourceLocation C(IBlockState var1) {
      LinkedHashMap var2 = Maps.newLinkedHashMap(var1.AH());
      if (var1.b(BlockStem.beS) != ao.dzH) {
         var2.remove(BlockStem.beR);
      }

      return new ModelResourceLocation(Block.aVt.y(var1.dg()), this.g(var2));
   }
}
