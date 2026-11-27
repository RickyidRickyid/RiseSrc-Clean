package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.k;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.tileentity.w;
import net.minecraft.util.ResourceLocation;

public class TileEntityEnderChestRenderer extends TileEntitySpecialRenderer<w> {
   private static final ResourceLocation cej = new ResourceLocation("textures/entity/chest/ender.png");
   private final k cek = new k();

   public void a(w var1, double var2, double var4, double var6, float var8, int var9) {
      int var10 = 0;
      if (var1.aqA()) {
         var10 = var1.zS();
      }

      if (var9 >= 0) {
         this.a(ceQ[var9]);
         GlStateManager.cR(5890);
         GlStateManager.KH();
         GlStateManager.i(4.0F, 4.0F, 1.0F);
         GlStateManager.j(0.0625F, 0.0625F, 0.0625F);
         GlStateManager.cR(5888);
      } else {
         this.a(cej);
      }

      GlStateManager.KH();
      GlStateManager.KE();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.j((float)var2, (float)var4 + 1.0F, (float)var6 + 1.0F);
      GlStateManager.i(1.0F, -1.0F, -1.0F);
      GlStateManager.j(0.5F, 0.5F, 0.5F);
      short var11 = 0;
      if (var10 == 2) {
         var11 = 180;
      }

      if (var10 == 3) {
         var11 = 0;
      }

      if (var10 == 4) {
         var11 = 90;
      }

      if (var10 == 5) {
         var11 = -90;
      }

      GlStateManager.d((float)var11, 0.0F, 1.0F, 0.0F);
      GlStateManager.j(-0.5F, -0.5F, -0.5F);
      float var12 = var1.dvT + (var1.dvS - var1.dvT) * var8;
      var12 = 1.0F - var12;
      var12 = 1.0F - var12 * var12 * var12;
      this.cek.bCB.bFd = -(var12 * (float) Math.PI / 2.0F);
      this.cek.HL();
      GlStateManager.KF();
      GlStateManager.KI();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      if (var9 >= 0) {
         GlStateManager.cR(5890);
         GlStateManager.KI();
         GlStateManager.cR(5888);
      }
   }

   public void b(w var1, double var2, double var4, double var6, float var8, int var9) {
   }
}
