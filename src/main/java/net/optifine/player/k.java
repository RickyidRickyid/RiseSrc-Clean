package net.optifine.player;

import java.util.Map;
import java.util.Set;
import net.minecraft.client.model.ad;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;

public class k implements LayerRenderer {
   private RenderPlayer eqr = null;

   public k(RenderPlayer var1) {
      this.eqr = var1;
   }

   @Override
   public void d(EntityLivingBase var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.c(var1, var8, var4);
   }

   protected void c(EntityLivingBase var1, float var2, float var3) {
      if (net.minecraft.src.a.apl() && var1 instanceof net.minecraft.client.entity.a var4) {
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.KF();
         GlStateManager.Kt();
         ad var5 = this.eqr.Ol();
         g.a(var5, var4, var2, var3);
         GlStateManager.Ku();
      }
   }

   @Override
   public boolean Ot() {
      return false;
   }

   public static void t(Map var0) {
      Set var1 = var0.keySet();
      boolean var2 = false;

      for (Object var4 : var1) {
         if (var0.get(var4) instanceof RenderPlayer var6) {
            var6.a(new k(var6));
            var2 = true;
         }
      }

      if (!var2) {
         net.minecraft.src.a.warn("PlayerItemsLayer not registered");
      }
   }
}
