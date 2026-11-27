package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerWolfCollar;
import net.minecraft.entity.passive.ai;
import net.minecraft.util.ResourceLocation;

public class RenderWolf extends RenderLiving<ai> {
   private static final ResourceLocation bZX = new ResourceLocation("textures/entity/wolf/wolf.png");
   private static final ResourceLocation bZY = new ResourceLocation("textures/entity/wolf/wolf_tame.png");
   private static final ResourceLocation bZZ = new ResourceLocation("textures/entity/wolf/wolf_angry.png");

   public RenderWolf(RenderManager var1, d var2, float var3) {
      super(var1, var2, var3);
      this.a(new LayerWolfCollar(this));
   }

   protected float a(ai var1, float var2) {
      return var1.aco();
   }

   public void a(ai var1, double var2, double var4, double var6, float var8, float var9) {
      if (var1.acn()) {
         float var10 = var1.ag(var9) * var1.bq(var9);
         GlStateManager.k(var10, var10, var10);
      }

      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected ResourceLocation a(ai var1) {
      return var1.abX() ? bZY : (var1.aar() ? bZZ : bZX);
   }
}
