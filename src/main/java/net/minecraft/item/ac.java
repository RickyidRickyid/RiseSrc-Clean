package net.minecraft.item;

import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;

public class ac extends cq {
   private static final Set<Block> cZl = Sets.newHashSet(
      new Block[]{Blocks.cOx, Blocks.cPp, Blocks.cOJ, Blocks.cOK, Blocks.cPw, Blocks.cQm, Blocks.cQr, Blocks.cQC, Blocks.cPM}
   );

   protected ac(v var1) {
      super(3.0F, var1, cZl);
   }

   @Override
   public float a(ItemStack var1, Block var2) {
      return var2.xO() != Material.bhP && var2.xO() != Material.bhW && var2.xO() != Material.bhX ? super.a(var1, var2) : this.cYQ;
   }
}
