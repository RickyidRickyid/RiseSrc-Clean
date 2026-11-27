package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.i;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.tileentity.u;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;

public class TileEntityEnchantmentTableRenderer extends TileEntitySpecialRenderer<u> {
   private static final ResourceLocation ced = new ResourceLocation("textures/entity/enchanting_table_book.png");
   private final i cee = new i();

   public void a(u var1, double var2, double var4, double var6, float var8, int var9) {
      GlStateManager.KH();
      GlStateManager.j((float)var2 + 0.5F, (float)var4 + 0.75F, (float)var6 + 0.5F);
      float var10 = (float)var1.cDd + var8;
      GlStateManager.j(0.0F, 0.1F + bt.bx(var10 * 0.1F) * 0.01F, 0.0F);
      float var11 = var1.dwj - var1.dwk;

      while (var11 >= (float) Math.PI) {
         var11 -= (float) (Math.PI * 2);
      }

      while (var11 < (float) -Math.PI) {
         var11 += (float) (Math.PI * 2);
      }

      float var12 = var1.dwk + var11 * var8;
      GlStateManager.d(-var12 * 180.0F / (float) Math.PI, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(80.0F, 0.0F, 0.0F, 1.0F);
      this.a(ced);
      float var13 = var1.dwe + (var1.dwd - var1.dwe) * var8 + 0.25F;
      float var14 = var1.dwe + (var1.dwd - var1.dwe) * var8 + 0.75F;
      var13 = (var13 - (float)bt.aH((double)var13)) * 1.6F - 0.3F;
      var14 = (var14 - (float)bt.aH((double)var14)) * 1.6F - 0.3F;
      if (var13 < 0.0F) {
         var13 = 0.0F;
      }

      if (var14 < 0.0F) {
         var14 = 0.0F;
      }

      if (var13 > 1.0F) {
         var13 = 1.0F;
      }

      if (var14 > 1.0F) {
         var14 = 1.0F;
      }

      float var15 = var1.dwi + (var1.dwh - var1.dwi) * var8;
      GlStateManager.Kt();
      this.cee.a(null, var10, var13, var14, var15, 0.0F, 0.0625F);
      GlStateManager.KI();
   }

   public void b(u var1, double var2, double var4, double var6, float var8, int var9) {
   }
}
