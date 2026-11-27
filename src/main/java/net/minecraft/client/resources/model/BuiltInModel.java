package net.minecraft.client.resources.model;

import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ao;

public class BuiltInModel implements IBakedModel {
   private final ItemCameraTransforms cim;

   public BuiltInModel(ItemCameraTransforms var1) {
      this.cim = var1;
   }

   @Override
   public List<BakedQuad> p(ao var1) {
      return null;
   }

   @Override
   public List<BakedQuad> QW() {
      return null;
   }

   @Override
   public boolean Nd() {
      return false;
   }

   @Override
   public boolean Ne() {
      return true;
   }

   @Override
   public boolean QX() {
      return true;
   }

   @Override
   public TextureAtlasSprite QY() {
      return null;
   }

   @Override
   public ItemCameraTransforms QZ() {
      return this.cim;
   }
}
