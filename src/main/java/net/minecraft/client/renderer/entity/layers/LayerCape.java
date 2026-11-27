package net.minecraft.client.renderer.entity.layers;

import hackclient.rise.bf;
import hackclient.rise.by;
import hackclient.rise.ce;
import net.minecraft.client.entity.a;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;

public class LayerCape implements LayerRenderer<a> {
   private final RenderPlayer caO;
   private final ResourceLocation caP = new ResourceLocation("rise/cape/RiseCapeBlue.png");
   private final ResourceLocation caQ = new ResourceLocation("rise/cape/RiseCapeRed.png");
   private final ResourceLocation caR = new ResourceLocation("rise/cape/RiseCapeGreen.png");
   private final ResourceLocation caS = new ResourceLocation("rise/cape/RiseCapeGato.png");

   public LayerCape(RenderPlayer var1) {
      this.caO = var1;
   }

   public void a(a var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      by var9 = bf.dc.get(var1.yH());
      if (var1.DM() && !var1.isInvisible() && var9 != null) {
         if (!var9.bT()) {
            switch (var9.bV()) {
               case gy:
                  this.caO.a(this.caQ);
                  break;
               case gx:
                  this.caO.a(this.caR);
                  break;
               case gz:
                  this.caO.a(this.caS);
                  break;
               default:
                  this.caO.a(this.caP);
            }
         } else if (!var9.ca()) {
            ce.hb.put(var9.bX(), var9.bY());
         } else {
            this.caO.a(var9.bS());
         }

         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.KH();
         GlStateManager.j(0.0F, 0.0F, 0.125F);
         double var10 = var1.cLu + (var1.cLx - var1.cLu) * (double)var4 - (var1.aTq + (var1.gW - var1.aTq) * (double)var4);
         double var12 = var1.cLv + (var1.cLy - var1.cLv) * (double)var4 - (var1.aTr + (var1.gX - var1.aTr) * (double)var4);
         double var14 = var1.cLw + (var1.cLz - var1.cLw) * (double)var4 - (var1.aTs + (var1.gY - var1.aTs) * (double)var4);
         float var16 = var1.cvh + (var1.pn - var1.cvh) * var4;
         double var17 = (double)bt.bx(var16 * (float) Math.PI / 180.0F);
         double var19 = (double)(-bt.bB(var16 * (float) Math.PI / 180.0F));
         float var21 = (float)var12 * 10.0F;
         var21 = bt.I(var21, -6.0F, 32.0F);
         float var22 = (float)(var10 * var17 + var14 * var19) * 100.0F;
         float var23 = (float)(var10 * var19 - var14 * var17) * 100.0F;
         if (var22 < 0.0F) {
            var22 = 0.0F;
         }

         if (var22 > 165.0F) {
            var22 = 165.0F;
         }

         if (var21 < -5.0F) {
            var21 = -5.0F;
         }

         float var24 = var1.aTu + (var1.aTt - var1.aTu) * var4;
         var21 += bt.bx((var1.cvx + (var1.cvy - var1.cvx) * var4) * 6.0F) * 32.0F * var24;
         if (var1.isSneaking()) {
            var21 += 25.0F;
            GlStateManager.j(0.0F, 0.142F, -0.0178F);
         }

         GlStateManager.d(6.0F + var22 / 2.0F + var21, 1.0F, 0.0F, 0.0F);
         GlStateManager.d(var23 / 2.0F, 0.0F, 0.0F, 1.0F);
         GlStateManager.d(-var23 / 2.0F, 0.0F, 1.0F, 0.0F);
         GlStateManager.d(180.0F, 0.0F, 1.0F, 0.0F);
         this.caO.Ol().Z(0.0625F);
         GlStateManager.KI();
      }
   }

   @Override
   public boolean Ot() {
      return false;
   }
}
