package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;

class RenderItem$9 implements ItemMeshDefinition {
   RenderItem$9(RenderItem var1) {
   }

   @Override
   public ModelResourceLocation L(ItemStack var1) {
      return new ModelResourceLocation("filled_map", "inventory");
   }
}
