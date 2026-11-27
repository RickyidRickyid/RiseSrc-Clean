package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.l;

public class BlockBreakable extends Block {
   private final boolean aWG;

   protected BlockBreakable(Material var1, boolean var2) {
      this(var1, var2, var1.Aw());
   }

   protected BlockBreakable(Material var1, boolean var2, MapColor var3) {
      super(var1, var3);
      this.aWG = var2;
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      IBlockState var4 = var1.L(var2);
      Block var5 = var4.dg();
      if (this == Blocks.cOO || this == Blocks.cRY) {
         if (var1.L(var2.x(var3.ato())) != var4) {
            return true;
         }

         if (var5 == this) {
            return false;
         }
      }

      return (this.aWG || var5 != this) && super.a(var1, var2, var3);
   }
}
