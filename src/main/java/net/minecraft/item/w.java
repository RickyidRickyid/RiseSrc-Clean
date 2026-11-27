package net.minecraft.item;

import net.minecraft.block.Block;

public class w extends bt {
   public w(Block var1) {
      super(var1, var1, new String[]{"intact", "slightlyDamaged", "veryDamaged"});
   }

   @Override
   public int fV(int var1) {
      return var1 << 2;
   }
}
