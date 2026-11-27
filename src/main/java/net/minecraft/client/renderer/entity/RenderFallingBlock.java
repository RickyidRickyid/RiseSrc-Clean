package net.minecraft.client.renderer.entity;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.d;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.entity.item.g;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class RenderFallingBlock extends Render<g> {
   public RenderFallingBlock(RenderManager var1) {
      super(var1);
      this.bXK = 0.5F;
   }

   public void a(g var1, double var2, double var4, double var6, float var8, float var9) {
      if (var1.YT() != null) {
         this.a(TextureMap.cdc);
         IBlockState var10 = var1.YT();
         Block var11 = var10.dg();
         b var12 = new b(var1);
         World var13 = var1.YS();
         if (var10 != var13.L(var12) && var11.xT() != -1 && var11.xT() == 3) {
            GlStateManager.KH();
            GlStateManager.j((float)var2, (float)var4, (float)var6);
            GlStateManager.Km();
            Tessellator var14 = Tessellator.LU();
            WorldRenderer var15 = var14.LV();
            var15.a(7, DefaultVertexFormats.ceT);
            int var16 = var12.xf();
            int var17 = var12.xg();
            int var18 = var12.xj();
            var15.I((double)((float)(-var16) - 0.5F), (double)(-var17), (double)((float)(-var18) - 0.5F));
            BlockRendererDispatcher var19 = d.BL().Cq();
            IBakedModel var20 = var19.b(var10, var13, null);
            var19.JL().a(var13, var20, var10, var12, var15, false);
            var15.I(0.0, 0.0, 0.0);
            var14.qu();
            GlStateManager.Kl();
            GlStateManager.KI();
            super.a(var1, var2, var4, var6, var8, var9);
         }
      }
   }

   protected ResourceLocation b(g var1) {
      return TextureMap.cdc;
   }
}
