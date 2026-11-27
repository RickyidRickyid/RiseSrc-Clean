package net.minecraft.client.resources.model;

import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ao;
import net.minecraft.util.de;

public class WeightedBakedModel implements IBakedModel {
   private final int cjy;
   private final List<WeightedBakedModel$MyWeighedRandomItem> cjz;
   private final IBakedModel cjA;

   public WeightedBakedModel(List<WeightedBakedModel$MyWeighedRandomItem> var1) {
      this.cjz = var1;
      this.cjy = de.f(var1);
      this.cjA = ((WeightedBakedModel$MyWeighedRandomItem)var1.get(0)).cjC;
   }

   @Override
   public List<BakedQuad> p(ao var1) {
      return this.cjA.p(var1);
   }

   @Override
   public List<BakedQuad> QW() {
      return this.cjA.QW();
   }

   @Override
   public boolean Nd() {
      return this.cjA.Nd();
   }

   @Override
   public boolean Ne() {
      return this.cjA.Ne();
   }

   @Override
   public boolean QX() {
      return this.cjA.QX();
   }

   @Override
   public TextureAtlasSprite QY() {
      return this.cjA.QY();
   }

   @Override
   public ItemCameraTransforms QZ() {
      return this.cjA.QZ();
   }

   public IBakedModel u(long var1) {
      return de.a(this.cjz, Math.abs((int)var1 >> 16) % this.cjy).cjC;
   }
}
