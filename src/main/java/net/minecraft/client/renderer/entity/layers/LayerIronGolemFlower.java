package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.d;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderIronGolem;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.monster.w;
import net.minecraft.init.Blocks;

public class LayerIronGolemFlower implements LayerRenderer<w> {
   private final RenderIronGolem cbg;

   public LayerIronGolemFlower(RenderIronGolem var1) {
      this.cbg = var1;
   }

   public void a(w var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (var1.aag() != 0) {
         BlockRendererDispatcher var9 = d.BL().Cq();
         GlStateManager.KE();
         GlStateManager.KH();
         GlStateManager.d(5.0F + 180.0F * ((net.minecraft.client.model.w)this.cbg.NW()).bEh.bFd / (float) Math.PI, 1.0F, 0.0F, 0.0F);
         GlStateManager.d(90.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.j(-0.9375F, -0.625F, -0.9375F);
         float var10 = 0.5F;
         GlStateManager.i(0.5F, -0.5F, 0.5F);
         int var11 = var1.af(var4);
         int var12 = var11 % 65536;
         int var13 = var11 / 65536;
         OpenGlHelper.a(OpenGlHelper.bQh, (float)var12 / 1.0F, (float)var13 / 1.0F);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         this.cbg.a(TextureMap.cdc);
         var9.a(Blocks.cPg.yz(), 1.0F);
         GlStateManager.KI();
         GlStateManager.KF();
      }
   }

   @Override
   public boolean Ot() {
      return false;
   }
}
