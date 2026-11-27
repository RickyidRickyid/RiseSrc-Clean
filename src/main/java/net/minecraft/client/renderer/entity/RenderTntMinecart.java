package net.minecraft.client.renderer.entity;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.d;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.item.s;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;

public class RenderTntMinecart extends RenderMinecart<s> {
   public RenderTntMinecart(RenderManager var1) {
      super(var1);
   }

   protected void a(s var1, float var2, IBlockState var3) {
      int var4 = var1.ZE();
      if (var4 > -1 && (float)var4 - var2 + 1.0F < 10.0F) {
         float var5 = 1.0F - ((float)var4 - var2 + 1.0F) / 10.0F;
         var5 = bt.I(var5, 0.0F, 1.0F);
         var5 *= var5;
         var5 *= var5;
         float var6 = 1.0F + var5 * 0.3F;
         GlStateManager.i(var6, var6, var6);
      }

      super.a(var1, var2, var3);
      if (var4 > -1 && var4 / 5 % 2 == 0) {
         BlockRendererDispatcher var10 = d.BL().Cq();
         GlStateManager.KA();
         GlStateManager.Km();
         GlStateManager.uk();
         GlStateManager.R(770, 772);
         GlStateManager.e(1.0F, 1.0F, 1.0F, (1.0F - ((float)var4 - var2 + 1.0F) / 100.0F) * 0.8F);
         GlStateManager.KH();
         var10.a(Blocks.cPo.yz(), 1.0F);
         GlStateManager.KI();
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.ul();
         GlStateManager.Kl();
         GlStateManager.Kz();
      }
   }
}
