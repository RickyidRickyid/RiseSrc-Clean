package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.entity.RenderSnowMan;
import net.minecraft.entity.monster.ao;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;

public class LayerSnowmanHead implements LayerRenderer<ao> {
   private final RenderSnowMan cbt;

   public LayerSnowmanHead(RenderSnowMan var1) {
      this.cbt = var1;
   }

   public void a(ao var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!var1.isInvisible()) {
         GlStateManager.KH();
         this.cbt.On().bCE.ac(0.0625F);
         float var9 = 0.625F;
         GlStateManager.j(0.0F, -0.34375F, 0.0F);
         GlStateManager.d(180.0F, 0.0F, 1.0F, 0.0F);
         GlStateManager.i(0.625F, -0.625F, -0.625F);
         d.BL().Ct().a(var1, new ItemStack(Blocks.cQm, 1), ItemCameraTransforms$TransformType.bUM);
         GlStateManager.KI();
      }
   }

   @Override
   public boolean Ot() {
      return true;
   }
}
