package net.minecraft.client.renderer;

import net.minecraft.block.BlockQuartz;
import net.minecraft.block.BlockQuartz$EnumType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.resources.model.ModelResourceLocation;

class BlockModelShapes$1 extends StateMapperBase {
   BlockModelShapes$1(BlockModelShapes var1) {
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   protected ModelResourceLocation C(IBlockState var1) {
      BlockQuartz$EnumType var2 = var1.b(BlockQuartz.bca);
      switch (var2) {
         case bcc:
         default:
            return new ModelResourceLocation("quartz_block", "normal");
         case bcd:
            return new ModelResourceLocation("chiseled_quartz_block", "normal");
         case bce:
            return new ModelResourceLocation("quartz_column", "axis=y");
         case bcf:
            return new ModelResourceLocation("quartz_column", "axis=x");
         case bcg:
            return new ModelResourceLocation("quartz_column", "axis=z");
      }
   }
}
