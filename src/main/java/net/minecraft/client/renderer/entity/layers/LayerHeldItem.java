package net.minecraft.client.renderer.entity.layers;

import net.minecraft.block.Block;
import net.minecraft.client.d;
import net.minecraft.client.model.f;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;

public class LayerHeldItem implements LayerRenderer<EntityLivingBase> {
   private final RendererLivingEntity<?> cbe;

   public LayerHeldItem(RendererLivingEntity<?> var1) {
      this.cbe = var1;
   }

   @Override
   public void d(EntityLivingBase var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      ItemStack var9 = var1.VW();
      if (var9 != null) {
         GlStateManager.KH();
         if (this.cbe.NW().bBN) {
            float var10 = 0.5F;
            GlStateManager.j(0.0F, 0.625F, 0.0F);
            GlStateManager.d(-20.0F, -1.0F, 0.0F, 0.0F);
            GlStateManager.i(0.5F, 0.5F, 0.5F);
         }

         ((f)this.cbe.NW()).X(0.0625F);
         GlStateManager.j(-0.0625F, 0.4375F, 0.0625F);
         if (var1 instanceof EntityPlayer && ((EntityPlayer)var1).cLU != null) {
            var9 = new ItemStack(Items.cUl, 0);
         }

         Item var13 = var9.bP();
         d var11 = d.BL();
         if (var13 instanceof af && Block.f(var13).xT() == 2) {
            GlStateManager.j(0.0F, 0.1875F, -0.3125F);
            GlStateManager.d(20.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.d(45.0F, 0.0F, 1.0F, 0.0F);
            float var12 = 0.375F;
            GlStateManager.i(-0.375F, -0.375F, 0.375F);
         }

         if (var1.isSneaking()) {
            GlStateManager.j(0.0F, 0.203125F, 0.0F);
         }

         var11.Ct().a(var1, var9, ItemCameraTransforms$TransformType.bUK);
         GlStateManager.KI();
      }
   }

   @Override
   public boolean Ot() {
      return false;
   }
}
