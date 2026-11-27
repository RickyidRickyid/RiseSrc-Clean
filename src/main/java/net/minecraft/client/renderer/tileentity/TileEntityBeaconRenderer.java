package net.minecraft.client.renderer.tileentity;

import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.src.a;
import net.minecraft.tileentity.j;
import net.minecraft.tileentity.k;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.bt;
import net.optifine.shaders.ah;
import org.lwjgl.opengl.GL11;

public class TileEntityBeaconRenderer extends TileEntitySpecialRenderer<j> {
   private static final ResourceLocation cdT = new ResourceLocation("textures/entity/beacon_beam.png");

   public void a(j var1, double var2, double var4, double var6, float var8, int var9) {
      float var10 = var1.aqZ();
      if ((double)var10 > 0.0) {
         if (a.aps()) {
            ah.aHA();
         }

         GlStateManager.e(516, 0.1F);
         if (var10 > 0.0F) {
            Tessellator var11 = Tessellator.LU();
            WorldRenderer var12 = var11.LV();
            GlStateManager.Ks();
            List var13 = var1.aqY();
            int var14 = 0;

            for (int var15 = 0; var15 < var13.size(); var15++) {
               k var16 = (k)var13.get(var15);
               int var17 = var14 + var16.getHeight();
               this.a(cdT);
               GL11.glTexParameterf(3553, 10242, 10497.0F);
               GL11.glTexParameterf(3553, 10243, 10497.0F);
               GlStateManager.Km();
               GlStateManager.Ku();
               GlStateManager.ul();
               GlStateManager.ao(true);
               GlStateManager.h(770, 1, 1, 0);
               double var18 = (double)var1.df().getTotalWorldTime() + (double)var8;
               double var20 = bt.aN(-var18 * 0.2 - (double)bt.aI(-var18 * 0.1));
               float var22 = var16.arb()[0];
               float var23 = var16.arb()[1];
               float var24 = var16.arb()[2];
               double var25 = var18 * 0.025 * -1.5;
               double var27 = 0.2;
               double var29 = 0.5 + Math.cos(var25 + (Math.PI * 3.0 / 4.0)) * 0.2;
               double var31 = 0.5 + Math.sin(var25 + (Math.PI * 3.0 / 4.0)) * 0.2;
               double var33 = 0.5 + Math.cos(var25 + (Math.PI / 4)) * 0.2;
               double var35 = 0.5 + Math.sin(var25 + (Math.PI / 4)) * 0.2;
               double var37 = 0.5 + Math.cos(var25 + (Math.PI * 5.0 / 4.0)) * 0.2;
               double var39 = 0.5 + Math.sin(var25 + (Math.PI * 5.0 / 4.0)) * 0.2;
               double var41 = 0.5 + Math.cos(var25 + (Math.PI * 7.0 / 4.0)) * 0.2;
               double var43 = 0.5 + Math.sin(var25 + (Math.PI * 7.0 / 4.0)) * 0.2;
               double var45 = 0.0;
               double var47 = 1.0;
               double var49 = -1.0 + var20;
               double var51 = (double)((float)var16.getHeight() * var10) * 2.5 + var49;
               var12.a(7, DefaultVertexFormats.cfg);
               var12.H(var2 + var29, var4 + (double)var17, var6 + var31).s(1.0, var51).g(var22, var23, var24, 1.0F).Mj();
               var12.H(var2 + var29, var4 + (double)var14, var6 + var31).s(1.0, var49).g(var22, var23, var24, 1.0F).Mj();
               var12.H(var2 + var33, var4 + (double)var14, var6 + var35).s(0.0, var49).g(var22, var23, var24, 1.0F).Mj();
               var12.H(var2 + var33, var4 + (double)var17, var6 + var35).s(0.0, var51).g(var22, var23, var24, 1.0F).Mj();
               var12.H(var2 + var41, var4 + (double)var17, var6 + var43).s(1.0, var51).g(var22, var23, var24, 1.0F).Mj();
               var12.H(var2 + var41, var4 + (double)var14, var6 + var43).s(1.0, var49).g(var22, var23, var24, 1.0F).Mj();
               var12.H(var2 + var37, var4 + (double)var14, var6 + var39).s(0.0, var49).g(var22, var23, var24, 1.0F).Mj();
               var12.H(var2 + var37, var4 + (double)var17, var6 + var39).s(0.0, var51).g(var22, var23, var24, 1.0F).Mj();
               var12.H(var2 + var33, var4 + (double)var17, var6 + var35).s(1.0, var51).g(var22, var23, var24, 1.0F).Mj();
               var12.H(var2 + var33, var4 + (double)var14, var6 + var35).s(1.0, var49).g(var22, var23, var24, 1.0F).Mj();
               var12.H(var2 + var41, var4 + (double)var14, var6 + var43).s(0.0, var49).g(var22, var23, var24, 1.0F).Mj();
               var12.H(var2 + var41, var4 + (double)var17, var6 + var43).s(0.0, var51).g(var22, var23, var24, 1.0F).Mj();
               var12.H(var2 + var37, var4 + (double)var17, var6 + var39).s(1.0, var51).g(var22, var23, var24, 1.0F).Mj();
               var12.H(var2 + var37, var4 + (double)var14, var6 + var39).s(1.0, var49).g(var22, var23, var24, 1.0F).Mj();
               var12.H(var2 + var29, var4 + (double)var14, var6 + var31).s(0.0, var49).g(var22, var23, var24, 1.0F).Mj();
               var12.H(var2 + var29, var4 + (double)var17, var6 + var31).s(0.0, var51).g(var22, var23, var24, 1.0F).Mj();
               var11.qu();
               GlStateManager.uk();
               GlStateManager.h(770, 771, 1, 0);
               GlStateManager.ao(false);
               var25 = 0.2;
               var27 = 0.2;
               var29 = 0.8;
               var31 = 0.2;
               var33 = 0.2;
               var35 = 0.8;
               var37 = 0.8;
               var39 = 0.8;
               var41 = 0.0;
               var43 = 1.0;
               var45 = -1.0 + var20;
               var47 = (double)((float)var16.getHeight() * var10) + var45;
               var12.a(7, DefaultVertexFormats.cfg);
               var12.H(var2 + 0.2, var4 + (double)var17, var6 + 0.2).s(1.0, var47).g(var22, var23, var24, 0.125F).Mj();
               var12.H(var2 + 0.2, var4 + (double)var14, var6 + 0.2).s(1.0, var45).g(var22, var23, var24, 0.125F).Mj();
               var12.H(var2 + 0.8, var4 + (double)var14, var6 + 0.2).s(0.0, var45).g(var22, var23, var24, 0.125F).Mj();
               var12.H(var2 + 0.8, var4 + (double)var17, var6 + 0.2).s(0.0, var47).g(var22, var23, var24, 0.125F).Mj();
               var12.H(var2 + 0.8, var4 + (double)var17, var6 + 0.8).s(1.0, var47).g(var22, var23, var24, 0.125F).Mj();
               var12.H(var2 + 0.8, var4 + (double)var14, var6 + 0.8).s(1.0, var45).g(var22, var23, var24, 0.125F).Mj();
               var12.H(var2 + 0.2, var4 + (double)var14, var6 + 0.8).s(0.0, var45).g(var22, var23, var24, 0.125F).Mj();
               var12.H(var2 + 0.2, var4 + (double)var17, var6 + 0.8).s(0.0, var47).g(var22, var23, var24, 0.125F).Mj();
               var12.H(var2 + 0.8, var4 + (double)var17, var6 + 0.2).s(1.0, var47).g(var22, var23, var24, 0.125F).Mj();
               var12.H(var2 + 0.8, var4 + (double)var14, var6 + 0.2).s(1.0, var45).g(var22, var23, var24, 0.125F).Mj();
               var12.H(var2 + 0.8, var4 + (double)var14, var6 + 0.8).s(0.0, var45).g(var22, var23, var24, 0.125F).Mj();
               var12.H(var2 + 0.8, var4 + (double)var17, var6 + 0.8).s(0.0, var47).g(var22, var23, var24, 0.125F).Mj();
               var12.H(var2 + 0.2, var4 + (double)var17, var6 + 0.8).s(1.0, var47).g(var22, var23, var24, 0.125F).Mj();
               var12.H(var2 + 0.2, var4 + (double)var14, var6 + 0.8).s(1.0, var45).g(var22, var23, var24, 0.125F).Mj();
               var12.H(var2 + 0.2, var4 + (double)var14, var6 + 0.2).s(0.0, var45).g(var22, var23, var24, 0.125F).Mj();
               var12.H(var2 + 0.2, var4 + (double)var17, var6 + 0.2).s(0.0, var47).g(var22, var23, var24, 0.125F).Mj();
               var11.qu();
               GlStateManager.Kl();
               GlStateManager.Kz();
               GlStateManager.ao(true);
               var14 = var17;
            }

            GlStateManager.Kr();
         }

         if (a.aps()) {
            ah.aHB();
         }
      }
   }

   public void b(j var1, double var2, double var4, double var6, float var8, int var9) {
   }

   @Override
   public boolean Pq() {
      return true;
   }
}
