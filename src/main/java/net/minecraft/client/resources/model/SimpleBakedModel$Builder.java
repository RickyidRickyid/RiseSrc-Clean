package net.minecraft.client.resources.model;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BreakingFour;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ao;

public class SimpleBakedModel$Builder {
   private final List<BakedQuad> cjs = Lists.newArrayList();
   private final List<List<BakedQuad>> cjt = Lists.newArrayListWithCapacity(6);
   private final boolean cju;
   private TextureAtlasSprite cjv;
   private final boolean cjw;
   private final ItemCameraTransforms cjx;

   public SimpleBakedModel$Builder(ModelBlock var1) {
      this(var1.Nd(), var1.Ne(), var1.Ni());
   }

   public SimpleBakedModel$Builder(IBakedModel var1, TextureAtlasSprite var2) {
      this(var1.Nd(), var1.Ne(), var1.QZ());
      this.cjv = var1.QY();

      for (ao var6 : ao.values()) {
         this.a(var1, var2, var6);
      }

      this.a(var1, var2);
   }

   private void a(IBakedModel var1, TextureAtlasSprite var2, ao var3) {
      for (BakedQuad var5 : var1.p(var3)) {
         this.a(var3, new BreakingFour(var5, var2));
      }
   }

   private void a(IBakedModel var1, TextureAtlasSprite var2) {
      for (BakedQuad var4 : var1.QW()) {
         this.a(new BreakingFour(var4, var2));
      }
   }

   private SimpleBakedModel$Builder(boolean var1, boolean var2, ItemCameraTransforms var3) {
      for (ao var7 : ao.values()) {
         this.cjt.add(Lists.newArrayList());
      }

      this.cju = var1;
      this.cjw = var2;
      this.cjx = var3;
   }

   public SimpleBakedModel$Builder a(ao var1, BakedQuad var2) {
      this.cjt.get(var1.ordinal()).add(var2);
      return this;
   }

   public SimpleBakedModel$Builder a(BakedQuad var1) {
      this.cjs.add(var1);
      return this;
   }

   public SimpleBakedModel$Builder i(TextureAtlasSprite var1) {
      this.cjv = var1;
      return this;
   }

   public IBakedModel Rr() {
      if (this.cjv == null) {
         throw new RuntimeException("Missing particle!");
      } else {
         return new SimpleBakedModel(this.cjs, this.cjt, this.cju, this.cjw, this.cjv, this.cjx);
      }
   }
}
