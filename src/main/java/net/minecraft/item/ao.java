package net.minecraft.item;

import net.minecraft.block.Block;

public class ao extends af {
   private final Block cZp;
   private String[] cZq;

   public ao(Block var1, boolean var2) {
      super(var1);
      this.cZp = var1;
      if (var2) {
         this.fW(0);
         this.bN(true);
      }
   }

   @Override
   public int e(ItemStack var1, int var2) {
      return this.cZp.e(this.cZp.aM(var1.yP()));
   }

   @Override
   public int fV(int var1) {
      return var1;
   }

   public ao j(String[] var1) {
      this.cZq = var1;
      return this;
   }

   @Override
   public String ao(ItemStack var1) {
      if (this.cZq == null) {
         return super.ao(var1);
      } else {
         int var2 = var1.yP();
         return var2 >= 0 && var2 < this.cZq.length ? super.ao(var1) + "." + this.cZq[var2] : super.ao(var1);
      }
   }
}
