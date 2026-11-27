package net.minecraft.client.renderer.entity.layers;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.d;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderEnderman;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.monster.e;

public class LayerHeldBlock implements LayerRenderer<e> {
   private final RenderEnderman cbd;

   public LayerHeldBlock(RenderEnderman var1) {
      this.cbd = var1;
   }

   public void a(e var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      IBlockState var9 = var1.ZT();
      if (var9.dg().xO() != Material.bhM) {
         BlockRendererDispatcher var10 = d.BL().Cq();
         GlStateManager.KE();
         GlStateManager.KH();
         GlStateManager.j(0.0F, 0.6875F, -0.75F);
         GlStateManager.d(20.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.d(45.0F, 0.0F, 1.0F, 0.0F);
         GlStateManager.j(0.25F, 0.1875F, 0.25F);
         float var11 = 0.5F;
         GlStateManager.i(-0.5F, -0.5F, 0.5F);
         int var12 = var1.af(var4);
         int var13 = var12 % 65536;
         int var14 = var12 / 65536;
         OpenGlHelper.a(OpenGlHelper.bQh, (float)var13 / 1.0F, (float)var14 / 1.0F);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         this.cbd.a(TextureMap.cdc);
         var10.a(var9, 1.0F);
         GlStateManager.KI();
         GlStateManager.KF();
      }
   }

   @Override
   public boolean Ot() {
      return false;
   }
}
