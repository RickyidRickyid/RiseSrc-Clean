package net.minecraft.item;

import net.minecraft.block.Block;

public class am extends af {
   public am(Block var1) {
      super(var1);
      this.fW(0);
      this.bN(true);
   }

   @Override
   public int fV(int var1) {
      return var1;
   }

   @Override
   public String ao(ItemStack var1) {
      return super.yo() + "." + b.fS(var1.yP()).yo();
   }
}
