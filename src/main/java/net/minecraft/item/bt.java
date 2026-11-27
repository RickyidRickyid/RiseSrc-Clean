package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.Block;

public class bt extends af {
   protected final Block cZX;
   protected final Function<ItemStack, String> cZY;

   public bt(Block var1, Block var2, Function<ItemStack, String> var3) {
      super(var1);
      this.cZX = var2;
      this.cZY = var3;
      this.fW(0);
      this.bN(true);
   }

   public bt(Block var1, Block var2, String[] var3) {
      this(var1, var2, new bu(var3));
   }

   @Override
   public int fV(int var1) {
      return var1;
   }

   @Override
   public String ao(ItemStack var1) {
      return super.yo() + "." + (String)this.cZY.apply(var1);
   }
}
