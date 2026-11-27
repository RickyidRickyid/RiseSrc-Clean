package net.minecraft.client.renderer;

import com.google.common.collect.Maps;
import java.util.LinkedHashMap;
import net.minecraft.block.BlockStoneSlab;
import net.minecraft.block.BlockStoneSlabNew;
import net.minecraft.block.BlockStoneSlabNew$EnumType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.resources.model.ModelResourceLocation;

class BlockModelShapes$7 extends StateMapperBase {
   BlockModelShapes$7(BlockModelShapes var1) {
   }

   @Override
   protected ModelResourceLocation C(IBlockState var1) {
      LinkedHashMap var2 = Maps.newLinkedHashMap(var1.AH());
      String var3 = BlockStoneSlabNew.bfN.a((BlockStoneSlabNew$EnumType)var2.remove(BlockStoneSlabNew.bfN));
      var2.remove(BlockStoneSlab.bfw);
      String var4 = var1.b(BlockStoneSlabNew.bfM) ? "all" : "normal";
      return new ModelResourceLocation(var3 + "_double_slab", var4);
   }
}
