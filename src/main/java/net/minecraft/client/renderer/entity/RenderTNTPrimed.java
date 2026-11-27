package net.minecraft.client.renderer.entity;

import net.minecraft.client.d;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.item.v;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;

public class RenderTNTPrimed extends Render<v> {
   public RenderTNTPrimed(RenderManager var1) {
      super(var1);
      this.bXK = 0.5F;
   }

   public void a(v var1, double var2, double var4, double var6, float var8, float var9) {
      BlockRendererDispatcher var10 = d.BL().Cq();
      GlStateManager.KH();
      GlStateManager.j((float)var2, (float)var4 + 0.5F, (float)var6);
      if ((float)var1.cHa - var9 + 1.0F < 10.0F) {
         float var11 = 1.0F - ((float)var1.cHa - var9 + 1.0F) / 10.0F;
         var11 = bt.I(var11, 0.0F, 1.0F);
         var11 *= var11;
         var11 *= var11;
         float var12 = 1.0F + var11 * 0.3F;
         GlStateManager.i(var12, var12, var12);
      }

      float var16 = (1.0F - ((float)var1.cHa - var9 + 1.0F) / 100.0F) * 0.8F;
      this.O(var1);
      GlStateManager.j(-0.5F, -0.5F, 0.5F);
      var10.a(Blocks.cPo.yz(), var1.ag(var9));
      GlStateManager.j(0.0F, 0.0F, 1.0F);
      if (var1.cHa / 5 % 2 == 0) {
         GlStateManager.KA();
         GlStateManager.Km();
         GlStateManager.uk();
         GlStateManager.R(770, 772);
         GlStateManager.e(1.0F, 1.0F, 1.0F, var16);
         GlStateManager.l(-3.0F, -3.0F);
         GlStateManager.Kv();
         var10.a(Blocks.cPo.yz(), 1.0F);
         GlStateManager.l(0.0F, 0.0F);
         GlStateManager.Kw();
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.ul();
         GlStateManager.Kl();
         GlStateManager.Kz();
      }

      GlStateManager.KI();
      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation a(v var1) {
      return TextureMap.cdc;
   }
}
