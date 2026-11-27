package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.util.ar;

public abstract class BlockDirectional extends Block {
   public static final PropertyDirection aWZ = PropertyDirection.a("facing", ar.dAj);

   protected BlockDirectional(Material var1) {
      super(var1);
   }

   protected BlockDirectional(Material var1, MapColor var2) {
      super(var1, var2);
   }
}
