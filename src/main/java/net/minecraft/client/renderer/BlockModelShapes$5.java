package net.minecraft.client.renderer;

import com.google.common.collect.Maps;
import java.util.LinkedHashMap;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.resources.model.ModelResourceLocation;

class BlockModelShapes$5 extends StateMapperBase {
   BlockModelShapes$5(BlockModelShapes var1) {
   }

   @Override
   protected ModelResourceLocation C(IBlockState var1) {
      LinkedHashMap var2 = Maps.newLinkedHashMap(var1.AH());
      String var3 = BlockDirt.aXa.a((BlockDirt$DirtType)var2.remove(BlockDirt.aXa));
      if (BlockDirt$DirtType.aXe != var1.b(BlockDirt.aXa)) {
         var2.remove(BlockDirt.aXb);
      }

      return new ModelResourceLocation(var3, this.g(var2));
   }
}
