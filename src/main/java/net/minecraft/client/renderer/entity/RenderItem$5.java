package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.item.by;

class RenderItem$5 implements ItemMeshDefinition {
   RenderItem$5(RenderItem var1) {
   }

   @Override
   public ModelResourceLocation L(ItemStack var1) {
      return by.gb(var1.yP()) ? new ModelResourceLocation("bottle_splash", "inventory") : new ModelResourceLocation("bottle_drinkable", "inventory");
   }
}
