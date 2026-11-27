package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.util.ap;

public abstract class BlockRotatedPillar extends Block {
   public static final PropertyEnum<ap> bdy = PropertyEnum.c("axis", ap.class);

   protected BlockRotatedPillar(Material var1) {
      super(var1, var1.Aw());
   }

   protected BlockRotatedPillar(Material var1, MapColor var2) {
      super(var1, var2);
   }
}
