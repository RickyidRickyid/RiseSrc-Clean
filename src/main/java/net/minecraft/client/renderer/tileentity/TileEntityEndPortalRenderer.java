package net.minecraft.client.renderer.tileentity;

import java.nio.FloatBuffer;
import java.util.Random;
import net.minecraft.client.d;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.GlStateManager$TexGen;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.src.a;
import net.minecraft.tileentity.v;
import net.minecraft.util.ResourceLocation;
import net.optifine.shaders.aj;

public class TileEntityEndPortalRenderer extends TileEntitySpecialRenderer<v> {
   private static final ResourceLocation cef = new ResourceLocation("textures/environment/end_sky.png");
   private static final ResourceLocation ceg = new ResourceLocation("textures/entity/end_portal.png");
   private static final Random ceh = new Random(31100L);
   FloatBuffer cei = GLAllocation.cG(16);

   public void a(v var1, double var2, double var4, double var6, float var8, int var9) {
      if (!a.aps() || !aj.a(var1, var2, var4, var6, var8, var9, 0.75F)) {
         float var10 = (float)this.ceR.cez;
         float var11 = (float)this.ceR.ceA;
         float var12 = (float)this.ceR.ceB;
         GlStateManager.Km();
         ceh.setSeed(31100L);
         float var13 = 0.75F;

         for (int var14 = 0; var14 < 16; var14++) {
            GlStateManager.KH();
            float var15 = (float)(16 - var14);
            float var16 = 0.0625F;
            float var17 = 1.0F / (var15 + 1.0F);
            if (var14 == 0) {
               this.a(cef);
               var17 = 0.1F;
               var15 = 65.0F;
               var16 = 0.125F;
               GlStateManager.uk();
               GlStateManager.R(770, 771);
            }

            if (var14 >= 1) {
               this.a(ceg);
            }

            if (var14 == 1) {
               GlStateManager.uk();
               GlStateManager.R(1, 1);
               var16 = 0.5F;
            }

            float var18 = (float)(-(var4 + 0.75));
            float var19 = var18 + (float)ActiveRenderInfo.mM().dDX;
            float var20 = var18 + var15 + (float)ActiveRenderInfo.mM().dDX;
            float var21 = var19 / var20;
            var21 = (float)(var4 + 0.75) + var21;
            GlStateManager.j(var10, var21, var12);
            GlStateManager.a(GlStateManager$TexGen.bPi, 9217);
            GlStateManager.a(GlStateManager$TexGen.bPj, 9217);
            GlStateManager.a(GlStateManager$TexGen.bPk, 9217);
            GlStateManager.a(GlStateManager$TexGen.bPl, 9216);
            GlStateManager.a(GlStateManager$TexGen.bPi, 9473, this.h(1.0F, 0.0F, 0.0F, 0.0F));
            GlStateManager.a(GlStateManager$TexGen.bPj, 9473, this.h(0.0F, 0.0F, 1.0F, 0.0F));
            GlStateManager.a(GlStateManager$TexGen.bPk, 9473, this.h(0.0F, 0.0F, 0.0F, 1.0F));
            GlStateManager.a(GlStateManager$TexGen.bPl, 9474, this.h(0.0F, 1.0F, 0.0F, 0.0F));
            GlStateManager.a(GlStateManager$TexGen.bPi);
            GlStateManager.a(GlStateManager$TexGen.bPj);
            GlStateManager.a(GlStateManager$TexGen.bPk);
            GlStateManager.a(GlStateManager$TexGen.bPl);
            GlStateManager.KI();
            GlStateManager.cR(5890);
            GlStateManager.KH();
            GlStateManager.KG();
            GlStateManager.j(0.0F, (float)(d.BV() % 700000L) / 700000.0F, 0.0F);
            GlStateManager.i(var16, var16, var16);
            GlStateManager.j(0.5F, 0.5F, 0.0F);
            GlStateManager.d((float)(var14 * var14 * 4321 + var14 * 9) * 2.0F, 0.0F, 0.0F, 1.0F);
            GlStateManager.j(-0.5F, -0.5F, 0.0F);
            GlStateManager.j(-var10, -var12, -var11);
            var19 = var18 + (float)ActiveRenderInfo.mM().dDX;
            GlStateManager.j((float)ActiveRenderInfo.mM().dDW * var15 / var19, (float)ActiveRenderInfo.mM().dDY * var15 / var19, -var11);
            Tessellator var22 = Tessellator.LU();
            WorldRenderer var23 = var22.LV();
            var23.a(7, DefaultVertexFormats.cfd);
            float var24 = (ceh.nextFloat() * 0.5F + 0.1F) * var17;
            float var25 = (ceh.nextFloat() * 0.5F + 0.4F) * var17;
            float var26 = (ceh.nextFloat() * 0.5F + 0.5F) * var17;
            if (var14 == 0) {
               var24 = var25 = var26 = 1.0F * var17;
            }

            var23.H(var2, var4 + 0.75, var6).g(var24, var25, var26, 1.0F).Mj();
            var23.H(var2, var4 + 0.75, var6 + 1.0).g(var24, var25, var26, 1.0F).Mj();
            var23.H(var2 + 1.0, var4 + 0.75, var6 + 1.0).g(var24, var25, var26, 1.0F).Mj();
            var23.H(var2 + 1.0, var4 + 0.75, var6).g(var24, var25, var26, 1.0F).Mj();
            var22.qu();
            GlStateManager.KI();
            GlStateManager.cR(5888);
            this.a(cef);
         }

         GlStateManager.ul();
         GlStateManager.b(GlStateManager$TexGen.bPi);
         GlStateManager.b(GlStateManager$TexGen.bPj);
         GlStateManager.b(GlStateManager$TexGen.bPk);
         GlStateManager.b(GlStateManager$TexGen.bPl);
         GlStateManager.Kl();
      }
   }

   public void b(v var1, double var2, double var4, double var6, float var8, int var9) {
   }

   private FloatBuffer h(float var1, float var2, float var3, float var4) {
      this.cei.clear();
      this.cei.put(var1).put(var2).put(var3).put(var4);
      this.cei.flip();
      return this.cei;
   }
}
