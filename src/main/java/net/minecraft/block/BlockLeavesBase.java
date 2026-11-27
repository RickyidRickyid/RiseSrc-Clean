package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.l;

public class BlockLeavesBase extends Block {
   protected boolean bab;

   protected BlockLeavesBase(Material var1, boolean var2) {
      super(var1);
      this.bab = var2;
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      return (this.bab || var1.L(var2).dg() != this) && super.a(var1, var2, var3);
   }
}
