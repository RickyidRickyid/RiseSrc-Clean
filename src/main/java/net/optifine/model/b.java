package net.optifine.model;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block$EnumOffsetType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.BlockPartRotation;
import net.minecraft.client.renderer.block.model.BreakingFour;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import org.lwjgl.util.vector.Vector3f;

public class b {
   private static final float eoG = 1.0E-6F;

   public static IBakedModel Q(String var0, int var1) {
      TextureAtlasSprite var2 = net.minecraft.src.a.BL().Cg().dt(var0);
      return b(var2, var1);
   }

   public static IBakedModel b(TextureAtlasSprite var0, int var1) {
      ArrayList var2 = new ArrayList();
      ao[] var3 = ao.dzT;
      ArrayList var4 = new ArrayList();

      for (int var5 = 0; var5 < var3.length; var5++) {
         ao var6 = var3[var5];
         ArrayList var7 = new ArrayList();
         var7.add(a(var6, var0, var1));
         var4.add(var7);
      }

      return new SimpleBakedModel(var2, var4, true, true, var0, ItemCameraTransforms.bUt);
   }

   public static IBakedModel a(IBakedModel var0, IBakedModel var1) {
      ArrayList var2 = new ArrayList();
      var2.addAll(var0.QW());
      var2.addAll(var1.QW());
      ao[] var3 = ao.dzT;
      ArrayList var4 = new ArrayList();

      for (int var5 = 0; var5 < var3.length; var5++) {
         ao var6 = var3[var5];
         ArrayList var7 = new ArrayList();
         var7.addAll(var0.p(var6));
         var7.addAll(var1.p(var6));
         var4.add(var7);
      }

      boolean var10 = var0.Nd();
      boolean var11 = var0.QX();
      TextureAtlasSprite var12 = var0.QY();
      ItemCameraTransforms var8 = var0.QZ();
      return new SimpleBakedModel(var2, var4, var10, var11, var12, var8);
   }

   public static BakedQuad a(ao var0, TextureAtlasSprite var1, int var2) {
      Vector3f var3 = new Vector3f(0.0F, 0.0F, 0.0F);
      Vector3f var4 = new Vector3f(16.0F, 16.0F, 16.0F);
      BlockFaceUV var5 = new BlockFaceUV(new float[]{0.0F, 0.0F, 16.0F, 16.0F}, 0);
      BlockPartFace var6 = new BlockPartFace(var0, var2, "#" + var0.getName(), var5);
      ModelRotation var7 = ModelRotation.ciQ;
      Object var8 = null;
      boolean var9 = false;
      boolean var10 = true;
      FaceBakery var11 = new FaceBakery();
      return var11.a(var3, var4, var6, var1, var0, var7, (BlockPartRotation)var8, false, true);
   }

   public static IBakedModel f(String var0, String var1, String var2) {
      TextureMap var3 = net.minecraft.src.a.BL().Cg();
      TextureAtlasSprite var4 = var3.dw(var1);
      TextureAtlasSprite var5 = var3.dw(var2);
      return a(var0, var4, var5);
   }

   public static IBakedModel a(String var0, TextureAtlasSprite var1, TextureAtlasSprite var2) {
      if (var1 != null && var2 != null) {
         ModelManager var3 = net.minecraft.src.a.JH();
         if (var3 == null) {
            return null;
         } else {
            ModelResourceLocation var4 = new ModelResourceLocation(var0, "normal");
            IBakedModel var5 = var3.a(var4);
            if (var5 != null && var5 != var3.Rm()) {
               IBakedModel var6 = e.f(var5);
               ao[] var7 = ao.dzT;

               for (int var8 = 0; var8 < var7.length; var8++) {
                  ao var9 = var7[var8];
                  List var10 = var6.p(var9);
                  a(var10, var1, var2);
               }

               List var11 = var6.QW();
               a(var11, var1, var2);
               return var6;
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   private static void a(List<BakedQuad> var0, TextureAtlasSprite var1, TextureAtlasSprite var2) {
      ArrayList var3 = new ArrayList();

      for (Object var5 : var0) {
         if (((BakedQuad)var5).MA() == var1) {
            var5 = new BreakingFour((BakedQuad)var5, var2);
         }

         var3.add(var5);
      }

      var0.clear();
      var0.addAll(var3);
   }

   public static void a(Vector3f var0) {
      var0.setX(cg(var0.getX()));
      var0.setY(cg(var0.getY()));
      var0.setZ(cg(var0.getZ()));
   }

   private static float cg(float var0) {
      return var0 > -1.0E-6F && var0 < 1.0E-6F ? 0.0F : (var0 > 0.999999F && var0 < 1.000001F ? 1.0F : var0);
   }

   public static AxisAlignedBB a(AxisAlignedBB var0, Block$EnumOffsetType var1, net.minecraft.util.b var2) {
      int var3 = var2.xf();
      int var4 = var2.xj();
      long var5 = (long)(var3 * 3129871) ^ (long)var4 * 116129781L;
      var5 = var5 * var5 * 42317861L + var5 * 11L;
      double var7 = ((double)((float)(var5 >> 16 & 15L) / 15.0F) - 0.5) * 0.5;
      double var9 = ((double)((float)(var5 >> 24 & 15L) / 15.0F) - 0.5) * 0.5;
      double var11 = 0.0;
      if (var1 == Block$EnumOffsetType.aWj) {
         var11 = ((double)((float)(var5 >> 20 & 15L) / 15.0F) - 1.0) * 0.2;
      }

      return var0.ag(var7, var11, var9);
   }
}
