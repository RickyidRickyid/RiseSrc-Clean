package net.minecraft.client.resources.model;

import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ao;

public interface IBakedModel {
   List<BakedQuad> p(ao var1);

   List<BakedQuad> QW();

   boolean Nd();

   boolean Ne();

   boolean QX();

   TextureAtlasSprite QY();

   ItemCameraTransforms QZ();
}
