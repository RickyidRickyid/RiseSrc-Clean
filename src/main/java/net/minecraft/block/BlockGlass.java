package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.a;
import net.minecraft.util.av;

public class BlockGlass extends BlockBreakable {
   public BlockGlass(Material var1, boolean var2) {
      super(var1, var2);
      this.a(a.csV);
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public av ya() {
      return av.dBn;
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   protected boolean yk() {
      return true;
   }
}
