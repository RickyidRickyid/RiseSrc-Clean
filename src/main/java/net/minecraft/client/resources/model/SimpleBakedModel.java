package net.minecraft.client.resources.model;

import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ao;

public class SimpleBakedModel implements IBakedModel {
   protected final List<BakedQuad> cjm;
   protected final List<List<BakedQuad>> cjn;
   protected final boolean cjo;
   protected final boolean cjp;
   protected final TextureAtlasSprite cjq;
   protected final ItemCameraTransforms cjr;

   public SimpleBakedModel(List<BakedQuad> var1, List<List<BakedQuad>> var2, boolean var3, boolean var4, TextureAtlasSprite var5, ItemCameraTransforms var6) {
      this.cjm = var1;
      this.cjn = var2;
      this.cjo = var3;
      this.cjp = var4;
      this.cjq = var5;
      this.cjr = var6;
   }

   @Override
   public List<BakedQuad> p(ao var1) {
      return this.cjn.get(var1.ordinal());
   }

   @Override
   public List<BakedQuad> QW() {
      return this.cjm;
   }

   @Override
   public boolean Nd() {
      return this.cjo;
   }

   @Override
   public boolean Ne() {
      return this.cjp;
   }

   @Override
   public boolean QX() {
      return false;
   }

   @Override
   public TextureAtlasSprite QY() {
      return this.cjq;
   }

   @Override
   public ItemCameraTransforms QZ() {
      return this.cjr;
   }
}
