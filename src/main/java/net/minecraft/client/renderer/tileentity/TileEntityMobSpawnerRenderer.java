package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.d;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.ab;
import net.minecraft.tileentity.b;

public class TileEntityMobSpawnerRenderer extends TileEntitySpecialRenderer<ab> {
   public void a(ab var1, double var2, double var4, double var6, float var8, int var9) {
      GlStateManager.KH();
      GlStateManager.j((float)var2 + 0.5F, (float)var4, (float)var6 + 0.5F);
      a(var1.aru(), var2, var4, var6, var8);
      GlStateManager.KI();
   }

   public void b(ab var1, double var2, double var4, double var6, float var8, int var9) {
   }

   public static void a(b var0, double var1, double var3, double var5, float var7) {
      Entity var8 = var0.m(var0.XV());
      if (var8 != null) {
         float var9 = 0.4375F;
         GlStateManager.j(0.0F, 0.4F, 0.0F);
         GlStateManager.d((float)(var0.aqy() + (var0.aqx() - var0.aqy()) * (double)var7) * 10.0F, 0.0F, 1.0F, 0.0F);
         GlStateManager.d(-30.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.j(0.0F, -0.4F, 0.0F);
         GlStateManager.i(0.4375F, 0.4375F, 0.4375F);
         var8.b(var1, var3, var5, 0.0F, 0.0F);
         d.BL().Cr().e(var8, 0.0, 0.0, 0.0, 0.0F, var7);
      }
   }
}
