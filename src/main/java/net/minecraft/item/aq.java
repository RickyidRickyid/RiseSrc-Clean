package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.world.d;

public class aq extends bt {
   public aq(Block var1, Block var2, Function<ItemStack, String> var3) {
      super(var1, var2, var3);
   }

   @Override
   public int e(ItemStack var1, int var2) {
      BlockDoublePlant$EnumPlantType var3 = BlockDoublePlant$EnumPlantType.aW(var1.yP());
      return var3 != BlockDoublePlant$EnumPlantType.aXH && var3 != BlockDoublePlant$EnumPlantType.aXI ? super.e(var1, var2) : d.B(0.5, 1.0);
   }
}
