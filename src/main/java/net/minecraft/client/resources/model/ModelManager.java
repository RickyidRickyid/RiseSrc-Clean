package net.minecraft.client.resources.model;

import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.util.bf;

public class ModelManager implements IResourceManagerReloadListener {
   private bf<ModelResourceLocation, IBakedModel> ciL;
   private final TextureMap ciM;
   private final BlockModelShapes ciN;
   private IBakedModel ciO;

   public ModelManager(TextureMap var1) {
      this.ciM = var1;
      this.ciN = new BlockModelShapes(this);
   }

   @Override
   public void a(IResourceManager var1) {
      ModelBakery var2 = new ModelBakery(var1, this.ciM, this.ciN);
      this.ciL = var2.Ra();
      this.ciO = this.ciL.w(ModelBakery.cip);
      this.ciN.JI();
   }

   public IBakedModel a(ModelResourceLocation var1) {
      if (var1 == null) {
         return this.ciO;
      } else {
         IBakedModel var2 = this.ciL.w(var1);
         return var2 == null ? this.ciO : var2;
      }
   }

   public IBakedModel Rm() {
      return this.ciO;
   }

   public TextureMap Rn() {
      return this.ciM;
   }

   public BlockModelShapes JK() {
      return this.ciN;
   }
}
