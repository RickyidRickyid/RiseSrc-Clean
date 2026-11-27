package net.minecraft.item;

import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

public class cn extends cq {
   private static final Set<Block> dan = Sets.newHashSet(
      new Block[]{Blocks.cQd, Blocks.cOv, Blocks.cPC, Blocks.cOu, Blocks.cOF, Blocks.cQO, Blocks.cOE, Blocks.cQb, Blocks.cPZ, Blocks.cQo}
   );

   public cn(v var1) {
      super(1.0F, var1, dan);
   }

   @Override
   public boolean F(Block var1) {
      return var1 == Blocks.cPZ || var1 == Blocks.cQb;
   }
}
