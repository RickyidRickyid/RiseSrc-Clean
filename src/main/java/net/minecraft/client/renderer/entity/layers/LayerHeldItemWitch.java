package net.minecraft.client.renderer.entity.layers;

import net.minecraft.block.Block;
import net.minecraft.client.d;
import net.minecraft.client.model.as;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.entity.RenderWitch;
import net.minecraft.entity.monster.at;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;

public class LayerHeldItemWitch implements LayerRenderer<at> {
   private final RenderWitch cbf;

   public LayerHeldItemWitch(RenderWitch var1) {
      this.cbf = var1;
   }

   public void a(at var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      ItemStack var9 = var1.VW();
      if (var9 != null) {
         GlStateManager.k(1.0F, 1.0F, 1.0F);
         GlStateManager.KH();
         if (this.cbf.NW().bBN) {
            GlStateManager.j(0.0F, 0.625F, 0.0F);
            GlStateManager.d(-20.0F, -1.0F, 0.0F, 0.0F);
            float var10 = 0.5F;
            GlStateManager.i(0.5F, 0.5F, 0.5F);
         }

         ((as)this.cbf.NW()).bGj.ac(0.0625F);
         GlStateManager.j(-0.0625F, 0.53125F, 0.21875F);
         Item var13 = var9.bP();
         d var11 = d.BL();
         if (var13 instanceof af && var11.Cq().f(Block.f(var13), var9.yP())) {
            GlStateManager.j(0.0F, 0.0625F, -0.25F);
            GlStateManager.d(30.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.d(-5.0F, 0.0F, 1.0F, 0.0F);
            float var16 = 0.375F;
            GlStateManager.i(0.375F, -0.375F, 0.375F);
         } else if (var13 == Items.cSz) {
            GlStateManager.j(0.0F, 0.125F, -0.125F);
            GlStateManager.d(-45.0F, 0.0F, 1.0F, 0.0F);
            float var12 = 0.625F;
            GlStateManager.i(0.625F, -0.625F, 0.625F);
            GlStateManager.d(-100.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.d(-20.0F, 0.0F, 1.0F, 0.0F);
         } else if (var13.aei()) {
            if (var13.aej()) {
               GlStateManager.d(180.0F, 0.0F, 0.0F, 1.0F);
               GlStateManager.j(0.0F, -0.0625F, 0.0F);
            }

            this.cbf.Od();
            GlStateManager.j(0.0625F, -0.125F, 0.0F);
            float var14 = 0.625F;
            GlStateManager.i(0.625F, -0.625F, 0.625F);
            GlStateManager.d(0.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.d(0.0F, 0.0F, 1.0F, 0.0F);
         } else {
            GlStateManager.j(0.1875F, 0.1875F, 0.0F);
            float var15 = 0.875F;
            GlStateManager.i(0.875F, 0.875F, 0.875F);
            GlStateManager.d(-20.0F, 0.0F, 0.0F, 1.0F);
            GlStateManager.d(-60.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.d(-30.0F, 0.0F, 0.0F, 1.0F);
         }

         GlStateManager.d(-15.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.d(40.0F, 0.0F, 0.0F, 1.0F);
         var11.Ct().a(var1, var9, ItemCameraTransforms$TransformType.bUK);
         GlStateManager.KI();
      }
   }

   @Override
   public boolean Ot() {
      return false;
   }
}
