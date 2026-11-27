package net.minecraft.client.renderer;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.SimpleBakedModel$Builder;
import net.minecraft.client.resources.model.WeightedBakedModel;
import net.minecraft.client.settings.a;
import net.minecraft.crash.i;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.util.cl;
import net.minecraft.world.ap;
import net.minecraft.world.l;

public class BlockRendererDispatcher implements IResourceManagerReloadListener {
   private final BlockModelShapes bLV;
   private final a bLW;
   private final BlockModelRenderer bLX = new BlockModelRenderer();
   private final ChestRenderer bLY = new ChestRenderer();
   private final BlockFluidRenderer bLZ = new BlockFluidRenderer();

   public BlockRendererDispatcher(BlockModelShapes var1, a var2) {
      this.bLV = var1;
      this.bLW = var2;
   }

   public BlockModelShapes JK() {
      return this.bLV;
   }

   public void a(IBlockState var1, b var2, TextureAtlasSprite var3, l var4) {
      Block var5 = var1.dg();
      int var6 = var5.xT();
      if (var6 == 3) {
         var1 = var5.a(var1, var4, var2);
         IBakedModel var7 = this.bLV.B(var1);
         IBakedModel var8 = new SimpleBakedModel$Builder(var7, var3).Rr();
         this.bLX.a(var4, var8, var1, var2, Tessellator.LU().LV());
      }
   }

   public boolean a(IBlockState var1, b var2, l var3, WorldRenderer var4) {
      try {
         int var5 = var1.dg().xT();
         if (var5 == -1) {
            return false;
         } else {
            switch (var5) {
               case 1:
                  return this.bLZ.a(var3, var1, var2, var4);
               case 2:
                  return false;
               case 3:
                  IBakedModel var9 = this.b(var1, var3, var2);
                  return this.bLX.a(var3, var9, var1, var2, var4);
               default:
                  return false;
            }
         }
      } catch (Throwable var8) {
         net.minecraft.crash.a var6 = net.minecraft.crash.a.a(var8, "Tesselating block in world");
         i var7 = var6.eb("Block being tesselated");
         i.a(var7, var2, var1.dg(), var1.dg().c(var1));
         throw new cl(var6);
      }
   }

   public BlockModelRenderer JL() {
      return this.bLX;
   }

   private IBakedModel a(IBlockState var1, b var2) {
      IBakedModel var3 = this.bLV.B(var1);
      if (var2 != null && this.bLW.ckg && var3 instanceof WeightedBakedModel) {
         var3 = ((WeightedBakedModel)var3).u(bt.g(var2));
      }

      return var3;
   }

   public IBakedModel b(IBlockState var1, l var2, b var3) {
      Block var4 = var1.dg();
      if (var2.agZ() != ap.dHY) {
         try {
            var1 = var4.a(var1, var2, var3);
         } catch (Exception var6) {
         }
      }

      IBakedModel var5 = this.bLV.B(var1);
      if (var3 != null && this.bLW.ckg && var5 instanceof WeightedBakedModel) {
         var5 = ((WeightedBakedModel)var5).u(bt.g(var3));
      }

      return var5;
   }

   public void a(IBlockState var1, float var2) {
      int var3 = var1.dg().xT();
      if (var3 != -1) {
         switch (var3) {
            case 1:
            default:
               break;
            case 2:
               this.bLY.a(var1.dg(), var2);
               break;
            case 3:
               IBakedModel var4 = this.a(var1, null);
               this.bLX.a(var4, var1, var2, true);
         }
      }
   }

   public boolean f(Block var1, int var2) {
      if (var1 == null) {
         return false;
      } else {
         int var3 = var1.xT();
         return var3 != 3 && var3 == 2;
      }
   }

   @Override
   public void a(IResourceManager var1) {
      this.bLZ.JA();
   }
}
