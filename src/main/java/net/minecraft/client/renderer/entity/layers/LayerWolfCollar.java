package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderWolf;
import net.minecraft.entity.passive.ai;
import net.minecraft.entity.passive.u;
import net.minecraft.item.b;
import net.minecraft.src.a;
import net.minecraft.util.ResourceLocation;
import net.optifine.s;

public class LayerWolfCollar implements LayerRenderer<ai> {
   private static final ResourceLocation cbz = new ResourceLocation("textures/entity/wolf/wolf_collar.png");
   private final RenderWolf cbA;

   public LayerWolfCollar(RenderWolf var1) {
      this.cbA = var1;
   }

   public void a(ai var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (var1.abX() && !var1.isInvisible()) {
         this.cbA.a(cbz);
         b var9 = b.fS(var1.acp().yP());
         float[] var10 = u.a(var9);
         if (a.api()) {
            var10 = s.a(var9, var10);
         }

         GlStateManager.k(var10[0], var10[1], var10[2]);
         this.cbA.NW().a(var1, var2, var3, var5, var6, var7, var8);
      }
   }

   @Override
   public boolean Ot() {
      return true;
   }
}
