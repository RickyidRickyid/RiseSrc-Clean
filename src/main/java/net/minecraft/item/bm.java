package net.minecraft.item;

import net.minecraft.block.BlockLeaves;

public class bm extends af {
   private final BlockLeaves cZT;

   public bm(BlockLeaves var1) {
      super(var1);
      this.cZT = var1;
      this.fW(0);
      this.bN(true);
   }

   @Override
   public int fV(int var1) {
      return var1 | 4;
   }

   @Override
   public int e(ItemStack var1, int var2) {
      return this.cZT.e(this.cZT.aM(var1.yP()));
   }

   @Override
   public String ao(ItemStack var1) {
      return super.yo() + "." + this.cZT.aZ(var1.yP()).yo();
   }
}
