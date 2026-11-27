package net.minecraft.client.renderer;

import com.google.common.collect.Maps;
import java.util.LinkedHashMap;
import net.minecraft.block.BlockStoneSlab;
import net.minecraft.block.BlockStoneSlab$EnumType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.resources.model.ModelResourceLocation;

class BlockModelShapes$6 extends StateMapperBase {
   BlockModelShapes$6(BlockModelShapes var1) {
   }

   @Override
   protected ModelResourceLocation C(IBlockState var1) {
      LinkedHashMap var2 = Maps.newLinkedHashMap(var1.AH());
      String var3 = BlockStoneSlab.bfx.a((BlockStoneSlab$EnumType)var2.remove(BlockStoneSlab.bfx));
      var2.remove(BlockStoneSlab.bfw);
      String var4 = var1.b(BlockStoneSlab.bfw) ? "all" : "normal";
      return new ModelResourceLocation(var3 + "_double_slab", var4);
   }
}
