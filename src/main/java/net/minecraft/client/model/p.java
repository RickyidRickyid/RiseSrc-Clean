package net.minecraft.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;

public class p extends d {
   private final ag bDd;
   private final ag bDe = new ag(this, "glass");
   private ag bDf;

   public p(float var1, boolean var2) {
      this.bDe.E(0, 0).a(-4.0F, -4.0F, -4.0F, 8, 8, 8);
      this.bDd = new ag(this, "cube");
      this.bDd.E(32, 0).a(-4.0F, -4.0F, -4.0F, 8, 8, 8);
      if (var2) {
         this.bDf = new ag(this, "base");
         this.bDf.E(0, 16).a(-6.0F, 0.0F, -6.0F, 12, 4, 12);
      }
   }

   @Override
   public void a(Entity var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      GlStateManager.KH();
      GlStateManager.i(2.0F, 2.0F, 2.0F);
      GlStateManager.j(0.0F, -0.5F, 0.0F);
      if (this.bDf != null) {
         this.bDf.aa(var7);
      }

      GlStateManager.d(var3, 0.0F, 1.0F, 0.0F);
      GlStateManager.j(0.0F, 0.8F + var4, 0.0F);
      GlStateManager.d(60.0F, 0.7071F, 0.0F, 0.7071F);
      this.bDe.aa(var7);
      float var8 = 0.875F;
      GlStateManager.i(0.875F, 0.875F, 0.875F);
      GlStateManager.d(60.0F, 0.7071F, 0.0F, 0.7071F);
      GlStateManager.d(var3, 0.0F, 1.0F, 0.0F);
      this.bDe.aa(var7);
      GlStateManager.i(0.875F, 0.875F, 0.875F);
      GlStateManager.d(60.0F, 0.7071F, 0.0F, 0.7071F);
      GlStateManager.d(var3, 0.0F, 1.0F, 0.0F);
      this.bDd.aa(var7);
      GlStateManager.KI();
   }
}
