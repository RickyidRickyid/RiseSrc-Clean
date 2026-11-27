package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.am;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.projectile.j;
import net.minecraft.util.ResourceLocation;

public class RenderWitherSkull extends Render<j> {
   private static final ResourceLocation cdM = new ResourceLocation("textures/entity/wither/wither_invulnerable.png");
   private static final ResourceLocation cdN = new ResourceLocation("textures/entity/wither/wither.png");
   private final am cdO = new am();

   public RenderWitherSkull(RenderManager var1) {
      super(var1);
   }

   private float q(float var1, float var2, float var3) {
      float var4 = var2 - var1;

      while (var4 < -180.0F) {
         var4 += 360.0F;
      }

      while (var4 >= 180.0F) {
         var4 -= 360.0F;
      }

      return var1 + var3 * var4;
   }

   public void a(j var1, double var2, double var4, double var6, float var8, float var9) {
      GlStateManager.KH();
      GlStateManager.Ku();
      float var10 = this.q(var1.cvh, var1.pn, var9);
      float var11 = var1.cvj + (var1.po - var1.cvj) * var9;
      GlStateManager.j((float)var2, (float)var4, (float)var6);
      float var12 = 0.0625F;
      GlStateManager.KE();
      GlStateManager.i(-1.0F, -1.0F, 1.0F);
      GlStateManager.uf();
      this.O(var1);
      this.cdO.a(var1, 0.0F, 0.0F, 0.0F, var10, var11, 0.0625F);
      GlStateManager.KI();
      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation a(j var1) {
      return var1.isInvulnerable() ? cdM : cdN;
   }
}
