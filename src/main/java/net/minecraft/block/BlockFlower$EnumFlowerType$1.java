package net.minecraft.block;

import com.google.common.base.Predicate;

class BlockFlower$EnumFlowerType$1 implements Predicate<BlockFlower$EnumFlowerType> {
   BlockFlower$EnumFlowerType$1(BlockFlower$EnumFlowerColor var1) {
      this.aYO = var1;
   }

   public boolean a(BlockFlower$EnumFlowerType var1) {
      return var1.zb() == this.aYO;
   }
}
