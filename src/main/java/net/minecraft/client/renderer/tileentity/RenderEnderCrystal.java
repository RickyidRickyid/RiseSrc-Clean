package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.d;
import net.minecraft.client.model.p;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.item.c;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;

public class RenderEnderCrystal extends Render<c> {
   private static final ResourceLocation cdE = new ResourceLocation("textures/entity/endercrystal/endercrystal.png");
   private final d cdF = new p(0.0F, true);

   public RenderEnderCrystal(RenderManager var1) {
      super(var1);
      this.bXK = 0.5F;
   }

   public void a(c var1, double var2, double var4, double var6, float var8, float var9) {
      float var10 = (float)var1.cFw + var9;
      GlStateManager.KH();
      GlStateManager.j((float)var2, (float)var4, (float)var6);
      this.a(cdE);
      float var11 = bt.bx(var10 * 0.2F) / 2.0F + 0.5F;
      var11 = var11 * var11 + var11;
      this.cdF.a(var1, 0.0F, var10 * 3.0F, var11 * 0.2F, 0.0F, 0.0F, 0.0625F);
      GlStateManager.KI();
      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation a(c var1) {
      return cdE;
   }
}
