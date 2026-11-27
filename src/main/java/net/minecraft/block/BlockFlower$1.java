package net.minecraft.block;

import com.google.common.base.Predicate;

class BlockFlower$1 implements Predicate<BlockFlower$EnumFlowerType> {
   BlockFlower$1(BlockFlower var1) {
      this.aYu = var1;
   }

   public boolean a(BlockFlower$EnumFlowerType var1) {
      return var1.zb() == this.aYu.zb();
   }
}
