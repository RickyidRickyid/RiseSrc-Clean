package net.minecraft.item;

import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;

public class bw extends cq {
   private static final Set<Block> daa = Sets.newHashSet(
      new Block[]{
         Blocks.cRK,
         Blocks.cOI,
         Blocks.cOw,
         Blocks.cOW,
         Blocks.cPz,
         Blocks.cPy,
         Blocks.cPl,
         Blocks.cOV,
         Blocks.cPj,
         Blocks.cOG,
         Blocks.cQa,
         Blocks.cPk,
         Blocks.cOH,
         Blocks.cOQ,
         Blocks.cOP,
         Blocks.cPV,
         Blocks.cPq,
         Blocks.cQn,
         Blocks.cRT,
         Blocks.cPN,
         Blocks.cPU,
         Blocks.cOS,
         Blocks.cSe,
         Blocks.cOt,
         Blocks.cPm
      }
   );

   protected bw(v var1) {
      super(2.0F, var1, daa);
   }

   @Override
   public boolean F(Block var1) {
      return var1 == Blocks.cPr
         ? this.daF.aev() == 3
         : (
            var1 == Blocks.cPz || var1 == Blocks.cPy
               ? this.daF.aev() >= 2
               : (
                  var1 == Blocks.cRh || var1 == Blocks.cRl
                     ? this.daF.aev() >= 2
                     : (
                        var1 == Blocks.cPj || var1 == Blocks.cOG
                           ? this.daF.aev() >= 2
                           : (
                              var1 == Blocks.cPk || var1 == Blocks.cOH
                                 ? this.daF.aev() >= 1
                                 : (
                                    var1 == Blocks.cOQ || var1 == Blocks.cOP
                                       ? this.daF.aev() >= 1
                                       : (
                                          var1 != Blocks.cPU && var1 != Blocks.cPV
                                             ? var1.xO() == Material.bhQ || var1.xO() == Material.bhR || var1.xO() == Material.bhS
                                             : this.daF.aev() >= 2
                                       )
                                 )
                           )
                     )
               )
         );
   }

   @Override
   public float a(ItemStack var1, Block var2) {
      return var2.xO() != Material.bhR && var2.xO() != Material.bhS && var2.xO() != Material.bhQ ? super.a(var1, var2) : this.cYQ;
   }
}
