package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.e;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.passive.c;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;

public class RenderBat extends RenderLiving<c> {
   private static final ResourceLocation bXP = new ResourceLocation("textures/entity/bat.png");

   public RenderBat(RenderManager var1) {
      super(var1, new e(), 0.25F);
   }

   protected ResourceLocation a(c var1) {
      return bXP;
   }

   protected void a(c var1, float var2) {
      GlStateManager.i(0.35F, 0.35F, 0.35F);
   }

   protected void a(c var1, float var2, float var3, float var4) {
      if (!var1.aaH()) {
         GlStateManager.j(0.0F, bt.bB(var2 * 0.3F) * 0.1F, 0.0F);
      } else {
         GlStateManager.j(0.0F, -0.1F, 0.0F);
      }

      super.b(var1, var2, var3, var4);
   }
}
