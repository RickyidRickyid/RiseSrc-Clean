package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.a;

public class BlockPackedIce extends Block {
   public BlockPackedIce() {
      super(Material.bij);
      this.aWd = 0.98F;
      this.a(a.csV);
   }

   @Override
   public int a(Random var1) {
      return 0;
   }
}
