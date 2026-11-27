package net.minecraft.client.resources.model;

import java.util.Set;
import net.minecraft.client.renderer.texture.IIconCreator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;

class ModelBakery$2 implements IIconCreator {
   ModelBakery$2(ModelBakery var1, Set var2) {
      this.ciK = var1;
      this.ciJ = var2;
   }

   @Override
   public void a(TextureMap var1) {
      for (ResourceLocation var3 : this.ciJ) {
         TextureAtlasSprite var4 = var1.n(var3);
         this.ciK.cit.put(var3, var4);
      }
   }
}
